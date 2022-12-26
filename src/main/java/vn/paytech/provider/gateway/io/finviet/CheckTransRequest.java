package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.utils.FinvietUtils;

@Getter
@Setter
public class CheckTransRequest {
	String username;
	String reqid;
	String checksum;
	
	public void setChecksumByHashKey(String hashKey) {
		this.checksum = FinvietUtils.hashChecksum(this.username + this.reqid + hashKey);
	}
}
