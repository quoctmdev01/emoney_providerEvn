package vn.paytech.provider.gateway.channel;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.EncodedKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.commons.codec.binary.Base64;
import org.apache.tomcat.util.buf.HexUtils;
import org.json.JSONObject;
import org.json.XML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.Telco;
import vn.paytech.provider.gateway.common.JConstants.TopupAccountType;
import vn.paytech.provider.gateway.config.ConfigProperties;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.MerchantServiceException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.imedia.ImediaTopupRequest;
import vn.paytech.provider.gateway.io.imedia.ImediaTopupResponse;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.PhoneUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.OrderVO;

@Component
@Scope("prototype")
@Slf4j
@Getter
@Setter
@RefreshScope
public class ImediaChannel extends CoreChannel {
	
	@Autowired
    private RedisTemplate redisTemplate;
	
	@Value("${imedia.username}")
	private String mUsername;

	@Value("${imedia.password}")
	private String password;

	@Value("${imedia.privateKey}")
	private String privateKey;

	@Value("${imedia.publicKey}")
	private String publicKey;

	@Value("${imedia.baseUrl}")
	private String baseUrl;
	
	@Value("${imedia.tokenExpireHour}")
	private int tokenExpireHour;
	
	@Autowired
	ConfigProperties configProp;
	
	private OrderVO order;
	
	private Invoice invoice;
	
	private boolean repay;
	
	String token_ = "";
	public String username = "";
	
	private static final String XML_LOGIN_REQUEST = "<Envelope xmlns=\"http://schemas.xmlsoap.org/soap/envelope/\"><Body><signInAsPartner xmlns=\"http://interfaces.itopup.vnptepay.vn\"><username>[username]</username>" + "<password>[password]</password>" + "</signInAsPartner></Body>" + "</Envelope>";
	private static final String keyImediaTokenDefault = "imedia_token_default_gw2";
	private static final String keyImediaTokenEpoint = "imedia_token_epoint_gw2";
	private static final String keyImediaTokenMyPoint = "imedia_token_mypoint_gw2";
	private static final String keyImediaTokenTellerV2 = "imedia_token_teller_v2_gw2";
	
	private static final String XML_TOPUP_REQUEST = "<Envelope xmlns=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<Body>"
			+ "<requestHandle xmlns=\"http://interfaces.itopup.vnptepay.vn\">" + "<requestData>[string]</requestData>"
			+ "</requestHandle>" + "</Body>" + "</Envelope>";
	
	private String imediaProviderCode;
	private int imediaAccountType = 0;
	
	
	private void setImediaAccountTypeAndProviderCode() {
		
		Telco telco = PhoneUtils.GetTelcoNameBrPrefix(order.getCustomerId());
		if(Utils.isNotEmpty(order.getServiceCode())) {
			telco = Telco.valueOf(order.getServiceCode());
		}
		switch (order.getProviderCode()) {
		case JConstants.TOPUP:
			switch (telco) {
			case Viettel:
				imediaProviderCode = "Viettel";
				break;
			case Vinaphone:
				imediaProviderCode = "Vinaphone";
				break;
			case Gmobile:
				imediaProviderCode = "Beeline";
				break;
			case Mobifone:
				imediaProviderCode = "Mobifone";
				break;
			case Vietnamobile:
				imediaProviderCode = "VNmobile";
				break;
			default:
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			break;
		case JConstants.TOPUP_DATA:
			switch (telco) {
			case Viettel:
				// môi trường dev thì providerCode của Viettel khác
				imediaProviderCode = Utils.isDev(env) ? "DataVTT" : "DataVTT2";
				break;
			case Vinaphone:
				imediaProviderCode = "DataVNP";
				break;
			case Mobifone:
				imediaProviderCode = "DataVMS";
				break;
			default:
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			break;
		default:
			break;
		}
		
		
		
		if(Utils.isNotEmpty(order.getCustomerType())) {
			TopupAccountType accountType = TopupAccountType.valueOf(order.getCustomerType());
			
			switch (accountType) {
			case POSTPAID:
				imediaAccountType = 1;
				break;
			case PREPAID:
				imediaAccountType = 0;
				break;
			default:
				imediaAccountType = 0;
				break;
			}
		}
	}
	
	public String loginGetToken() {
		log.debug("Channel TOPUP: " + order.getChannel().toUpperCase());
		String keyImediaToken = null;
		String loginReq = "";

		// điều hướng mỗi channel là 1 tài khoản riêng
		switch (order.getChannel().toUpperCase()) {
//		case JConstants.MYPOINT:
//			keyImediaToken = keyImediaTokenMyPoint;
//			loginReq = XML_LOGIN_REQUEST.replace("[username]", mUsername4Mypoint).replace("[password]", password4Mypoint);
//			username = mUsername4Mypoint;
//			break;
//		case JConstants.EPOINT:
//			keyImediaToken = keyImediaTokenEpoint;
//			loginReq = XML_LOGIN_REQUEST.replace("[username]", mUsername4Epoint).replace("[password]", password4Epoint);
//			username = mUsername4Epoint;
//			break;
		case JConstants.TELLER_V2:
			keyImediaToken = keyImediaTokenTellerV2;
			
			setPropertiesConfigByChannel(JConstants.TELLER_V2, order.getServiceProviderRequest());
			
			loginReq = XML_LOGIN_REQUEST.replace("[username]", username).replace("[password]", password);
			break;
		case JConstants.TEST:
			keyImediaToken = keyImediaTokenTellerV2;
			
			setPropertiesConfigByChannel(JConstants.TELLER_V2, order.getServiceProviderRequest());
			
			loginReq = XML_LOGIN_REQUEST.replace("[username]", username).replace("[password]", password);
			break;
		default:
			keyImediaToken = keyImediaTokenDefault;
			loginReq = XML_LOGIN_REQUEST.replace("[username]", mUsername).replace("[password]", password);
			username = mUsername;
			break;
		}
		
//		if(Utils.isNotProduct(env)) {
//			token_ = "123123";
//			return token_;
//		}
		
		try {
			String imediaToken = "";
			
			// kiểm tra token còn lưu ở redis ko, nếu có thì lấy ra
			if (Utils.isNotEmpty(keyImediaToken)) {
				imediaToken = String.valueOf(redisTemplate.opsForValue().get(keyImediaToken));
				token_ = Utils.isNotEmpty(imediaToken) ? imediaToken : "";
			}
			
			// nếu token sau khi check từ redis ra bị trống thì sẽ login sang imedia để lấy lại token mới
			if (Utils.isEmpty(token_)) {
				log.info("SOAP IMEDIA LOGIN URL: " + baseUrl);
				log.info("SOAP IMEDIA LOGIN REQUEST: " + loginReq);
				String soapRp = sendSoapRequest(baseUrl, loginReq);
				log.info("SOAP IMEDIA LOGIN RESPONSE: " + soapRp);
				JSONObject jsonObject = XML.toJSONObject(soapRp);
				JSONObject jsonEnvelope = jsonObject.getJSONObject("soapenv:Envelope")
						.getJSONObject("soapenv:Body").getJSONObject("ns1:signInAsPartnerResponse")
						.getJSONObject("signInAsPartnerReturn");
				token_ = jsonEnvelope.getJSONObject("token").get("content").toString();

				// push vào redis để sử dụng lại sau với thời gian là thời gian hết hạn token
				// mặc định là 24h hết hạn nên để là 23h cho sông sênh
				redisTemplate.opsForValue().set(keyImediaToken, token_, tokenExpireHour, TimeUnit.HOURS);
			}
			
			if (Utils.isEmpty(token_)) {
				throw new RestException(MerchantCode.MERCHANT_ERROR);
			}
			
			return token_;
			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			// có thực hiện cảnh báo nếu lỗi ngay tại đây ko?
			
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}
	
	private void setPropertiesConfigByChannel(String channel, String serviceProviderRequest) {
		username = configProp.getConfigValue(String.format("imedia.%s.%s.username", serviceProviderRequest.toLowerCase(), channel.toLowerCase()));
		password = configProp.getConfigValue(String.format("imedia.%s.%s.password", serviceProviderRequest.toLowerCase(), channel.toLowerCase()));
		if(Utils.isEmpty(username)) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
	}

	public int process() throws Exception {
		int result = 1;
		
		int tryNum = 0;

		while (result != 0 && tryNum < 3) {
			try {
				if (tryNum > 0 && result == -7) {
					log.info("retry no " + tryNum + " - tid: " + invoice.getId() + " - customerId: "
							+ order.getCustomerId());
					Thread.sleep(5000);
					result = process(tryNum);
				} else if (tryNum == 0) {
					result = process(tryNum);
				}
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				throw e;
			}
			tryNum++;
		}
		
		return result;
	}
	
	private int process(int tryNum) throws MerchantServiceException {

//		Telco telco = PhoneUtils.GetTelcoNameBrPrefix(order.getCustomerId());
//		if (telco == null) {
//			String msg = String.format(
//					"⚠️ Cảnh báo giao dịch TOPUP qua iMedia thất bại !!!⚠️\n- Mã GD: %s\n- SĐT: %s\n- Telco: %s\n- Amount: %s\n- Tài khoản: %s\n- Lỗi: [%s] %s\n====================\n- sysTransId: %s",
//					invoice.getId(), invoice.getCustomerId(), invoice.getProvider().getName(),
//					Utils.VND(invoice.getAmount()), username, "SYSTEM", "telco is null", "0");
////			this.warningTelegram(msg, "topupRequest");
//			throw new RestException(MerchantCode.PHONE_INVALID);
//		}

		String invoiceId = invoice.getId();

		if (repay) {
			invoiceId += "_REPAY_" + DateUtils.toNow();
		}

		if (tryNum > 0) {
			invoiceId += "_try_" + tryNum;
		}
		
		setImediaAccountTypeAndProviderCode();

		ImediaTopupRequest merchantReqObj = new ImediaTopupRequest(1200, username, null, invoiceId, null, order.getCustomerId(),
				imediaProviderCode, invoice.getAmount().intValue(), "sig", token_, "reqtime");
		merchantReqObj.setAccountType(imediaAccountType);
		String data = merchantReqObj.getUsername() + "|" + merchantReqObj.getRequestID() + "|"
				+ merchantReqObj.getToken() + "|" + merchantReqObj.getOperation();
		
		log.info("plainData for gen signature: " + data);
		
		try {
			String signature = generateSignature(data);

			merchantReqObj.setSignature(signature);

			String jsonString = mapper.writeValueAsString(merchantReqObj);
			
			String xmlReq = XML_TOPUP_REQUEST;
			String finalXmlReq = xmlReq.replace("[string]", jsonString);

			log.info("SOAP IMEDIA TOPUP REQUEST. Imedia Topup Phone: " + order.getCustomerId() + " - " + finalXmlReq);

			String soap2Rp = "";

			 // for dev and testing
//			if (Utils.isProduct(env)) {
				soap2Rp = sendSoapRequest(baseUrl, finalXmlReq);
				log.info("SOAP IMEDIA TOPUP RESPONSE. Imedia Topup Phone: " + order.getCustomerId() + " - " + soap2Rp);
//			} else {
//				return 0;
//			}

			JSONObject jsonObject = XML.toJSONObject(soap2Rp);
			JSONObject jsonEnvelope = jsonObject.getJSONObject("soapenv:Envelope").getJSONObject("soapenv:Body")
					.getJSONObject("ns1:requestHandleResponse").getJSONObject("requestHandleReturn");
			String jsonRp = jsonEnvelope.getString("content");
			ImediaTopupResponse merchantRes = (ImediaTopupResponse) mapper.readValue(jsonRp, ImediaTopupResponse.class);// (MerchantRes)
																								// mapper.convertValue(jsonRp,
																								// MerchantRes.class);

			// check balance sắp hết tiền
			this.checkBalanceAtProvider(merchantRes, username);

			invoice.setResponseData(jsonRp);
			invoice.setRefId(String.valueOf(merchantRes.getSysTransId()));
//			errorCode + "|" + requestID + "|" + sysTransId
//			+ "|" + token
			String signData = merchantRes.getErrorCode() + "|" + merchantRes.getRequestID() + "|"
					+ merchantRes.getSysTransId() + "|" + token_;

//			PublicKey publicKey_ = KeyFactory.getInstance("RSA")
//					.generatePublic(new X509EncodedKeySpec(java.util.Base64.getDecoder().decode(ImdPubKeyStr)));

			java.util.Base64.Decoder decoder = java.util.Base64.getDecoder();
			publicKey = publicKey.replaceAll("\\s", "");
			byte[] decodeKey = Base64.decodeBase64(publicKey.getBytes());
			/* Generate public key. */
			X509EncodedKeySpec ks = new X509EncodedKeySpec(decodeKey);
			KeyFactory kf = KeyFactory.getInstance("RSA");
			PublicKey publicKey_ = kf.generatePublic(ks);

			boolean isVerify = verifySha2Hex(signData, merchantRes.getSignature(), publicKey_);
			// code == 0; success
			if (!isVerify) {
				log.info("Sai chữ ký khi verify signature imedia trả về <==== bỏ qua vì đang dựa vào trạng thái trả về");
			}
			if (merchantRes.getErrorCode() != 0) {
//            	log.info(merchantRes.getErrorMessage());

				// lỗi thì gửi sang tele
				String msg = String.format(
						"⚠️ Cảnh báo giao dịch TOPUP qua iMedia thất bại khi requestTopup!!!⚠️\n- Mã GD: %s\n- SĐT: %s\n- Telco: %s\n- Amount: %s\n- Tài khoản: %s\n- Lỗi: [%s] %s\n====================\n- sysTransId: %s",
						merchantReqObj.getRequestID(), merchantReqObj.getTargetAccount(),
						merchantReqObj.getProviderCode(), Utils.VND((long) merchantReqObj.getTopupAmount()),
						merchantReqObj.getUsername(), merchantRes.getErrorCode() + "", merchantRes.getErrorMessage(),
						merchantRes.getSysTransId());
				this.warningTelegram(msg, "topupRequest");

//            	return 1;
//            	throw new MerchantServiceException(merchantRes.getErrorMessage());
			}
			return merchantRes.getErrorCode();
		} catch (Exception e) {
			// TODO: handle exception
			log.error(e.getMessage(), e);
			String msg = String.format(
					"⚠️ Cảnh báo giao dịch TOPUP qua iMedia thất bại !!!⚠️\n- Mã GD: %s\n- SĐT: %s\n- Telco: %s\n- Amount: %s\n- Tài khoản: %s\n- Lỗi: [%s] %s\n====================\n- sysTransId: %s",
					invoice.getId(), invoice.getCustomerId(), invoice.getProvider().getName(),
					Utils.VND(invoice.getAmount()), username, "SYSTEM_2", e.getMessage(), "0");
			this.warningTelegram(msg, "topupRequest");
//            throw new MerchantServiceException(e.getMessage());
			return 1;
		}
	}
	
	private void checkBalanceAtProvider(ImediaTopupResponse merchantRes, String username) {
		// TODO Auto-generated method stub
		if (merchantRes.getMerchantBalance() < 1000000L) {
			String msg = "⚠️ Tài khoản " + username + " tại iMedia chỉ còn " + merchantRes.getMerchantBalance() + " ⚠️";
		}
	}
	
	public int inquiry() throws Exception {
		Map<String, Object> response = mapper.readValue(invoice.getResponseData(), Map.class);
		String invoiceId = (String) response.get("requestID");
		ImediaTopupRequest merchantReqObj = new ImediaTopupRequest(1300, username, null, invoiceId, null, order.getCustomerId(),
				imediaProviderCode, invoice.getAmount().intValue(), "sig", token_, "reqtime");
		String data = merchantReqObj.getUsername() + "|" + merchantReqObj.getRequestID() + "|"
				+ merchantReqObj.getToken() + "|" + merchantReqObj.getOperation();;
		String signature = generateSignature(data);
		merchantReqObj.setSignature(signature);
		
		String jsonString = mapper.writeValueAsString(merchantReqObj);
		String xmlInquiry = XML_TOPUP_REQUEST.replace("[string]", jsonString);
		
		log.info("SOAP IMEDIA INQUIRY REQUEST. Imedia Topup Phone: " + order.getCustomerId() + " - " + xmlInquiry);
		
		String soap2Rp = sendSoapRequest(baseUrl, xmlInquiry);
		log.info("SOAP IMEDIA TOPUP RESPONSE. Imedia Topup Phone: " + order.getCustomerId() + " - " + soap2Rp);
		
		JSONObject jsonObject = XML.toJSONObject(soap2Rp);
		JSONObject jsonEnvelope = jsonObject.getJSONObject("soapenv:Envelope").getJSONObject("soapenv:Body")
				.getJSONObject("ns1:requestHandleResponse").getJSONObject("requestHandleReturn");
		String jsonRp = jsonEnvelope.getString("content");
		ImediaTopupResponse merchantRes = (ImediaTopupResponse) mapper.readValue(jsonRp, ImediaTopupResponse.class);
		
		return merchantRes.getErrorCode();
	}
	
	private String signSha2(String data, PrivateKey privateKey) {
		try {
			Signature rsa = Signature.getInstance("SHA256withRSA");
			rsa.initSign(privateKey);
			rsa.update(data.getBytes());
			// BASE64Encoder encoder = new BASE64Encoder();
			return java.util.Base64.getEncoder().encodeToString(rsa.sign());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	
	private boolean verifySha2Hex(String data, String sign, PublicKey publicKey) {
		try {
			Signature rsa = Signature.getInstance("SHA256withRSA");
			rsa.initVerify(publicKey);
			rsa.update(data.getBytes());
			// BASE64Decoder decode = new BASE64Decoder();

			byte[] signByte = HexUtils.fromHexString(sign);
			// decode.decodeBuffer(sign);
			return (rsa.verify(signByte));
		} catch (Exception e) {
//            e.printStackTrace();
		}
		return false;
	}
	
	private static String sendSoapRequest(String url_, String xmlData) throws Exception {
		StringBuffer result = new StringBuffer();
		try {
			java.net.URL url = new java.net.URL(url_);
			java.net.URLConnection conn = url.openConnection();

			HttpURLConnection httpConn = (HttpURLConnection) conn;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[xmlData.length()];
			buffer = xmlData.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();
			String SOAPAction = "http://tempuri.org/RequestTopup";
			// Set the appropriate HTTP parameters.
			httpConn.setRequestProperty("Content-Length", String.valueOf(b.length));
			httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			httpConn.setRequestProperty("SOAPAction", SOAPAction);
			httpConn.setRequestMethod("POST");
			httpConn.setDoOutput(true);
			httpConn.setDoInput(true);
			OutputStream out = httpConn.getOutputStream();
			// Write the content of the request to the outputstream of the HTTP
			// Connection.
			out.write(b);
			out.close();
			// Ready with sending the request.

			// Read the response.
			InputStreamReader isr = new InputStreamReader(httpConn.getInputStream());
			BufferedReader in = new BufferedReader(isr);
			String responseString = null;
			String outputString = null;
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				result.append(responseString);
			}

//			log.info("SOAP XML=" + xmlData);
//			log.info("RESPONSE FROM IMEDIA=" + result.toString() + "");
		} catch (Exception e) {
			log.error(e.getMessage(), e);
//			throw new RestException(MerchantCode.MERCHANT_ERROR);
			throw new ImediaTopupException(MerchantCode.IMEDIA_TOPUP_ERROR);
		}
		return result.toString();
	}
	
	private String generateSignature(String data) throws NoSuchAlgorithmException, InvalidKeySpecException {
		log.info("generating signature");
		privateKey = privateKey.replaceAll("\\s", "");
		KeyFactory factory = KeyFactory.getInstance("RSA");
		EncodedKeySpec privKeySpec = new PKCS8EncodedKeySpec(Base64.decodeBase64(privateKey.getBytes()));
		PrivateKey privateKey = factory.generatePrivate(privKeySpec);

		String signature = signSha2(data, privateKey);
		
		log.info("signature generated: " + signature);
		
		return signature;
	}
	
	private void warningTelegram(String msg, String context) {
		log.info("warning telegram error for: " + invoice.getId());
		if (Utils.isNotProduct(env)) {
			return;
		}
//		try {
//			TopupChangeModel changeModel = new TopupChangeModel();
//			changeModel.setBody(msg);
//			changeModel.setSubject(msg);
//			changeModel.setHtml(false);
//			changeModel.setFiles(new String[] {});
//			changeModel.setAction(JConstants.NOTIFY_EVENT);
//			changeModel.setType(JConstants.PAYTECH);
//			simpleSourceBean.publishTopupChange(JConstants.NOTIFY_EVENT, changeModel);
//		} catch (Exception e) {
//			log.error("Lỗi khi push kafka telegram notification! | " + context);
//		}
	}

	@Override
	public ClientHttpRequestFactory clientHttpRequestFactory() {
		return new HttpComponentsClientHttpRequestFactory();
	}
}
