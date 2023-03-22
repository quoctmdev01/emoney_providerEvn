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

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.client.ProviderServiceClient;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.TraceCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Trace;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.EvnPayResponse;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;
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
	@GetMapping(value = URI.V1 + URI.FINVIET + "/inquiry/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryV1Finviet(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="id cannot be Blank")
			@PathVariable String id) throws Exception {
		log.info("Request inquiry: " + id);
		if(Utils.isEmpty(id)) {
			log.info("order not found!");
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Optional<Order> _order = orderService.findByIdAndChannel(id, channel);
		if(!_order.isPresent()) {
			log.info("order bot found!");
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}

		Order order = _order.get();
		
		List<Invoice> _invoice = invoiceService.findByOrderIdAndRequestIdNotNull(order.getId());
		
		if(_invoice.size() == 0) {
			log.info("invoice not found!");
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Collections.sort(_invoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = _invoice.get(0);
		
		providerServiceClient.setInvoice(lastInvoice);
		providerServiceClient.setOrder(order);
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode());
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		
		List<Invoice> lstInvoiceByOrder = new ArrayList<Invoice>();
		lstInvoiceByOrder.add(lastInvoice);
		EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
		return response(response);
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
		
//		providerServiceClient.setInvoice(lastInvoice);
//		providerServiceClient.setOrder(order);
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(),lastInvoice, order);
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		
		return response(lastInvoice);
	}
}
