package vn.paytech.provider.gateway.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TopupAccountType;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API + URI.V2 + URI.TOPUP)
@Slf4j
public class TopupV2Controller extends BaseController {
	@Autowired
	OrderService orderService;
	
	@Autowired
	InvoiceService invoiceService;
	
	@Autowired
	ProviderServiceClient providerServiceClient;
	
	@CrossOrigin(origins = "*")
	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity index(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		// authorize request
		log.info("Request authorize topup v2: " + request);
		super.validateRequest(request);
		
		requestBody = mapper.writeValueAsString(request);
		
		request.setProviderCode(JConstants.TOPUP);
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
		order.setProviderCode(JConstants.TOPUP);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		// append approve request
		log.info("STEP 1: Request payBill: " + request);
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
			order = orderService.save(order);
			
			return response(order.getVO());
		} catch(ImediaTopupException e) {
			order.setServiceProvider(JConstants.XPAY);
			order = orderService.save(order);
			taction.setOrder(order);
			taction.setUseBackup(true);
			taction.approve();
			
			Order order2 = orderService.findOne(order.getId()).get();
			order2.setStatus(TransactionStatus.APPROVED.name());
			orderService.save(order2);
			
			return response(order2.getVO());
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
		
//		return response(orderVO);
	}
}
