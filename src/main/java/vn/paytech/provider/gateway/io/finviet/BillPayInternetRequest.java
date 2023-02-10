package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.utils.FinvietUtils;

@Getter
@Setter
public class BillPayInternetRequest extends BaseBillRequest {
	Long amount;
	boolean payAll;
	String areaCode;
	
	
	public void setChecksumByHashKey(String hashKey) {
		this.checksum = FinvietUtils.hashChecksum(this.username + this.password + this.reqid + this.reqtime + this.serviceCode + this.providerCode + this.customerCode + this.amount + this.payAll + hashKey);
	}
}
