package vn.paytech.provider.gateway.exception;

public class ProviderPendingResultException extends RestException {
	public ProviderPendingResultException(String status, String message) {
        super(status, message);
    }
}
