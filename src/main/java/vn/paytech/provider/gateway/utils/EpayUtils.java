/**
 * 
 */
package vn.paytech.provider.gateway.utils;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

import javax.annotation.PostConstruct;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;
import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;


/**
 * @author Admin
 *
 */

@Component
@Data
public class EpayUtils {
	@Value("${epay.pathPrivateKey}")
	private String pathPrivateKey;
	
	@Value("${epay.pathPublicKey}")
	private String pathPublicKey;
	
	private static String private_key;
	private static String public_key;
	
	@PostConstruct
	private void init() {
		private_key = Readfile(pathPrivateKey);
		public_key 	= Readfile(pathPublicKey);
	}

	
	//Read key
	private String Readfile(String path) {
		String xau = "";
		try {
//			String pathConfig	=	new RootConfig().getRoot() +"src/main/resources/"+ path;
//			
//			FileInputStream fstream = new FileInputStream(pathConfig);
//			DataInputStream in = new DataInputStream(fstream);
//			BufferedReader br = new BufferedReader(new InputStreamReader(in));
//			String strLine;
//			while ((strLine = br.readLine()) != null) {
//				xau += strLine + " ";
//			}
//			xau = xau.trim();
//			xau = xau.replace(" ", "\n");
//			br.close();
//			in.close();
//			fstream.close();
			InputStream keyfis = CryptoSecurity.class.getClassLoader().getResourceAsStream(path);
	        
	        byte[] encKey = new byte[keyfis.available()];
	        keyfis.read(encKey);
	        keyfis.close();

	        xau = new String(encKey);
	        xau = xau.replace("\r", "").replace("\n", "");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return xau;
	}
	
	public static String sign(String data){
		try {
			BASE64Decoder decode = new BASE64Decoder();
			byte[] privateKeyBytes = decode.decodeBuffer(private_key);
			PrivateKey privateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(privateKeyBytes));
			Signature rsa = Signature.getInstance("SHA256withRSA");
			rsa.initSign(privateKey);
			rsa.update(data.getBytes());
			
			BASE64Encoder encoder = new BASE64Encoder();
			return encoder.encode(rsa.sign());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static String signV2(String data) throws Exception {
		try {
			
			
			
			byte[] bprivateKey = Base64.getDecoder().decode(private_key);
			Security.addProvider(new BouncyCastleProvider());
			PrivateKey key = KeyFactory.getInstance("RSA").generatePrivate((new PKCS8EncodedKeySpec(bprivateKey)));
			Signature signer = Signature.getInstance("SHA1withRSA");
			signer.initSign(key);
			signer.update(data.getBytes());
			return (Base64.getEncoder().encodeToString(signer.sign()));
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static boolean verify(String data, String sign){
		try {
			BASE64Decoder decode = new BASE64Decoder();
			byte[] publicKeyBytes = decode.decodeBuffer(public_key);
			PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(publicKeyBytes));
			Signature rsa = Signature.getInstance("SHA256withRSA");
			rsa.initVerify(publicKey);
			rsa.update(data.getBytes());
			byte[] signByte = decode.decodeBuffer(sign);
			return (rsa.verify(signByte));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	public static void main(String[] args) {
		String key = "MIICXQIBAAKBgQDxKvym+x4OVaNM5tl5vprrD/y6sHRsm+4ERJWLUO9dR+TsH+v+ex3KR4RXPnwxamGaCkdfC0G0+RokepTFMzGyzrRX3966BNoUSzsmHNg+9PHM7xPUBoqskYOX60RxdirulMxHh0vUASZZw3kgq+vY/fhuRTTciWSuMX+yr2gJfwIDAQABAoGAfI9gSPpgbrTqkBiXcJrytr/eH6ptp37t80RdHMSjrMEqSo6+PATowQYpI0qBqKAyYvY2IK/WsxsJ1pd9aVDktF4FCrozNDB76vcy1Zol8PrSOoitKaG6XuQp/hPjRtlvonPHtTrxkjDZ80bUYZXBIIzwEKjlqP5ZG0+ANJvWyAECQQD4h2snQGjsBdlT8LeueIKD1/ZpkMhHj/mCbTcPI6ELJIrpNBZjPuwJHSb5rcqprVcnPUhZm9RwakJFtEZ4wfwBAkEA+GrrpyfuIULOOWpi9U0lMO9S26RCn7yMsgKsxza704EP4l1STLXqXPh9oiTg9naTs71teWEBeOoDLx3V/UAFfwJBAL5CFSLgaTI+rAhZoJRdRzUdkFNydhBqxM03RM4/LVs1Z25t5LGnitTTT3IWvK42uCCfBpMq+2/vuLpZ7xUlFAECQEzIt7g+JmPPg3DJynap9sHuZ30Og61eGVr4arFU4K+aZ+9/Cu49GIjOIf8ZSRPFSRg4h/sJmevm4T8SCM+zlz8CQQDEvJq44G68004EXxLCBqMeEBMPCPk8W29KktT4jkM54xDqcP7QZRSvw8XkIGm3mEOGM742SKu0GmAM9aYtWYQM";
		long time	=	System.currentTimeMillis();
		SimpleDateFormat formatter= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date(time);
		
		String requestTime 	= 	formatter.format(date);
		String requestId	=	"EPAY" + String.valueOf(time/1000);
		
		String sign		=	sign(requestId);
		
		System.out.println(">>> RequestData: "+requestId);
		System.out.println(">>> Signature: 	 "+sign);
		System.out.println(">>> RequestTime: "+requestTime);
	}
	

}
