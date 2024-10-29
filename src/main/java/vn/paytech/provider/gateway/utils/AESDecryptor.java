/**
 * 
 */
package vn.paytech.provider.gateway.utils;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 */
@Slf4j
public class AESDecryptor {
	
	    private static final String AES_CBC_PADDING = "AES/CBC/PKCS5Padding"; // Sử dụng PKCS5 vì Java không hỗ trợ PKCS7, PKCS5 hoạt động tương tự.
	    //private static final String ENCRYPTION_KEY = "pPaIIpKpEKW8dxoL"; // Khóa mã hóa của bạn

	    public static String decrypt(String encryptedText, String ENCRYPTION_KEY) {
	        try {
	            // Chuyển đổi chuỗi base64 sang dạng byte
	            byte[] encryptedBytes = Base64.decodeBase64(encryptedText);
	            
	            // Tạo khóa và cấu hình AES
	            SecretKey secretKey = new SecretKeySpec(ENCRYPTION_KEY.getBytes(), "AES");
	            Cipher cipher = Cipher.getInstance(AES_CBC_PADDING);

	            // Không có IV được cung cấp, nên sử dụng IV toàn 0
	            IvParameterSpec ivSpec = new IvParameterSpec(new byte[16]); // IV 16 byte toàn 0

	            // Khởi tạo chế độ giải mã
	            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);
	            
	            // Thực hiện giải mã
	            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
	            
	            return new String(decryptedBytes); // Chuyển byte thành chuỗi

	        } catch (Exception e) {
	            e.printStackTrace();
	            log.info(">> Gặp lỗi khi mã hóa Amount: {}", e.getMessage());
	            throw new RuntimeException("Giải mã thất bại");
	        }
	    }

	    public static void main(String[] args) {
	        String encryptedText = "ODwkpEwAVZ5sBANVXl4bRg==";
	        String decryptedText = decrypt(encryptedText, "pPaIIpKpEKW8dxoL");
	        System.out.println("Chuỗi giải mã: " + decryptedText);
	    }

}
