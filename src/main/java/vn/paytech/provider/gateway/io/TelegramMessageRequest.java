package vn.paytech.provider.gateway.io;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelegramMessageRequest {

	private int botID;

	private int chatID;

	private String text;

}
