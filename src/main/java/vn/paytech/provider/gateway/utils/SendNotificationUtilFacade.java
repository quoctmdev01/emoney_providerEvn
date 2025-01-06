package vn.paytech.provider.gateway.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.io.TelegramMessageRequest;
import vn.paytech.provider.gateway.io.TelegramThreadMessageRequest;




@Component
public class SendNotificationUtilFacade {

	@Autowired
	private SendTelegramMessageUtil<TelegramMessageRequest> sendTelegramMessageUtilV1;

	@Autowired
	private SendTelegramMessageUtil<TelegramThreadMessageRequest> sendTelegramMessageUtilV2;
	
	public void sendTelegramMessage(int botID, int chatID, String text) {
		sendTelegramMessageUtilV1.sendTelegramMessage(new TelegramMessageRequest(botID, chatID, text));
	}

	public void sendTelegramMessage(String botID, String chatID, String threadID, String text) {
		sendTelegramMessage(botID, chatID, threadID, "Markdown", text);
	}

	public void sendTelegramMessage(String botID, String chatID, String threadID, String parseMode, String text) {
		sendTelegramMessageUtilV2
				.sendTelegramMessage(new TelegramThreadMessageRequest(botID, chatID, threadID, parseMode, text));
	}
	
}
