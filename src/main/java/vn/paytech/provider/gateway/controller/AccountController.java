package vn.paytech.provider.gateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evnspc.request.ChangePasswordRequest;
import vn.paytech.provider.gateway.io.evnspc.request.GotPasswordRequest;
import vn.paytech.provider.gateway.io.evnspc.request.RegisterAccountRequest;
import vn.paytech.provider.gateway.io.evnspc.request.ResetPasswordRequest;
import vn.paytech.provider.gateway.provider.evn.EvnspcProvider;
import vn.paytech.provider.gateway.schedule.ChangePasswordEvnSpcTask;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API + URI.ACCOUNT)
@Slf4j
public class AccountController extends BaseController {
	@Autowired
	EvnspcProvider evnspcProvider;
	
	@Autowired
	ChangePasswordEvnSpcTask changePasswordEvnSpcTask;

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/register", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<?> register(@RequestBody RegisterAccountRequest registerAccountRequest) throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		log.info("Request register: " + mapper.writeValueAsString(registerAccountRequest));

		return response(evnspcProvider.registerAccount(registerAccountRequest));
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/gotPassword", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<?> gotPassword(GotPasswordRequest gotPasswordRequest) throws JsonProcessingException {
		log.info("Request gotPassword: " + mapper.writeValueAsString(gotPasswordRequest));

		return null;
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/resetPass", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<?> resetPass(ResetPasswordRequest resetPasswordRequest) throws JsonProcessingException {
		log.info("Request resetPass: " + mapper.writeValueAsString(resetPasswordRequest));

		return null;
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/changePass", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<?> changePass(@RequestBody ChangePasswordRequest changePasswordRequest) throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		log.info("Request changePass: " + mapper.writeValueAsString(changePasswordRequest));

		return response(evnspcProvider.changePass(changePasswordRequest));
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V2 + URI.EVN + "/changePass", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<?> changePassV2() throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {

		return response(changePasswordEvnSpcTask.changePasswordV2());
	}

}
