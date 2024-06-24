package vn.paytech.provider.gateway.controller;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;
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
import vn.paytech.provider.gateway.common.JCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TopupAccountType;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Trace;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.io.Rest;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API + URI.V1 + URI.TOPUP_DATA)
@Slf4j
public class TopupDataController extends BaseController {
	private final OrderService orderService;
	private final InvoiceService invoiceService;
	private final ProviderServiceClient providerServiceClient;
	private final I18nService i18n;
	
	public TopupDataController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, I18nService i18n) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.i18n = i18n;
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value="/authorize", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity authorize(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request authorize topup data: " + request);
		super.validateRequest(request);
		
		requestBody = mapper.writeValueAsString(request);
		
		request.setProviderCode(JConstants.TOPUP_DATA);
		request.setChannel(channel);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		order.setCustomerType(Utils.isEmpty(request.getType()) ? TopupAccountType.PREPAID.name() : request.getType());
				
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
		}
		order.setServiceProviderRequest(request.getServiceProvider());
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setBillId(request.getBillId());
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setServiceCode(request.getServiceCode());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.TOPUP_DATA);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = "/approve", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity approve(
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
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		
		// set cho đúng lại do authorize khác
		String tempServiceProvider = order.getServiceProvider();
		order.setServiceProvider(order.getServiceProviderRequest());
		
		taction.setOrder(order);
		
		taction.setBillId(order.getBillId());
		taction.setAmount(order.getAmount());
		try {
			log.info("STEP 3a: Request payBill: " + request + " - AuthorizePayment.");
			taction.authorize();
			
			log.info("STEP 3b: Request payBill: " + request + " - ApprovePayment.");
			taction.approve();
			
			order.setStatus(TransactionStatus.APPROVED.name());
			order.setServiceProvider(tempServiceProvider);
			orderService.save(order);
			
			return response(order.getVO());
		} catch (ProviderPendingResultException e) {
			order.setStatus(OrderStatus.PENDING.name());
			order.setServiceProvider(tempServiceProvider);
			orderService.save(order);
			throw e;
		} catch (RestException e) {
			order.setServiceProvider(tempServiceProvider);
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw e;
		} catch (Exception e) {
			log.info(e.getMessage(), e);
			order.setServiceProvider(tempServiceProvider);
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw e;
		} 
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = "/inquiry/{traceIdRequest}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiry(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="id cannot be Blank")
			@PathVariable String traceIdRequest) throws Exception {
		log.info("Request inquiry: " + traceIdRequest);
		if(Utils.isEmpty(traceIdRequest)) {
			throw new RestException(CommonCode.REQUEST_INVALID);
		}
		
		Optional<Trace> trace = traceService.findByRequestTraceId(traceIdRequest);
		if(!trace.isPresent()) {
			log.info("Cannot find traceId. traceIdRequest: " + traceIdRequest);
			Rest rest = new Rest(JCode.SUCCESS, i18n.msg(OrderCode.ORDER_NOT_FOUND.code));
			return response(JCode.SUCCESS, rest);
		}
		
		Optional<Order> _order = orderService.findByRefIdAndChannel(traceIdRequest, channel);
		
		if(!_order.isPresent()) {
			log.info("Cannot find order. traceIdRequest: " + traceIdRequest + ", channel: " + channel);
			Rest rest = new Rest(JCode.SUCCESS, i18n.msg(OrderCode.ORDER_NOT_FOUND.code));
//			return response(JCode.SUCCESS, rest);
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		
		if(order.isApproved()) {
			log.info("order approved before. traceIdRequest: " + traceIdRequest + ", channel: " + channel);
			Rest rest = new Rest(JCode.SUCCESS, order.getVO());
//			return response(JCode.SUCCESS, rest);
			return response(order.getVO());
		}
		
		List<Invoice> _invoice = invoiceService.findByOrderId(order.getId());
		
		if(_invoice.size() == 0) {
			log.info("invoice list is empty .traceIdRequest: " + traceIdRequest + ", channel: " + channel + " => orderId: " + order.getId());
			Rest rest = new Rest(JCode.SUCCESS, i18n.msg(OrderCode.ORDER_NOT_FOUND.code));
//			return response(JCode.SUCCESS, rest);
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Collections.sort(_invoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = _invoice.get(0);
		
//		providerServiceClient.setInvoice(lastInvoice);
//		providerServiceClient.setOrder(order);
		try {
			providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
			lastInvoice = providerServiceClient.getInvoice();
			// để không trả về cho client, response này bảo mật
			lastInvoice.setResponseData(null);
			
			if(!lastInvoice.getStatus().equals(order.getStatus())) {
				order.setStatus(lastInvoice.getStatus());
				order = orderService.save(order);
			}
			Rest rest = new Rest(JCode.SUCCESS, "OK", order.getVO());
			return response(JCode.SUCCESS, rest);
		} catch (RestException e) {
			lastInvoice = providerServiceClient.getInvoice();
			if(!lastInvoice.getStatus().equals(order.getStatus())) {
				order.setStatus(lastInvoice.getStatus());
				orderService.save(order);
			}
			Rest rest = new Rest(e.getMessage(), e.getCause().getMessage());
			return response(JCode.SUCCESS, rest);

		} catch(Exception e) {
			throw e;
		}
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity index(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request direct topup data: " + request);
		super.validateRequest(request);
		
		requestBody = mapper.writeValueAsString(request);
		
		request.setProviderCode(JConstants.TOPUP_DATA);
		request.setChannel(channel);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		order.setCustomerType(request.getType());
				
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
		}
		order.setServiceProviderRequest(request.getServiceProvider());
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setBillId(request.getBillId());
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setServiceCode(request.getServiceCode());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.TOPUP_DATA);
		if(saveOrder)
			order = orderService.save(order);
//		OrderVO orderVO = order.getVO();
		
		if(order.isApproved()) {
			log.warn("STEP 1: Request payBill: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		
		// set cho đúng lại do authorize khác
		String tempServiceProvider = order.getServiceProvider();
		order.setServiceProvider(order.getServiceProviderRequest());
		
		taction.setOrder(order);
		
		taction.setBillId(order.getBillId());
		taction.setAmount(order.getAmount());
		try {
			log.info("STEP 3a: Request payBill: " + request + " - AuthorizePayment.");
			taction.authorize();
			
			log.info("STEP 3b: Request payBill: " + request + " - ApprovePayment.");
			taction.approve();
			
			order.setStatus(TransactionStatus.APPROVED.name());
			order.setServiceProvider(tempServiceProvider);
			orderService.save(order);
			
			return response(order.getVO());
		} catch (ProviderPendingResultException e) {
			order.setStatus(OrderStatus.PENDING.name());
			order.setServiceProvider(tempServiceProvider);
			order.setMoreInfo(e.getCause().getMessage());
			order = orderService.save(order);
			log.info(e.getCause().getMessage(), e);
			return response(e.getMessage(), e.getCause().getMessage(), order);
		} catch (RestException e) {
			order.setServiceProvider(tempServiceProvider);
			order.setStatus(OrderStatus.FAILED.name());
			order.setMoreInfo(e.getCause().getMessage());
			order = orderService.save(order);
			log.info(e.getCause().getMessage(), e);
			return response(e.getMessage(), e.getCause().getMessage(), order);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
			order.setServiceProvider(tempServiceProvider);
			order.setStatus(OrderStatus.FAILED.name());
			order.setMoreInfo(e.getCause().getMessage());
			order = orderService.save(order);
			log.info(e.getCause().getMessage(), e);
			return response(e.getMessage(), e.getCause().getMessage(), order);
		}
	}
}
