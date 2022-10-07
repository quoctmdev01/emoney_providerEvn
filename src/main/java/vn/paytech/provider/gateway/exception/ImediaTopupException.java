package vn.paytech.provider.gateway.exception;

import vn.paytech.provider.gateway.common.JCode.*;

public class ImediaTopupException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public ImediaTopupException(String message) {
		super(message);
	}

	public ImediaTopupException(String status, String message) {
		 super(status, new Throwable(message));
	}
	
//	public ImediaTopupException(UserCode message) {
//		super(message.code);
//	}
	
	public ImediaTopupException(MerchantCode message) {
		super(message.code);
	}
	
	public ImediaTopupException(ProviderCode message) {
		super(message.code);
	}
	
//	public ImediaTopupException(WalletCode message) {
//		super(message.code);
//	}
//	
//	public ImediaTopupException(BankCode message) {
//		super(message.code);
//	}
//	
//	public ImediaTopupException(NotifyCode message) {
//		super(message.code);
//	}
	
	public ImediaTopupException(CommonCode message) {
		super(message.code);
	}
}
