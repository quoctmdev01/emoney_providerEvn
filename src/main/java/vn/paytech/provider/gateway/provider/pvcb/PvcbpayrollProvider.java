package vn.paytech.provider.gateway.provider.pvcb;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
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
import org.springframework.http.HttpStatus;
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
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.pvcb.CreditorAccount;
import vn.paytech.provider.gateway.io.pvcb.Data;
import vn.paytech.provider.gateway.io.pvcb.InstructedAmount;
import vn.paytech.provider.gateway.io.pvcb.RequestConfirmDeposit;
import vn.paytech.provider.gateway.io.pvcb.RequestQueryAccount;
import vn.paytech.provider.gateway.io.pvcb.ResponseConfirmDeposit;
import vn.paytech.provider.gateway.io.pvcb.ResponseQueryAccount;
import vn.paytech.provider.gateway.io.pvcb.Risk;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class PvcbpayrollProvider extends CoreProvider {
	
	@Value("${pvcb.baseUrl}")
	private String baseUrl;

	@Value("${pvcb.timeout}")
	private int timeout;
	
	@Value("${pvcb.deploy}")
	private int deploy;
	
	@Autowired
	PvcbTokenManager tokenManager;
	
	@Autowired
	protected ObjectMapper mapper;
	
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		RequestQueryAccount request = new RequestQueryAccount();
		
		request.setData(new Data());
		request.getData().setTransId("682176");
		request.getData().setDateTime(DateUtils.toDateString("yyyy-MM-dd'T'HH:mm:ss"));
		
		request.getData().setCreditorAccount(new CreditorAccount());
		
		String type = "";
		if (order.getCustomerType().equals("CARD"))
			type = "PAN";
		else
			type = "ACC";
		request.getData().getCreditorAccount().setSourceType(type);
		request.getData().getCreditorAccount().setSourceNumber(order.getCustomerId());
		
		request.setRisk(new Risk());
		request.getRisk().setBinId(serviceCode);
		
		
		String url = baseUrl+"/transfer/inquiry";
		log.info(">> Execute Request QueryPayRoll PVCB: [CustomerId: "+order.getCustomerId()+", URL: +"+url+" | "+request.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(request, url ,HttpMethod.POST);
		
		// Kiểm tra mã phản hồi HTTP
        if (responseEntity== null && deploy!=1) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = "";
        
        
        // data test
        if (deploy == 1){
        	responseEntity = new ResponseEntity<>("hello", HttpStatus.OK);
        	String emulatorError = TestPvcb.emulatorPvcbQuery(order.getCustomerId());
    		jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
    		
        }else {
        	jsonResponse = responseEntity.getBody();
        }
        
        invoice.setRequestAuthorize(request.toJSON());
        invoice.setResponseAuthorize(jsonResponse);
        
        log.info(">> Execute RESPONSE QueryPayRoll PVCB: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
			
		}
		
        ResponseQueryAccount res = mapper.readValue(jsonResponse, ResponseQueryAccount.class);
        
		if (res.getCode() == null ){
			
			// Thành công
			if(!res.getData().getCreditorAccount().getSourceNumber().equals(order.getCustomerId()))
				// error
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Không khớp customerId");

			invoice.setPayerName(res.getData().getCreditorAccount().getSourceName());
			invoice.setFee(0L);
			
		}else {
			
			// Xử lý lỗi
			
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {

		RequestConfirmDeposit request = new RequestConfirmDeposit();
		
		// Data
		request.setData(new Data());
		request.getData().setTransId(order.getReferer());
		request.getData().setDateTime(DateUtils.toDateString("yyyy-MM-dd'T'HH:mm:ss"));
		
		// Data.CreditorAccount
		request.getData().setCreditorAccount(new CreditorAccount());
		String type = "";
		if (order.getCustomerType().equals("CARD"))
			type = "PAN";
		else
			type = "ACC";
		request.getData().getCreditorAccount().setSourceType(type);
		request.getData().getCreditorAccount().setSourceNumber(order.getCustomerId());
		request.getData().getCreditorAccount().setSourceName(order.getPayerName());
		
		// InstructedAmount
		request.setInstructedAmount(new InstructedAmount());
		request.getInstructedAmount().setAmount(invoice.getAmount());
		
		// Risk
		request.setRisk(new Risk());
		request.getRisk().setBinId(serviceCode);
		request.getRisk().setTransDesc(invoice.getTransDesc());
		
		
		String url = baseUrl+"/transfer/deposit";
		log.info(">> Execute Request DepositPayRoll PVCB: [CustomerId: "+order.getCustomerId()+", URL: +"+url+" | "+request.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(request, url ,HttpMethod.POST);
		
		// Kiểm tra mã phản hồi HTTP
        if (responseEntity== null && deploy!=1) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = "";
        
        
        // data test
        if (deploy == 1){
        	responseEntity = new ResponseEntity<>("hello", HttpStatus.OK);
        	String emulatorError = TestPvcb.emulatorPvcbDeposit(order.getCustomerId(), order.getAmount(), type, order.getReferer());
    		jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
    		
        }else {
        	jsonResponse = responseEntity.getBody();
        }
        
        invoice.setRequestApprove(request.toJSON());
        invoice.setResponseApprove(jsonResponse);
        
        log.info(">> Execute RESPONSE DepositPayRoll PVCB: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
			
		}
		
        ResponseConfirmDeposit res = mapper.readValue(jsonResponse, ResponseConfirmDeposit.class);
        
        int affectedRow = 0;
		if (res.getCode() == null ){
			
			// Thành công
			if(!res.getData().getCreditorAccount().getSourceNumber().equals(order.getCustomerId()) || !res.getData().getTransId().equals(order.getReferer()))
				// error
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Không khớp customerId");

			invoice.setBillId(res.getMeta().getFtId());
			invoice.setRefId(order.getReferer());
			invoice.setAmount(res.getData().getInstructedAmount().getAmount());
			//invoice.set
			order.setBillId(res.getMeta().getFtId());
			
			affectedRow = changeStatus(TransactionStatus.APPROVED);
			if (affectedRow < 1)
				throw new RestException(CommonCode.SYSTEM_ERROR);
			
		}else {
			
			// Xử lý lỗi
			
		}
		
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
	
	private <T> ResponseEntity<String> responseEntity(T requestObj, String url, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		
		String token = tokenManager.getToken();
		
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", 	"Bearer "+token);
		headers.setContentType(MediaType.APPLICATION_JSON);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(requestObj,headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			
			responseEntity = rest.exchange(url, httpMethod, entity, String.class);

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
