/**
 * 
 */
package vn.paytech.provider.gateway.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.client.ProviderServiceClient;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.FormatType;
import vn.paytech.provider.gateway.common.JConstants.InvoiceType;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.io.epay.EpayRevertRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.transaction.CoreInvoice;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;

/**
 * @author Admin
 *
 */

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API)
@Slf4j
public class FinanceController extends BaseController {
	
	@Value("${epay.prefix}")
	private String prefix;
	
	@Value("${epay.clientId}")
	private String clientId;
	
	OrderService orderService;
	InvoiceService invoiceService;
	ProviderServiceClient providerServiceClient;
	ProviderService providerService;
	
	public FinanceController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, ProviderService providerService) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.providerService = providerService;
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EPAY + URI.FINANCE + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillEpayFinance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBillEpay: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.FINANCE);
		request.setType(JConstants.FINANCE);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		
		// Sử dụng để đối soát với Epay và MainAPI
		String referenceId = clientId.concat(prefix).concat( DateUtils.toDateYYYYMMDD(new Date()) ).concat(Utils.uniqueNumeric(10)); // EPAY|EP|20230726|1234567890
		
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(referenceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(JConstants.EPAY);
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.FINANCE);
		order.setServiceProviderRequest(request.getServiceCode());
		order.setServiceCode(request.getServiceCode());
		order.setFeeFromProvider(invoiceVO.getFee());
		order.setReferer(referenceId);
		
		// Tổng tiền cần thanh toán
		Long totalAmount = order.getAmount() + order.getFeeFromProvider();
		order.setTotalAmount(totalAmount);
		
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		orderVO.setFee(order.getFeeFromProvider());
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EPAY + URI.FINANCE + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payEpayFinance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody ApproveOrderRequest request) throws Exception {
		
		log.info("STEP 1: Request payBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("STEP 1: Request payBill: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		if(order.isApproved()) {
			log.warn("STEP 1: Request payBill: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);

		Provider provider = providerService.findByName(order.getServiceProvider());
		if(provider == null) {
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBillIds.size() + "): " + lstBillIds);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		if (request.getAmount() == 0) {
			// Lỗi amount
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
		} else {
			taction.setAmount(request.getAmount());
		}
		
		if (!provider.isPartialPayment()) {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			
			String billId = "";
			for (int i = 0; i < lstBillIds.size(); i++) {
				Map<String, Object> bill = lstBillIds.get(i);
				billId = bill.get(FormatType.BILLID.name()).toString();
			}
			taction.setBillId(billId);
			
			try {
				log.info("STEP 3a." + 0 +": Request payBill: " + request + " - ApprovePayment.");
				taction.authorize();
				
				log.info("STEP 3b." + 0 + ": Request payBill: " + request + " - ApprovePayment.");
				taction.approve();
			} catch (ProviderPendingResultException e) {
				order.setStatus(OrderStatus.PENDING.name());
				orderService.save(order);
				throw e;
			} catch (RestException e) {
				order.setStatus(OrderStatus.FAILED.name());
				orderService.save(order);
				throw e;
			} catch (Exception e) {
				log.info(e.getMessage(), e);
				order.setStatus(OrderStatus.PENDING.name());
				orderService.save(order);
				throw e;
			}
		} else {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			boolean flagSuccessPartial = false;
			for (int i = 0; i < lstBillIds.size(); i++) {
				Map<String, Object> bill = lstBillIds.get(i);
				String billId = bill.get(FormatType.BILLID.name()).toString();
				if(Utils.isNotEmpty(request.getBillId()) && !billId.equals(request.getBillId())) {
					continue;
				}
				taction.setBillId(billId);
				
				long billAmount = Long.parseLong(bill.get(FormatType.CURRENCY.name()).toString());
				taction.setAmount(billAmount);
				
				String month =  bill.get(FormatType.MONTH.name()).toString();
				String year =  bill.get(FormatType.YEAR.name()).toString();
				taction.setMonth(month);
				taction.setYear(year);
				
				try {
					log.info("STEP 3a." + i +": Request payBill: " + request + " - AuthorizePayment.");
					taction.authorize();
					
				} catch (ProviderPendingResultException e) {
					order.setStatus(OrderStatus.PENDING.name());
					orderService.save(order);
					throw e;
				} catch (RestException e) {
					order.setStatus(OrderStatus.FAILED.name());
					orderService.save(order);
					if(e.getMessage().equals(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code)) {
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
					}
					if(e.getMessage().equals(MerchantCode.MERCHANT_ERROR.code)) {
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
					}
					throw e;
				} catch (Exception e) {
					log.info(e.getMessage(), e);
					order.setStatus(OrderStatus.FAILED.name());
					orderService.save(order);
					throw e;

				} 
				
				try {
					log.info("STEP 3." + i +": Request payBill: " + request + " - ApprovePayment.");
					taction.approve();
					
					flagSuccessPartial = true;
				} catch (ProviderPendingResultException e) {
					order.setStatus(OrderStatus.PENDING.name());
					orderService.save(order);
					throw e;
				} catch (RestException e) {
					order.setStatus(OrderStatus.FAILED.name());
					if(!taction.getInvoice().getStatus().equals(order.getStatus())) {
						order.setStatus(taction.getInvoice().getStatus());
					}
					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
					}
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} catch (Exception e) {
					log.info(e.getMessage(), e);
					order.setStatus(OrderStatus.PENDING.name());
					
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} 
			}
		}
		
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		orderService.save(order);
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.EPAY + URI.FINANCE + "/inquiry/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryEpayFinance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="traceIdRequest cannot be Blank")
			@PathVariable String orderId) throws Exception {
		log.info("Request inquiry: " + orderId);
//		if(Utils.isEmpty(traceIdRequest)) {
//			throw new RestException(TraceCode.TRACE_NOT_FOUND);
//		}
//		
//		Optional<Trace> _trace = traceService.findByRequestTraceId(traceIdRequest);
//		if(!_trace.isPresent()) {
//			throw new RestException(OrderCode.ORDER_NOT_FOUND);
//		}
//		Trace trace = _trace.get();
//		String orderId = mapper.readValue(trace.getRequestBody(), Map.class).getOrDefault("id", "").toString();
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		if(order.getStatus().equals("APPROVED")) {
			return response(order.getVO());
		}
		
		List<Invoice> lstInvoice = invoiceService.findByOrderId(order.getId());
		
		if(lstInvoice.size() == 0) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		//
		List<String> listInvoiceBillIdTemp = new ArrayList<>();
		int numberInvoiceCreated = 0;
		for(Invoice invoiceItem: lstInvoice) {
			if(!listInvoiceBillIdTemp.contains(invoiceItem.getBillId())) {
				listInvoiceBillIdTemp.add(invoiceItem.getBillId());
				numberInvoiceCreated++;
			}
		}
		log.info("numberInvoiceCreated: " + numberInvoiceCreated);
		
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		// check lại số bill khi tạo order mà không bằng số invoice tạo ra trên db thì cho pending tiếp để xử lý tay
		log.info("lstBillIds.size = " + lstBillIds.size());
		
		if(lstBillIds.size() != numberInvoiceCreated && lstBillIds.size() > 1 && lstInvoice.size() > 1) {
			if(!order.getStatus().equals("PENDING")) {
				order.setStatus("PENDING");
				orderService.save(order);
			}
			
			//EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
			return response(order.getVO());
		}
		//
		
		Collections.sort(lstInvoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = lstInvoice.get(0);
		
		// Set type = INQUIRY_APPROVED
		lastInvoice.setTypeInvoice(InvoiceType.INQUIRY_APPROVED.toString());
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		lstInvoice.get(0).setStatus(lastInvoice.getStatus());
		
		if(numberInvoiceCreated > 1 && !lastInvoice.getStatus().equals("APPROVED")) {
			if(!order.getStatus().equals("PENDING")) {
				order.setStatus("PENDING");
				orderService.save(order);
			}
			
			///EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
			
			return response(order.getVO());
		}
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		//EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EPAY + URI.FINANCE + "/revert", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity revertEpayFinance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody EpayRevertRequest request) throws Exception {
		log.info("Request revert: " + request);
		super.validateRequest(request);

		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("Request revert: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		
		List<Invoice> lstInvoice  = invoiceService.findByOrderId(order.getId());
		
		if(lstInvoice.size() == 0) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(JConstants.FINANCE));
		boolean flagSuccessPartial = false;
		try {
			for(Invoice invoice: lstInvoice) {
				TransactionStatus invoiceStatus = TransactionStatus.valueOf(invoice.getStatus());
				switch (invoiceStatus) {
				case APPROVED:
				case REFUND_PENDING:
					InvoiceRequest invoiceRequest = new InvoiceRequest(new OrderRequest(order.getCustomerId(), order.getProviderCode()));
					
					//
					invoiceRequest.getOrder().setServiceCode(order.getServiceCode());
					invoiceRequest.getOrder().setServiceProvider(order.getServiceProvider());
					
					//
					invoice.setReason(request.getReason());
					invoice.setNote(request.getNote());
					invoice.setUpdateContactNo(request.getUpdateContactNo());
					invoice.setAmountCancel(request.getAmountCancel());
					
					action.setOrder(order);
					action.setBean(invoiceRequest);
					action.setInvoice(invoice);
					action.doCancel();
					flagSuccessPartial = true;
					
					//
					order.setStatus(TransactionStatus.REFUNDED.name());
					break;
				default:
					continue;
//					throw new RestException(InvoiceCode.INVOICE_STATUS_NOT_APPROVED.code, "Hóa đơn đã " + invoiceStatus.name() + " trước đó");
				}
			}
		} catch (RestException e) {
			if(flagSuccessPartial) {
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi hủy 1 phần hóa đơn");
			}
			throw e;
		}
		catch (Exception e) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.EPAY + URI.FINANCE + "/revert/inquiry/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryRevertEpayFinance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="traceIdRequest cannot be Blank")
			@PathVariable String orderId) throws Exception {
		log.info("Request inquiryRevertEpayFinance: " + orderId);
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
//		if(order.getStatus().equals("APPROVED")) {
//			return response(order.getVO());
//		}
		
		List<Invoice> lstInvoice = invoiceService.findByOrderId(order.getId());
		
		if(lstInvoice.size() == 0) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		//
		List<String> listInvoiceBillIdTemp = new ArrayList<>();
		int numberInvoiceCreated = 0;
		for(Invoice invoiceItem: lstInvoice) {
			if(!listInvoiceBillIdTemp.contains(invoiceItem.getBillId())) {
				listInvoiceBillIdTemp.add(invoiceItem.getBillId());
				numberInvoiceCreated++;
			}
		}
		log.info("numberInvoiceCreated: " + numberInvoiceCreated);
		
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		// check lại số bill khi tạo order mà không bằng số invoice tạo ra trên db thì cho pending tiếp để xử lý tay
		log.info("lstBillIds.size = " + lstBillIds.size());
		
		if(lstBillIds.size() != numberInvoiceCreated && lstBillIds.size() > 1 && lstInvoice.size() > 1) {
			if(!order.getStatus().equals("PENDING")) {
				order.setStatus("PENDING");
				orderService.save(order);
			}
			
			//EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
			return response(order.getVO());
		}
		//
		
		Collections.sort(lstInvoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = lstInvoice.get(0);
		
		// Set type = INQUIRY_REFUND
		lastInvoice.setTypeInvoice(InvoiceType.INQUIRY_REFUND.toString());
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		lstInvoice.get(0).setStatus(lastInvoice.getStatus());
		
		if(numberInvoiceCreated > 1 && !lastInvoice.getStatus().equals("APPROVED")) {
			if(!order.getStatus().equals("PENDING")) {
				order.setStatus("PENDING");
				orderService.save(order);
			}
			
			///EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
			
			return response(order.getVO());
		}
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		//EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoice);
		return response(order.getVO());
	}
	
}
