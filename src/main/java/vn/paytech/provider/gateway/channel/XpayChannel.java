package vn.paytech.provider.gateway.channel;

import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBException;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.xml.sax.SAXException;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.io.xpay.Response;
import vn.paytech.provider.gateway.io.xpay.XPAYProcess;
import vn.paytech.provider.gateway.io.xpay.partner.PartnerServiceLocator;
import vn.paytech.provider.gateway.io.xpay.partner.PartnerServiceSoap;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.OrderVO;

@Component
@Scope("prototype")
@Slf4j
@Getter
@Setter
public class XpayChannel extends CoreChannel {
	@Value("${xpay.username}")
	String username;
	@Value("${xpay.password}")
	String password;
	@Value("${xpay.partnerCode}")
	String partnerCode;
	@Value("${xpay.version}")
	String version;

	@Value("${xpay.baseUrl}")
	String baseUrl;
	
	PartnerServiceSoap soap;
	
	@PostConstruct
	private void connectXpayService() throws ServiceException {
		PartnerServiceLocator partnerServiceLocator = new PartnerServiceLocator();
		partnerServiceLocator.setPartnerServiceSoapEndpointAddress(baseUrl);
		soap = partnerServiceLocator.getPartnerServiceSoap();
	}
	
	
	public Response request(Long amount, String phone, String requestId) throws ServiceException, JAXBException, SAXException, IOException, ParserConfigurationException {
		XPAYProcess xpay = new XPAYProcess(soap, username, password, version, partnerCode);
		
		Response response;
		String st, result, sessionid;
		result = xpay.Login();
		log.info("Response Login: " + result);
		response = new Response(result);
		sessionid = response.sessionid;
		
		String telcoCode;

		result = xpay.GetTelco(sessionid, phone);
		response = new Response(result);
		log.info("Response GetTelco: " + result);
		telcoCode = response.content;
		log.info("telcoName=" + telcoCode);

		result = xpay.Topup(sessionid, telcoCode, phone, amount.intValue(), requestId);
		log.info("Response Topup: " + result);
		response = new Response(result);
		log.info("state=" + response.state + "; message=" + response.message + "; trace="
				+ response.tracenumber);
		
		if(Long.parseLong(response.balance) < 1000000L) {
			String message = String.format("Tài khoản XPAY hiện còn %s. Vui lòng kiểm tra!", response.balance);
			xpayAlert(message, false);
		}
		
		if (Integer.parseInt(response.state) != 0) {
			String message = "Cảnh báo lỗi topup XPAY!\n" +
								"- Mã GD: %s\n" +
								"- SĐT: %s\n" +
								"- Telco: %s\n" +
								"- Amount: %s\n" +
								"- Lỗi: %s";
			String messageFormated = String.format(message, requestId, phone, telcoCode, Utils.VND(amount), response.message);
			xpayAlert(messageFormated, false);
		}
		
		return response;
	}
	
	public void xpayAlert(String message, boolean isHtml) {
		if(Utils.isNotProduct(env)) {
			return;
		}
//		telegramService.topupAlert(message, "xpay", isHtml);
	}


	@Override
	public ClientHttpRequestFactory clientHttpRequestFactory() {
		return new HttpComponentsClientHttpRequestFactory();
	}
}
