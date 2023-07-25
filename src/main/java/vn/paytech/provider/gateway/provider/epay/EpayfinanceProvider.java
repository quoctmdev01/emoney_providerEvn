/**
 * 
 */
package vn.paytech.provider.gateway.provider.epay;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.parsers.ParserConfigurationException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.epay.QueryBillEpay;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.EpayUtils;

/**
 * @author Admin
 *
 */
@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EpayfinanceProvider extends CoreProvider {
	@Value("${epay.prefix}")
	private String prefix;
	
	@Value("${epay.timeout}")
	private int timeout;
	
	@Value("${epay.url}")
	private String urlEpay;
	@Autowired
	EpayUtils epayUtils;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
		QueryBillEpay queryBillEpay = new QueryBillEpay();
		queryBillEpay.setOperation("9001");
		queryBillEpay.setFinancialCode(serviceCode);
		queryBillEpay.setContractNo(order.getCustomerId());
		queryBillEpay.setIdNo("");
		
		
		log.info(">> Execute Request QueryFinance Epay: [CustomerId: "+order.getCustomerId()+" | "+queryBillEpay.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(queryBillEpay, HttpMethod.POST);
		
		 // Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = responseEntity.getBody();
        log.info(">> Execute RESPONSE QueryFinance Epay: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
        invoice.setRequestAuthorize(queryBillEpay.toJSON());
        invoice.setResponseAuthorize(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");

		} else {
			
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		
	}
	
	private <T> ResponseEntity<String> responseEntity(T requestObj, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		long time	=	System.currentTimeMillis();
		SimpleDateFormat formatter= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date(time);
		
		String requestData 	= prefix.concat(String.valueOf(time/1000));
		String requestTime 	= formatter.format(date);
		//String data 		= mapper.writeValueAsString(requestObj);
		String sign			= EpayUtils.signV2(requestData);

		HttpHeaders headers = new HttpHeaders();
		
		headers.set("ClientID", 	prefix);
		headers.set("RequestData", 	requestData);
		headers.set("Signature", 	sign);
		headers.set("RequestTime", 	requestTime);
		headers.setContentType(MediaType.APPLICATION_JSON);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(requestObj,headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			
			responseEntity = rest.exchange(urlEpay, httpMethod, entity, String.class);

		} catch (HttpClientErrorException e) {
			responseEntity = null;
			log.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			responseEntity = null;
			log.error("HTTP server error: {}", e.getMessage());
		} catch (ResourceAccessException e) {

			// Xử lý khi gặp lỗi timeout
			//HttpStatus statusCode = HttpStatus.REQUEST_TIMEOUT;
			// Xử lý khi gặp trạng thái timeout
			if (e.getMessage().contains("ConnectTimeoutException")) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			} else {
				responseEntity = null;
			}
			log.error("Resource access error: {}", e.getMessage());
		} catch (HttpMessageNotReadableException e) {

			responseEntity = null;
			log.error("Message not readable error: {}", e.getMessage());
		} catch (Exception e) {

			responseEntity = null;
			log.error(e.getMessage(), e);
		}
		return responseEntity;
	}
	
	private ClientHttpRequestFactory getClientHttpRequestFactory() {
	    int timeoutConnect = timeout * 1000; // Thời gian timeout (đơn vị: mili giây)
		//Test timeout
		//int timeoutConnect = timeout;
		
	    RequestConfig config = RequestConfig.custom()
	            .setConnectTimeout(timeoutConnect)
	            .setConnectionRequestTimeout(timeoutConnect)
	            .setSocketTimeout(timeoutConnect)
	            .build();
	    CloseableHttpClient client = HttpClientBuilder
	            .create()
	            .setDefaultRequestConfig(config)
	            .build();
	    return new HttpComponentsClientHttpRequestFactory(client);
	}

}
