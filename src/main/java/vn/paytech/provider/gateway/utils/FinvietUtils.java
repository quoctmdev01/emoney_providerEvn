package vn.paytech.provider.gateway.utils;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.digest.DigestUtils;

import com.google.common.base.Charsets;
import com.google.common.hash.Hashing;

import lombok.extern.slf4j.Slf4j;
import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

@Slf4j
public class FinvietUtils {
	public static String encryptPassword(String secretKey, String password) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {
		try {
			byte[] arrayBytes = secretKey.getBytes();
			KeySpec ks = new DESedeKeySpec(arrayBytes);
			SecretKeyFactory skf = SecretKeyFactory.getInstance("DESede");
			Cipher cipher = Cipher.getInstance("DESede");
			SecretKey seckey = skf.generateSecret(ks);
			cipher.init(Cipher.ENCRYPT_MODE, seckey);
			byte[] plainByte = password.getBytes("UTF8");
			byte[] encryptedByte = cipher.doFinal(plainByte);
			return Base64.getEncoder().encodeToString(encryptedByte);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static String hashChecksum(String plainText) {
		log.info("plainText: " + plainText);
		return Base64.getEncoder().encodeToString(DigestUtils.sha1(plainText));
	}
}
