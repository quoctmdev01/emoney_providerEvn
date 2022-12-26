package vn.paytech.provider.gateway.io.finviet;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BillInfoResponse extends BaseResponse {
	Long amount;
	Long minAmt;
	List<BillInfo> billInfos;
	CustomerInfo customerInfo;
	boolean isPartialPaymentAllowed;
}
