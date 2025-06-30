package vn.paytech.provider.gateway.schedule;

import java.time.LocalDateTime;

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
import vn.paytech.provider.gateway.utils.SendNotificationUtilFacade;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Slf4j
public class ChangePasswordEvnSpcTask {
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;

	@Autowired
	EvnspcProvider evnspcProvider;
	
	@Autowired
	SendNotificationUtilFacade sendNotificationUtilFacade;
	
	@Value("${evnspc.username}")
	private String username;
	
	@Value("${gateway.routes.notification-paytech.report-bot-id}")
	private int botId;
	
	@Value("${gateway.routes.notification-paytech.report-group-id}")
	private int groupId;
	
//	@PostConstruct
//    public void onStartup() throws Exception {
//    	scheduledChangePassword(); // Gọi ngay khi ứng dụng khởi động
//    }
	
    //@Scheduled(cron = "0 0 3 L * ?") // 3h sáng ngày cuối cùng mỗi tháng
	public ChangePasswordResponse changPassword() throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception {
		
		String passToken = redisTemplate.opsForValue().get(username);
		String newPassword = Utils.uniqueNumeric(10)+"aA@";
		
		ChangePasswordRequest changePasswordRequest = ChangePasswordRequest.builder()
				.username(username)
				.oldPassword(passToken)
				.newPassword(newPassword)
				.build();
		
		log.info(">> Rquest changePassword: {}", new ObjectMapper().writeValueAsString(changePasswordRequest));
		
		ChangePasswordResponse changePasswordResponse = evnspcProvider.changePass(changePasswordRequest);
		
		if (changePasswordResponse.getStatus() != null && "Success".equalsIgnoreCase(changePasswordResponse.getStatus())) {

			// Xóa key Redis trước
			redisTemplate.delete(username);

			// Thêm key mới vào Redis
			redisTemplate.opsForValue().set(username, newPassword);
		}
		
		return changePasswordResponse;
	}
    
    //@Scheduled(cron = "0 0 3 L * ?") // 3h sáng ngày cuối cùng mỗi tháng
    public void scheduledChangePassword() {
        log.info(">> Starting scheduled password change at {}", LocalDateTime.now());

        int maxRetries = 3;
        int attempt = 0;

        while (attempt < maxRetries) {
            try {
                attempt++;
                log.info(">> Attempt {} to change password", attempt);
                
                ChangePasswordResponse response = changePasswordV2();

                if ("Success".equalsIgnoreCase(response.getStatus())) {
                    log.info(">> Password change successful on attempt {}", attempt);
                    break;
                } else {
                    log.error(">> Password change failed on attempt {} with response: {}", attempt, response);
                    
                    StringBuilder sb = new StringBuilder();
        			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("⚠️ *Cảnh báo Thay đổi mật khẩu EVNSPC thất bại:* ⚠️", 30), Utils.getAlignedString(LocalDateTime.now().toString(), 18)));
        			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Status:",25), Utils.getAlignedString(response.getStatus(),18)));
        			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Message:",25), Utils.getAlignedString(response.getMessage(),18)));
        			sendNotificationUtilFacade.sendTelegramMessage(botId, groupId, sb.toString());
                }

            } catch (Exception e) {
                log.error(">> Exception occurred during password change on attempt {}: {}", attempt, e.getMessage(), e);
                
                StringBuilder sb = new StringBuilder();
    			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("⚠️ *Cảnh báo Thay đổi mật khẩu EVNSPC thất bại:* ⚠️", 30), Utils.getAlignedString(LocalDateTime.now().toString(), 18)));
    			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Message:",25), Utils.getAlignedString("Có lỗi ngoại lệ",18)));
    			sendNotificationUtilFacade.sendTelegramMessage(botId, groupId, sb.toString());
            }

            if (attempt < maxRetries) {
                log.info(">> Retrying password change...");
            } else {
                log.error(">> Password change failed after {} attempts", maxRetries);
            }
        }

        log.info(">> Scheduled password change completed at {}", LocalDateTime.now());
    }

    public ChangePasswordResponse changePasswordV2() throws Exception {
        String passToken = redisTemplate.opsForValue().get(username);
        if (passToken == null) {
            throw new IllegalStateException(">> No password token found in Redis for username: " + username);
        }

        String newPassword = Utils.uniqueNumeric(10) + "aA@";

        ChangePasswordRequest changePasswordRequest = ChangePasswordRequest.builder()
                .username(username)
                .oldPassword(passToken)
                .newPassword(newPassword)
                .build();

        log.info(">> Requesting password change: {}", new ObjectMapper().writeValueAsString(changePasswordRequest));

        ChangePasswordResponse changePasswordResponse = evnspcProvider.changePass(changePasswordRequest);

        if ("Success".equalsIgnoreCase(changePasswordResponse.getStatus())) {
            log.info(">> Password change successful, updating Redis cache...");
            redisTemplate.delete(username);
            redisTemplate.opsForValue().set(username, newPassword);
        } else {
            log.warn(">> Password change returned non-success status: {}", changePasswordResponse.getStatus());
        }

        return changePasswordResponse;
    }
    
	
}
