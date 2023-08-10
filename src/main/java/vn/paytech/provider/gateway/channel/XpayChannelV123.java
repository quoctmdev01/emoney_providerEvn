package vn.paytech.provider.gateway.channel;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.io.xpay.partner.PartnerServiceLocator;
import vn.paytech.provider.gateway.io.xpay.partner.PartnerServiceSoap;
import vn.paytech.provider.gateway.io.xpay.v123.BalanceResponse;
import vn.paytech.provider.gateway.io.xpay.v123.CheckTransResponse;
import vn.paytech.provider.gateway.io.xpay.v123.MnpResponse;
import vn.paytech.provider.gateway.io.xpay.v123.PartnerRequest;
import vn.paytech.provider.gateway.io.xpay.v123.PrepaidResponse;
import vn.paytech.provider.gateway.io.xpay.v123.RequestType;
import vn.paytech.provider.gateway.io.xpay.v123.TopupResponse;
import vn.paytech.provider.gateway.utils.CryptoSecurity;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
@Getter
@Setter
@RefreshScope
public class XpayChannelV123 extends CoreChannel {
	@Value("${xpay.baseUrl}")
	String baseUrl;

	@Value("${xpay.username}")
	String username;

	@Value("${xpay.accId}")
	String accId;

	@Value("${xpay.keySecret}")
	String keySecret;

	PartnerServiceSoap soap;
	
	String privateKeyPath;
	String publicKeyPath;

	@PostConstruct
	private void connectXpayService() throws ServiceException {
		PartnerServiceLocator partnerServiceLocator = new PartnerServiceLocator();
		partnerServiceLocator.setPartnerServiceSoapEndpointAddress(baseUrl);
		soap = partnerServiceLocator.getPartnerServiceSoap();
		
		String environment = Utils.isProduct(env) ? "prod" : "dev";
		
		privateKeyPath = "XPay/" + environment + "/private_key.pem";
		publicKeyPath = "XPay/" + environment + "/public_key.pem";
	}

	public TopupResponse Topup(String requestid, String customerId, String amount, String productType, String requestType, String productCode) throws Exception {
		PartnerRequest request;
		TopupResponse resultResponse = new TopupResponse();
		CryptoSecurity sec = new CryptoSecurity(this.privateKeyPath, this.publicKeyPath);
		String signRule;
		String jsonRequest;
		URL url = new URL(baseUrl + "/" + requestType);
		HttpURLConnection con = (HttpURLConnection) url.openConnection();
		String result;

		request = new PartnerRequest();
		request.reqtype = requestType;
		request.username = username;
		request.acc_id = accId;
		request.time = DateUtils.getUnixTimestamp();
		request.requestid = accId + "_" + requestid + "_" + request.time + "_" + requestType.toUpperCase();
		request.topup_account = customerId;
		request.amount = amount;
		request.product_type = productType;
		if(requestType.equalsIgnoreCase(RequestType.TOPUP_DATA)) {
			request.provider_code = productCode;
		}

		signRule = getSignRules(request);
		request.checksum = sec.ComputeSha256Hash(signRule);
		request.signature = sec.GetSignature256(signRule);

		jsonRequest = request.ToJSonString();

		log.info("Send Topup : " + jsonRequest);

		con.setRequestMethod("POST");
		con.setRequestProperty("Content-Type", "application/json; utf-8");
		con.setRequestProperty("Accept", "application/json");
		con.setConnectTimeout(60000);
		con.setReadTimeout(60000);
		con.setDoOutput(true);

		try (OutputStream os = con.getOutputStream()) {
			byte[] input = jsonRequest.getBytes("utf-8");
			os.write(input, 0, input.length);
		}

		try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
			StringBuilder response = new StringBuilder();
			String responseLine = null;
			while ((responseLine = br.readLine()) != null) {
				response.append(responseLine.trim());
			}

			result = response.toString();
			log.info(result);
		}

		resultResponse = resultResponse.Deserialize(result);
		if (CheckSign_CheckSum(resultResponse.ToJSonString(), RequestType.CHECK_SUM, RequestType.TOPUP)) {
			log.info("Topup checksum ok !");
		} else {
			log.error("Topup checksum fail !");
		}

		if (CheckSign_CheckSum(resultResponse.ToJSonString(), RequestType.CHECK_SIGN, RequestType.TOPUP)) {
			log.info("Topup check signature ok !");
		} else {
			log.error("Topup check signature fail !");
		}

		return resultResponse;
	}

	private String getSignRules(PartnerRequest request) {
		String signRules = "";

		switch (request.reqtype) {
		case RequestType.GET_TELCO:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.topup_account + keySecret;
			break;
		case RequestType.BALANCE:
			signRules = request.reqtype + request.username + request.acc_id + request.time + keySecret;
			break;
		case RequestType.TOPUP:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.topup_account
					+ request.amount + request.product_type + keySecret;
			break;
		case RequestType.POSTPAID:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.topup_account
					+ request.amount + request.product_type + keySecret;
			break;
		case RequestType.PREPAID:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.amount
					+ request.product_type + request.quantity + keySecret;
			break;
		case RequestType.CHECKTRANS:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.trans_type
					+ request.partdata + keySecret;
			break;
		case RequestType.TOPUP_DATA:
			signRules = request.reqtype + request.username + request.acc_id + request.time + request.topup_account
			+ request.amount + request.product_type + request.provider_code + keySecret;
			break;
		default:
			break;
		}

		return signRules;
	}

	private boolean CheckSign_CheckSum(String resultresponse, String check_type, String trans_type) throws Exception {
		StringBuilder signRule;
		String checksum;
		CryptoSecurity sec = new CryptoSecurity(this.privateKeyPath, this.publicKeyPath);
		boolean result = false;
		Utils util = new Utils();
		BalanceResponse bal = new BalanceResponse();
		TopupResponse top = new TopupResponse();
		PrepaidResponse pre = new PrepaidResponse();
		CheckTransResponse trans = new CheckTransResponse();

		switch (trans_type) {
		case RequestType.BALANCE:
			bal = bal.Deserialize(resultresponse);
			signRule = new StringBuilder();
			signRule.append(bal.reqtype);
			signRule.append(bal.requestid);
			signRule.append(bal.state);
			signRule.append(bal.message);
			signRule.append(bal.balance);
			signRule.append(bal.tracenumber);
			signRule.append(bal.ord);
			signRule.append(bal.transtime);
			signRule.append(keySecret);

			switch (check_type) {
			case RequestType.CHECK_SUM:
				checksum = sec.ComputeSha256Hash(signRule.toString());
				if (checksum.equals(bal.checksum)) {
					result = true;
				}
				break;
			case RequestType.CHECK_SIGN:
				if (sec.VerifySignature256(signRule.toString(), bal.signature)) {
					result = true;
				}

				break;
			}
			break;
		case RequestType.TOPUP:
		case RequestType.POSTPAID:
			top = top.Deserialize(resultresponse);
			signRule = new StringBuilder();
			signRule.append(top.reqtype);
			signRule.append(top.requestid);
			signRule.append(top.state);
			signRule.append(top.message);
			signRule.append(top.balance);
			signRule.append(top.tracenumber);
			signRule.append(top.ord);
			signRule.append(top.transtime);
			signRule.append(top.topup_account);
			signRule.append(top.amount);
			signRule.append(top.product_type);
			signRule.append(keySecret);

			switch (check_type) {
			case RequestType.CHECK_SUM:
				checksum = sec.ComputeSha256Hash(signRule.toString());
				if (checksum.equals(top.checksum)) {
					result = true;
				}
				break;
			case RequestType.CHECK_SIGN:
				if (sec.VerifySignature256(signRule.toString(), top.signature)) {
					result = true;
				}

				break;
			}
			break;
		case RequestType.PREPAID:
			pre = pre.Deserialize(resultresponse);
			signRule = new StringBuilder();
			signRule.append(pre.reqtype);
			signRule.append(pre.requestid);
			signRule.append(pre.state);
			signRule.append(pre.message);
			signRule.append(pre.balance);
			signRule.append(pre.tracenumber);
			signRule.append(pre.ord);
			signRule.append(pre.transtime);
			signRule.append(pre.amount);
			signRule.append(pre.product_type);
			signRule.append(pre.quantity);
			signRule.append(keySecret);

			switch (check_type) {
			case RequestType.CHECK_SUM:
				checksum = sec.ComputeSha256Hash(signRule.toString());
				if (checksum.equals(pre.checksum)) {
					result = true;
				}
				break;
			case RequestType.CHECK_SIGN:
				if (sec.VerifySignature256(signRule.toString(), pre.signature)) {
					result = true;
				}

				break;
			}
			break;
		case RequestType.CHECKTRANS:
			trans = trans.Deserialize(resultresponse);
			signRule = new StringBuilder();
			signRule.append(trans.reqtype);
			signRule.append(trans.requestid);
			signRule.append(trans.state);
			signRule.append(trans.message);
			signRule.append(trans.tracenumber);
			signRule.append(trans.transtime);
			signRule.append(trans.partdata);
			signRule.append(keySecret);

			switch (check_type) {
			case RequestType.CHECK_SUM:
				checksum = sec.ComputeSha256Hash(signRule.toString());
				if (checksum.equals(trans.checksum)) {
					result = true;
				}
				break;
			case RequestType.CHECK_SIGN:
				if (sec.VerifySignature256(signRule.toString(), trans.signature)) {
					result = true;
				}

				break;
			}
			break;
		}

		return result;
	}

	public void xpayAlert(String message, boolean isHtml) {
		if (Utils.isNotProduct(env)) {
			return;
		}
//		telegramService.topupAlert(message, "xpay", isHtml);
	}

	
	public String getTelco(String requestid, String topup_account) throws NoSuchAlgorithmException, IOException {
		log.info("start getTelco");
		String telcoCode = "";
		
		PartnerRequest request;
		MnpResponse resultResponse = new MnpResponse();
		CryptoSecurity sec = new CryptoSecurity(this.privateKeyPath, this.publicKeyPath);
		String jsonRequest;
		String api = baseUrl + "/" + RequestType.GET_TELCO;
		log.info("getTelco url: " + api);
		URL url = new URL(api);
		HttpURLConnection con = (HttpURLConnection) url.openConnection();
		String result;
		String signRule;

		request = new PartnerRequest();
		request.reqtype = RequestType.GET_TELCO;
		request.username = username;
		request.acc_id = accId;
		request.time = DateUtils.getUnixTimestamp();
		request.requestid = accId + "_" + requestid + "_" + request.time + "_" + RequestType.GET_TELCO.toUpperCase();
		request.topup_account = topup_account;

		signRule = getSignRules(request);
		log.info("signRule: " + signRule);
		
		request.checksum = sec.ComputeSha256Hash(signRule);
		request.signature = sec.GetSignature256(signRule);

		jsonRequest = request.ToJSonString();

		log.info("Send Mnp : " + jsonRequest);

		con.setRequestMethod("POST");
		con.setRequestProperty("Content-Type", "application/json; utf-8");
		con.setRequestProperty("Accept", "application/json");
		con.setConnectTimeout(60000);
		con.setReadTimeout(60000);
		con.setDoOutput(true);

		try (OutputStream os = con.getOutputStream()) {
			byte[] input = jsonRequest.getBytes("utf-8");
			os.write(input, 0, input.length);
		}

		try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
			StringBuilder response = new StringBuilder();
			String responseLine = null;
			while ((responseLine = br.readLine()) != null) {
				response.append(responseLine.trim());
			}

			result = response.toString();
			log.info(result);
		}

		resultResponse = resultResponse.Deserialize(result);
		
		telcoCode = resultResponse.telco;
		
		return telcoCode;
	}
	
	public CheckTransResponse checkTrans(Invoice invoice, String trans_type, String partdata) throws IOException, NoSuchAlgorithmException {
		PartnerRequest request;
		CheckTransResponse resultResponse = new CheckTransResponse();
		
		CryptoSecurity sec = new CryptoSecurity(this.privateKeyPath, this.publicKeyPath);
		String jsonRequest;
		URL url = new URL(baseUrl + "/" + RequestType.CHECKTRANS);
		HttpURLConnection con = (HttpURLConnection) url.openConnection();
		String result;
		String signRule;

		request = new PartnerRequest();
		request.reqtype = RequestType.CHECKTRANS;
		request.username = username;
		request.acc_id = accId;
		request.time = DateUtils.getUnixTimestamp();
		
		TopupResponse topupResponse = mapper.readValue(invoice.getResponseData(), TopupResponse.class);
		request.requestid = topupResponse.getRequestid();
		
		request.trans_type = trans_type;
		request.partdata = partdata;

		signRule = getSignRules(request);
		request.checksum = sec.ComputeSha256Hash(signRule);
		request.signature = sec.GetSignature256(signRule);

		jsonRequest = request.ToJSonString();

		log.info("Send checkTrans : " + jsonRequest);

		con.setRequestMethod("POST");
		con.setRequestProperty("Content-Type", "application/json; utf-8");
		con.setRequestProperty("Accept", "application/json");
		con.setConnectTimeout(60000);
		con.setReadTimeout(60000);
		con.setDoOutput(true);

		try (OutputStream os = con.getOutputStream()) {
			byte[] input = jsonRequest.getBytes("utf-8");
			os.write(input, 0, input.length);
		}

		try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
			StringBuilder response = new StringBuilder();
			String responseLine = null;
			while ((responseLine = br.readLine()) != null) {
				response.append(responseLine.trim());
			}

			result = response.toString();
			log.info(result);
		}

		resultResponse = resultResponse.Deserialize(result);
		
		return resultResponse;
	}

	@Override
	public ClientHttpRequestFactory clientHttpRequestFactory() {
		return new HttpComponentsClientHttpRequestFactory();
	}
}
