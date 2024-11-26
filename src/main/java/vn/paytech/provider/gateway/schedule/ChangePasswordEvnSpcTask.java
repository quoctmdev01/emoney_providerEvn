package vn.paytech.provider.gateway.schedule;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evnspc.request.ChangePasswordRequest;
import vn.paytech.provider.gateway.io.evnspc.response.ChangePasswordResponse;
import vn.paytech.provider.gateway.provider.evn.EvnspcProvider;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Slf4j
public class ChangePasswordEvnSpcTask {
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;

	@Autowired
	EvnspcProvider evnspcProvider;
	
	@Value("${evnspc.username}")
	private String username;
	
	//@Scheduled(cron = "20 0 6 * * ?")
	public ChangePasswordResponse changPassword() throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception {
		
		String passToken = redisTemplate.opsForValue().get(username);
		String newPassword = Utils.uniqueNumeric(10);
		
		ChangePasswordRequest changePasswordRequest = ChangePasswordRequest.builder()
				.username(username)
				.oldPassword(passToken)
				.newPassword(newPassword)
				.build();
		
		log.info(">> Rquest changePassword: {}", new ObjectMapper().writeValueAsString(changePasswordRequest));
		
		ChangePasswordResponse changePasswordResponse = evnspcProvider.changePass(changePasswordRequest);
		
		if (changePasswordResponse.getStatus() != null && changePasswordResponse.getStatus() == 0) {
			
			// xoa di truoc
			redisTemplate.opsForValue().set(username, newPassword);
		}
		
		return changePasswordResponse;
	}
	
}
