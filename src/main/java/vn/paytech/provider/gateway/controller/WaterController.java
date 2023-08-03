package vn.paytech.provider.gateway.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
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
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JCode.TraceCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.FormatType;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.entity.Trace;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.EvnRevertRequest;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.io.nongthon.PayBillRequset;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.transaction.CoreInvoice;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;


@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API)
@Slf4j
public class WaterController extends BaseController {
	
	OrderService orderService;
	InvoiceService invoiceService;
	ProviderServiceClient providerServiceClient;
	ProviderService providerService;
	
	public WaterController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, ProviderService providerService) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.providerService = providerService;
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.FINVIET + URI.WATER + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillFinvietWater(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBillFinviet: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.FINVIET_WATER);
		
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
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(request.getServiceProvider());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.FINVIET_WATER);
		order.setServiceProviderRequest(request.getServiceCode());
		order.setServiceCode(request.getServiceCode());

		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.FINVIET + URI.WATER + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payOneFinvietWater(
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

		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBillIds.size() + "): " + lstBillIds);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
		taction.setBillId(order.getId());
		taction.setAmount(order.getAmount());
		
		try {
			log.info("STEP 3a." + 0 +": Request payBill: " + request + " - AuthorizePayment.");
			taction.authorize();
			
			log.info("STEP 3b." + 0 +": Request payBill: " + request + " - ApprovePayment.");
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
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw e;
		}
		
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		orderService.save(order);
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.FINVIET + URI.WATER + "/inquiry/{traceIdRequest}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="traceIdRequest cannot be Blank")
			@PathVariable String traceIdRequest) throws Exception {
		log.info("Request inquiry: " + traceIdRequest);
		if(Utils.isEmpty(traceIdRequest)) {
			throw new RestException(TraceCode.TRACE_NOT_FOUND);
		}
		
//		Optional<Order> _order = orderService.findByIdAndChannel(id, channel);
//		if(!_order.isPresent()) {
//			throw new RestException(OrderCode.ORDER_NOT_FOUND);
//		}
		
		Optional<Trace> _trace = traceService.findByRequestTraceId(traceIdRequest);
		if(!_trace.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Trace trace = _trace.get();
		String orderId = mapper.readValue(trace.getRequestBody(), Map.class).getOrDefault("id", "").toString();
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		
		List<Invoice> _invoice = invoiceService.findByOrderId(order.getId());
		
		if(_invoice.size() == 0) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Collections.sort(_invoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = _invoice.get(0);
		
		// providerServiceClient.setInvoice(lastInvoice);
		// providerServiceClient.setOrder(order);
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		
		return response(lastInvoice);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.SAWACO + URI.WATER + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillSawacoWater(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBillFinviet: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.SAWACO);
		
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
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(request.getServiceProvider());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.SAWACO);
		order.setServiceProviderRequest(request.getServiceCode());
		order.setServiceCode(request.getServiceCode());

		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.SAWACO + URI.WATER + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity paySawacoWater(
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
		
		if (!provider.isPartialPayment()) {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			taction.setBillId(order.getId());
			taction.setAmount(order.getAmount());

			try {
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
	@GetMapping(value = URI.V1 + URI.SAWACO + URI.WATER + "/inquiry/{traceIdRequest}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquirySawacoV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="traceIdRequest cannot be Blank")
			@PathVariable String traceIdRequest) throws Exception {
		log.info("Request inquiry: " + traceIdRequest);
		if(Utils.isEmpty(traceIdRequest)) {
			throw new RestException(TraceCode.TRACE_NOT_FOUND);
		}
		
		Optional<Trace> _trace = traceService.findByRequestTraceId(traceIdRequest);
		if(!_trace.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Trace trace = _trace.get();
		String orderId = mapper.readValue(trace.getRequestBody(), Map.class).getOrDefault("id", "").toString();
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		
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
		
		// providerServiceClient.setInvoice(lastInvoice);
		// providerServiceClient.setOrder(order);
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
		
		return response(lastInvoice);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.SAWACO + "/revert", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity revert(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody EvnRevertRequest request) throws Exception {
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
		
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(JConstants.SAWACO));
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
					Map<String, String> queryParams = Utils.getQueryParams(invoice.getRequestApprove());
			        String month = queryParams.get("thang");
			        String year = queryParams.get("nam");
			        invoice.setMonth(month);
			        invoice.setYear(year);
					
					action.setOrder(order);
					action.setBean(invoiceRequest);
					action.setInvoice(invoice);
					action.doCancel();
					flagSuccessPartial = true;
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
			// TODO: handle exception
		}
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.NTWSC + URI.WATER + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillNongThonWater(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBillFinviet: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.WATER);
		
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
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(request.getServiceProvider());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.WATER);
		order.setServiceProviderRequest(request.getServiceCode());
		order.setServiceCode(request.getServiceCode());

		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.NTWSC + URI.WATER + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payNongThonWater(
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
		List<Map<String, Object>> lstBill = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBill.size() + "): " + lstBill);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		if (!provider.isPartialPayment()) {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			
			List<Long> ids = new ArrayList<>();
			for (int i = 0; i < lstBill.size(); i++) {
				Map<String, Object> bill = lstBill.get(i);
				Long billId = Long.valueOf(bill.get(FormatType.BILLID.name()).toString());
				ids.add(billId);
			}
			
			taction.setBillId(order.getId());
			taction.setAmount(order.getAmount());
			taction.setLstBillIds(ids);

			try {
				log.info("STEP 3a." + 0 +": Request payBill: " + request + " - AuthorizePayment.");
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
			List<Long> ids = new ArrayList<>();
			
			for (int i = 0; i < lstBill.size(); i++) {
				Map<String, Object> bill = lstBill.get(i);
				String billId = bill.get(FormatType.BILLID.name()).toString();
				if(Utils.isNotEmpty(request.getBillId()) && !billId.equals(request.getBillId())) {
					continue;
				}
				
				taction.setBillId(billId);
				long billAmount = Long.parseLong(bill.get(FormatType.CURRENCY.name()).toString());
				taction.setAmount(billAmount);
				ids.add(Long.parseLong(billId));
				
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
			}
			
			try {
				log.info("STEP 3b." + 0 + ": Request payBill: " + request + " - ApprovePayment.");
				taction.setAmount(order.getAmount());
				taction.setLstBillIds(ids);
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
		
		
		
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		orderService.save(order);
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.NTWSC + URI.WATER + "/inquiry/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryNongThonV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="orderId cannot be Blank")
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
//		if(Utils.isEmpty(orderId)) {
//			throw new RestException(OrderCode.ORDER_NOT_FOUND);
//		}
//		
//		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
//      Optional<Order> _order = orderService.findByRefIdAndChannel(traceIdRequest, channel);
		
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		if (order.getStatus().equals("APPROVED") || order.getStatus().equals("FAILED")){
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
		
		// providerServiceClient.setInvoice(lastInvoice);
		// providerServiceClient.setOrder(order);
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
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.NTWSC + URI.WATER + "/revert", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity revertNongThonWater(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody EvnRevertRequest request) throws Exception {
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
		
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(JConstants.WATER));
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
					PayBillRequset req = mapper.readValue(invoice.getRequestApprove(), PayBillRequset.class);
					List<Long> lstBillIds = req.getIds();
					invoice.setLstBillIds(lstBillIds);
					
					action.setOrder(order);
					action.setBean(invoiceRequest);
					action.setInvoice(invoice);
					action.doCancel();
					flagSuccessPartial = true;
					break;
				default:
					continue;
//					throw new RestException(InvoiceCode.INVOICE_STATUS_NOT_APPROVED.code, "Hóa đơn đã " + invoiceStatus.name() + " trước đó");
				}
				
				// Chỉ cần chạy 1 lần với trường hợp nhiều bill vì đang gạch tất cả các bill cùng lúc => hủy sẽ hủy cùng lúc
				break;
			}
		} catch (RestException e) {
			if(flagSuccessPartial) {
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi hủy 1 phần hóa đơn");
			}
			throw e;
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
		
		return response(order.getVO());
	}
	
}
