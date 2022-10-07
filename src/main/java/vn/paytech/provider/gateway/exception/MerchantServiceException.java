package vn.paytech.provider.gateway.exception;

public class MerchantServiceException extends RestException {

    public MerchantServiceException(String message) {
        super(message);
    }

	public MerchantServiceException(String status, String message) {
		 super(status, message);
	}
}
