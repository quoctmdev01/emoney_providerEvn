package vn.paytech.provider.gateway.exception;

import vn.paytech.provider.gateway.common.JCode.CommonCode;

public class ProviderPendingResultException extends RestException {
	public ProviderPendingResultException(String status, String message) {
        super(status, message);
    }
	
	public ProviderPendingResultException(CommonCode message) {
		super(message.code);
	}
}
