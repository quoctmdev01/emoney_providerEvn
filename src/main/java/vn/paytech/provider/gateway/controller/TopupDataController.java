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
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API + URI.V1 + URI.TOPUP_DATA)
@Slf4j
public class TopupDataController extends BaseController {
	@Autowired
	OrderService orderService;
	
	@Autowired
	InvoiceService invoiceService;
	
	@Autowired
	ProviderServiceClient providerServiceClient;
	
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
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
		}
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
		
		return response(orderVO);
	}
}
