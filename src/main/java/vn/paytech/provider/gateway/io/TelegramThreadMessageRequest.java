package vn.paytech.provider.gateway.io;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelegramThreadMessageRequest {

	private String botID;

	private String chatID;
	
	private String threadID;
	
	private String parseMode;

	private String text;

}
