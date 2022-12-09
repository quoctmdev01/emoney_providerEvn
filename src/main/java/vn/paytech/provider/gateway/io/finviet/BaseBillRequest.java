package vn.paytech.provider.gateway.io.finviet;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.utils.FinvietUtils;

@Getter
@Setter
public class BaseBillRequest extends BaseRequest {
	String serviceCode;
	String providerCode;
	String customerCode;
	
	
	
	public void setProviderCodeByMapping(String providerCode) {
		switch (providerCode) {
		case "evnhanoi":
			this.providerCode = "hn";
		case "evnhcm":
			this.providerCode = "hcm";
		default:
			this.providerCode = providerCode;
		}
	}
}
