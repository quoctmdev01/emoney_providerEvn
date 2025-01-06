package vn.paytech.provider.gateway.utils.impl;

import java.util.LinkedHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import vn.paytech.provider.gateway.io.TelegramThreadMessageRequest;
import vn.paytech.provider.gateway.utils.SendTelegramMessageUtil;




@Component
public class SendTelegramThreadMessageUtilImpl implements SendTelegramMessageUtil<TelegramThreadMessageRequest> {

	private static Logger logger = LoggerFactory.getLogger(SendTelegramThreadMessageUtilImpl.class);

	@Value("${gateway.routes.notification-paytech.send-telegram-v2}")
	private String sendTelegramMessagePath;

	@Autowired
	private RestTemplate restTemplate;

	@Override
	public void sendTelegramMessage(TelegramThreadMessageRequest request) {
		@SuppressWarnings("rawtypes")
		ResponseEntity<LinkedHashMap> response = null;
		response = restTemplate.postForEntity(sendTelegramMessagePath, request, LinkedHashMap.class);
		logger.info("Response telegram request : {}", response);
	}

}
