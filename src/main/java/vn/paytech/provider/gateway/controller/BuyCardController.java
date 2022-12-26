package vn.paytech.provider.gateway.controller;

import javax.validation.Valid;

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
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API)
@Slf4j
public class BuyCardController extends BaseController {
	OrderService orderService;
	InvoiceService invoiceService;
	ProviderServiceClient providerServiceClient;
	ProviderService providerService;
	
	public BuyCardController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, ProviderService providerService) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.providerService = providerService;
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.CARD + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity orderBuyCard(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		return null;
	}
}
