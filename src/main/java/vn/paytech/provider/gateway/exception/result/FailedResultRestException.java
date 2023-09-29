package vn.paytech.provider.gateway.exception.result;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JCode.TraceCode;
import vn.paytech.provider.gateway.exception.RestException;

public class FailedResultRestException extends RestException {

	private static final long serialVersionUID = 1L;

	public FailedResultRestException(CommonCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(EvnCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(EvnSpcProviderCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(MerchantCode message, Object data) {
		super(message, data);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(MerchantCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(OrderCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(ProviderCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(String status, String message) {
		super(status, message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public FailedResultRestException(TraceCode message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

}
