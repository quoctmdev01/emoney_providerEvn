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
public class BaseRequest {
	String username;
	String password;
	String reqid;
	String reqtime;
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
}
