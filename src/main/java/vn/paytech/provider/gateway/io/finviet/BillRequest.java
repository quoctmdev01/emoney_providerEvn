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
public class BillRequest {
	String username;
	String password;
	String reqid;
	String reqtime;
	String serviceCode;
	String providerCode;
	String customerCode;
	String checksum;
	
	public void setEncryptPassword(String secretKey, String password) {
		// need to encrypt by call static method from FinvietUtils - to-do
		try {
			this.password = FinvietUtils.encryptPassword(secretKey, password);
		} catch (InvalidKeyException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchPaddingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalBlockSizeException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BadPaddingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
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
	
	public void setChecksumByHashKey(String hashKey) {
		this.checksum = FinvietUtils.hashChecksum(this.username + this.password + this.reqid + this.reqtime + this.serviceCode + this.providerCode + this.customerCode + hashKey);
	}
}
