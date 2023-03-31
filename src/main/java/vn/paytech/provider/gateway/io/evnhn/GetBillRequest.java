package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class GetBillRequest extends BaseRequest {
	String mgrCode;
	String custCode;
	String bankCode;
		
	public GetBillRequest(String mgrCode, String custCode, String bankCode, long time, int apiAccId, String signature) {
		super(time, apiAccId, signature);
		this.mgrCode = mgrCode;
		this.custCode = custCode;
		this.bankCode = bankCode;
	}
}
