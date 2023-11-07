/**
 * 
 */
package vn.paytech.provider.gateway.controller;

import java.util.ArrayList;
import java.util.Collections;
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
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.InvoiceType;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.transaction.PayrollAction;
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
public class PvcbController extends BaseController {
	
	OrderService orderService;
	InvoiceService invoiceService;
	ProviderServiceClient providerServiceClient;
	ProviderService providerService;
	
	@Value("${pvcb.prefix}")
	private String prefix;
	
	public PvcbController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, ProviderService providerService) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.providerService = providerService;
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.PVCB + URI.PAYROLL + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity queryAccount(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "isOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request queryAccount - traceId: "+traceId+" | " + request.toJSON());
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setServiceCode(request.getBankCode());
		request.setServiceProvider(JConstants.PVCB);
		
		request.setProviderCode(JConstants.PAYROLL);
		request.setType(JConstants.PAYROLL);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		
		// Sử dụng để gửi khi nạp tiền với PVCB
		String referenceId ="PY".concat(Utils.uniqueNumeric(10));
		
		order.setCustomerId(request.getCustomerId());
		order.setPayerId(request.getCustomerId());
		order.setCustomerType(request.getCustomerType());
		
		order.setChannel(channel);
		order.setAmount(0L);
		order.setRefId(referenceId);
		order.setServiceProvider(JConstants.PVCB);
		order.setData(invoiceVO.getContent());
		order.setType(OrderType.PAYROLL.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.PAYROLL);
		order.setServiceProviderRequest(request.getServiceCode());
		order.setServiceCode(request.getServiceCode());
		order.setFeeFromProvider(invoiceVO.getFee());
		order.setReferer(referenceId);
		
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVOPvcb();

		log.info("Response queryAccount - traceId: "+traceId+" | " + orderVO.toJSON());
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.PVCB + URI.PAYROLL + "/confirmPayroll", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity depopsitPvcb(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody ApproveOrderRequest request) throws Exception {
		
		log.info("STEP 1: Request depopsitPvcb: - traceId: "+traceId+" | " + request.toJSON());
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("STEP 1: Request depopsitPvcb: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		
		Order order = _order.get();
		if(order.isApproved()) {
			log.warn("STEP 1: Request depopsitPvcb: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		
		String transId = prefix + Utils.uniqueNumeric(10);
		order.setRefId(transId);
		order.setReferer(transId);
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);

		Provider provider = providerService.findByName(order.getServiceProvider());
		if(provider == null) {
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		log.info("STEP 2: Request depopsitPvcb: " + request + " - lstBillIds ");
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		if (request.getAmount() == 0) {
			// Lỗi amount
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
		} else {
			taction.setAmount(request.getAmount());
			order.setAmount(request.getAmount());
		}
		
			log.info("STEP 3: Request depopsitPvcb: " + request + " - START PayBill.");
			
			String billId = "";
			taction.setBillId(billId);
			taction.setTransDesc(request.getTransDesc());
			
		try {
			log.info("STEP 3a." + 0 + ": Request depopsitPvcb: " + request + " - ApprovePayment.");
			taction.authorize();

			log.info("STEP 3b." + 0 + ": Request depopsitPvcb: " + request + " - ApprovePayment.");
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
		
		log.info("STEP 4: Request depopsitPvcb: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		order.setTotalAmount(order.getFeeFromProvider() + order.getAmount());
		orderService.save(order);
		
		OrderVO orderVO = order.getVOPvcbDeposit();
		orderVO.setBillId(taction.getInvoice().getBillId());
		
		log.info("Response depopsitPvcb - traceId: "+traceId+" | " + orderVO.toJSON());
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.PVCB + URI.PAYROLL + "/inquiry/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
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
	@GetMapping(value = URI.V1 + URI.PVCB + URI.PAYROLL + "/inquiry/balance", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryBalance(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel) throws Exception {
		log.info("Request balance: ");
		
		Provider provider = providerService.findByName("PVCB");
		if(provider == null) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		Order order = new Order();
		
		PayrollAction action = (PayrollAction) context.getBean(Utils.getBeanAction(JConstants.PAYROLL));
		action.setProvider(provider);
		action.setOrder(order);
		action.guarantee();
		
		return response(order.getVO());
	}

}
