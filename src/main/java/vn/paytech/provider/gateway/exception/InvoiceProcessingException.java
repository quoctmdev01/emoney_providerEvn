package vn.paytech.provider.gateway.exception;

public class InvoiceProcessingException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public InvoiceProcessingException(String message) {
		super(message);
	}
}
