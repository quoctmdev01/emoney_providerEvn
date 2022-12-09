package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.utils.FinvietUtils;

@Getter
@Setter
public class TopupRequest extends BaseRequest {
	String telco;
	String phone;
	Long amount;
	
	public void setChecksumByHashKey(String hashKey) {
		this.checksum = FinvietUtils.hashChecksum(this.username + this.password + this.reqid + this.reqtime + this.phone + this.amount + hashKey);
	}
}
