package vn.paytech.provider.gateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderRequest;
import vn.paytech.provider.gateway.io.insurance.InsuranceQueryRequest;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CalculatePremium;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CreatePolicy;
import vn.paytech.provider.gateway.service.facade.InsuranceFacade;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API + URI.V1 + URI.INSURANCE)
public class InsuranceController extends BaseController {

	@Autowired
	private InsuranceFacade insuranceFacade;

	// @formatter:off
	@PostMapping(value = "/calculate-premium")
	public ResponseEntity<?> calculatePremium(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody @Validated(CalculatePremium.class) InsuranceQueryRequest request) throws Exception {
	// @formatter:on
		log.info("[{}] Request insurance calculate premium : {}", traceId, mapper.writeValueAsString(request));
		return response(insuranceFacade.calculatePremium(request, channel));
	}

	// @formatter:off
	@PostMapping(value = "/{id}/policies")
	public ResponseEntity<?> createPolicy(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@PathVariable(name = "id") String orderId,
			@RequestBody @Validated(CreatePolicy.class) InsuranceOrderRequest request) throws Exception {
		// @formatter:on
		log.info("[{}] Request create policy : Order[{}] - Data : {}", traceId, orderId, mapper.writeValueAsString(request));
		return response(insuranceFacade.createPolicy(traceId, channel, orderId, request));
	}

	// @formatter:off
	@GetMapping(value = "/{orderId}/policies/{requestId}")
	public ResponseEntity<?> inquiry(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@PathVariable(name = "orderId") String orderId,
			@PathVariable(name = "requestId") String requestId) throws Exception {
	// @formatter:on
		log.info("[{}] Request inquiry policy : Order[{}] - RequestId[{}]", traceId, orderId, requestId);
		return response(insuranceFacade.inquiry(orderId, requestId, channel));
	}

}
