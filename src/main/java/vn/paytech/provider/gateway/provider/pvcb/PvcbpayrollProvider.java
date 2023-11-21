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
import vn.paytech.provider.gateway.common.JCode.PvcbCode;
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
import vn.paytech.provider.gateway.utils.Utils;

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
	
	@Value("${pvcb.prefix}")
	private String prefix;
	
	@Autowired
	PvcbTokenManager tokenManager;
	
	@Autowired
	protected ObjectMapper mapper;
	
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
		String transId = prefix + Utils.uniqueNumeric(10);
		
		RequestQueryAccount request = new RequestQueryAccount();
		request.setData(new Data());
		request.getData().setTransId(transId);
		request.getData().setDateTime(DateUtils.toDateString("yyyy-MM-dd'T'HH:mm:ss"));
		
		request.getData().setCreditorAccount(new CreditorAccount());
		
		String type = "";
		if (order.getCustomerType().equals("CARD"))
			type = "PAN";
		else if (order.getCustomerType().equals("NO"))
			type = "ACC";
		
		request.getData().getCreditorAccount().setSourceType(type);
		request.getData().getCreditorAccount().setSourceNumber(order.getCustomerId());
		
		request.setRisk(new Risk());
		request.getRisk().setBINId(serviceCode);
		
		
		String url = baseUrl + "/transfer/inquiry";
		log.info(">> Execute Request QueryPayRoll PVCB: [CustomerId: "+order.getCustomerId()+", URL: +"+url+" | "+request.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(request, url ,HttpMethod.POST);
		
		// Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = "";
        
        // data test
        if (deploy == 1){
        	String emulatorError = TestPvcb.emulatorPvcbQuery(order.getCustomerId());
    		jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();
    		
        }else {
        	jsonResponse = responseEntity.getBody();
        }
        
        invoice.setRequestAuthorize(request.toJSON());
        invoice.setResponseAuthorize(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
        log.info(">> Execute RESPONSE QueryPayRoll PVCB: [CustomerId: "+order.getCustomerId()+" | httpStatus: "+statusCode+" | "+jsonResponse+"]");
        
        ResponseQueryAccount res = mapper.readValue(jsonResponse, ResponseQueryAccount.class);
        
        //Rollback lại sau khi test xong
		//if (statusCode == 200){
        if (res.getCode() ==null){
			CreditorAccount creditorAccount = res.getData().getCreditorAccount();
			
			// Thành công
			if(!creditorAccount.getSourceNumber().equals(order.getCustomerId()))
				// error
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Không khớp customerId");

			if (!Utils.isNotEmpty(creditorAccount.getSourceName()))
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | SourceName Null");
			
			
			invoice.setPayerName(creditorAccount.getSourceName());
			invoice.setFee(0L);
			
		}else {
			String code = res.getCode();
			// Xử lý lỗi
			switch (code) {
			case "401": // Card number/Account not found
			case "402": // Card/Account status not valid 
			case "409": // Credit Card/Account number invalid or missing
			case "0001": // data.creditorAccount.sourceNumber must not be null
			case "0007": // Data.CreditorAccount.SourceNumber must not be null
			case "0023": // Data.CreditorAccount.SourceNumber can not be a number
			case "0024": // Data.CreditorAccount.SourceNumber wrong format
				throw new RestException(PvcbCode.PVCB_ACCOUNT_NOT_FOUND.code, "(" + code + ")" + res.getMessage());

			case "413": // Card number/account has expired
			case "414": // Card number is in lost status
			case "406": // Card/Account not activated
			case "407": // Card/Account has been blocked
			case "403": // Card/Account type not valid
			case "412": // Transaction failed because destination card is in lost status
			case "411": // Expired beneficiary card
				throw new RestException(PvcbCode.PVCB_ACCOUNT_LOCKED.code, "(" + code + ")" + "Trạng thái tài khoản không hợp lệ");
				
//			case "502": // Not eligible to use the service
//				throw new RestException(PvcbCode.PVCB_NOT_USED.code, "(" + code + ")" + "Không đủ điều kiện sử dụng dịch vụ");	
				
			case "404":  // Card/Account type not valid
			case "0002": // data.creditorAccount.SourceType must not be null
			case "0008": // Data.CreditorAccount.SourceType must not be null 
			case "0004": // Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card 
			case "0014": // Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card
				throw new RestException(PvcbCode.PVCB_INVALID_CARD_TYPE.code, "(" + code + ")"+ res.getMessage());	
				
			case "410": // Beneficiary bank is not valid or has not joined the service
			case "0003": // Risk.BINId must not be null
			case "0011": // Risk.BINId must not be null
				throw new RestException(PvcbCode.PVCB_INVALID_RECEIVER.code, "(" + code + ")" + res.getMessage());
				
			case "416": // Number of transactions exceeding the allowed limit in a day
				throw new RestException(PvcbCode.PVCB_LIMIT_DEPOSIT.code, "(" + code + ")" + res.getMessage());
				
			case "405":  // Name on Card/Account not correct
			case "0019": // Data.CreditorAccount.SourceName must not be null
			case "0026": // Data.CreditorAccount.SourceName can not be a number
				throw new RestException(PvcbCode.PVCB_INVALID_ACCOUNT_NAME.code, "(" + code + ")" + res.getMessage());
				
			case "993":  // Unable connect to T24 system
			case "994":  // Unable connect to ERS system
			case "995":	 // Genarate MAC failure		
			case "997":  // Unable connect to FE system
			case "999":  // System has an error. Please contact bank for more details
			case "027":  // Transactions rejected by internal systems
			case "029":  // Transactions rejected by external systems
			case "0006": // Data.DateTime must not be null
			case "0013": // Data.DateTime is not in the correct format
			case "0022": // Data.CreditorAccount.SourceNumber can not be a number   
				
			case "0005": // Data.TransId must not be null
			case "0012": // Data.TransId already exists
			case "0017": // Risk must not be null
			case "0021": // Data.TransId can not be a number
			case "101":  // No data found
			case "102":  // Transaction ID not found
			case "503":  // Transaction is dupplicate
			case "600":  // Client ID invalid		
			case "990":  // MAC invalid
			case "01":   // Wait for confirmation
			case "04":   // Transaction pending payment
			case "06":   // The transaction has been refunded
			case "08":   // Backend response success
			case "028":	 // JSON request invalid		
			case "103":	 // Original payment never received  => Xảy ra khi nào
			case "502":	 // Not eligible to use the service	
				throw new RestException(PvcbCode.PVCB_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
			case "500":  // Lỗi hệ thống vui lòng thử lại sau
			case "400":  // Lỗi hệ thống	
				throw new RestException(PvcbCode.PVCB_PENDING_RESULT.code, "(" + code + ")" + "Time out PVCB");
				
			default:
				throw new RestException(PvcbCode.PVCB_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
			}
			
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
		else if (order.getCustomerType().equals("NO"))
			type = "ACC";
		
		request.getData().getCreditorAccount().setSourceType(type);
		request.getData().getCreditorAccount().setSourceNumber(order.getCustomerId());
		request.getData().getCreditorAccount().setSourceName(order.getPayerName());
		
		// InstructedAmount
		request.getData().setInstructedAmount(new InstructedAmount());
		request.getData().getInstructedAmount().setAmount(invoice.getAmount());
		
		// Risk
		request.setRisk(new Risk());
		request.getRisk().setBINId(serviceCode);
		request.getRisk().setTransDesc(invoice.getTransDesc());
		
		
		String url = baseUrl+"/transfer/deposit";
		log.info(">> Execute Request DepositPayRoll PVCB: [CustomerId: "+order.getCustomerId()+", URL: +"+url+" | "+request.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(request, url ,HttpMethod.POST);
		
		// Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = "";
        
        
        // data test
        if (deploy == 1){
        	String emulatorError = TestPvcb.emulatorPvcbDeposit(order.getCustomerId(), order.getAmount(), type, order.getReferer());
    		jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();
    		
        }else {
        	jsonResponse = responseEntity.getBody();
        }
        
        invoice.setRequestApprove(request.toJSON());
        invoice.setResponseApprove(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
        log.info(">> Execute RESPONSE DepositPayRoll PVCB: [CustomerId: "+order.getCustomerId()+" | httpStatus: "+statusCode+" | "+jsonResponse+"]");
        
        ResponseConfirmDeposit res = mapper.readValue(jsonResponse, ResponseConfirmDeposit.class);
        
        int affectedRow = 0;
        
		// Rollback lại sau khi test xong
		// if (statusCode == 200){
		if (res.getCode() == null) {
			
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
			String code  = res.getCode();
			String message = res.getMessage() != null ? res.getMessage() : res.getDetail();
			
			// Xử lý lỗi
			switch (code) {
			case "401": // Card number/Account not found
			case "402": // Card/Account status not valid 
			case "409": // Credit Card/Account number invalid or missing
			case "0001": // data.creditorAccount.sourceNumber must not be null
			case "0007": // Data.CreditorAccount.SourceNumber must not be null	
			case "0023": // Data.CreditorAccount.SourceNumber can not be a number
			case "0024": // Data.CreditorAccount.SourceName can not be a number
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_ACCOUNT_NOT_FOUND.code, "(" + code + ")" + message);

			case "413": // Card number/account has expired
			case "414": // Card number is in lost status
			case "406": // Card/Account not activated
			case "407": // Card/Account has been blocked
			case "411": // Expired beneficiary card
			case "412": // Transaction failed because destination card is in lost status
			case "403": // Card/Account type not valid
				
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_ACCOUNT_LOCKED.code, "(" + code + ")" + "Trạng thái tài khoản không hợp lệ");
				
			case "410":  // Beneficiary bank is not valid or has not joined the service
			case "0003": // Risk.BINId must not be null
			case "0011": // Risk.BINId must not be null
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_INVALID_RECEIVER.code, "(" + code + ")" + message);
				
			case "305": // Invalid transaction amount
			case "303": // Transaction amount below allowable
			case "0009": // Data.InstructedAmount.Amount must not be null
			case "0010": // Data.InstructedAmount.Amount is not number
			case "0015": // Data.InstructedAmount.Amount limit per time
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_AMOUNT_INVALID.code, "(" + code + ")" + message);	
				
			case "404":  // Card/Account type not valid
			case "0002": // data.creditorAccount.SourceType must not be null
			case "0008": // Data.CreditorAccount.SourceType must not be null 
			case "0004": // Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card 
			case "0014": // Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card
				throw new RestException(PvcbCode.PVCB_INVALID_CARD_TYPE.code, "(" + code + ")"+ res.getMessage());	
				
			case "0016": // Risk.TransDesc needs to be less than 210 characters
			case "0018": // Risk.TransDesc must not be null
			case "0020": // Risk.TransDesc do not use special characters
			case "0025": // Risk.TransDesc can not be a numb
				throw new RestException(PvcbCode.PVCB_INVALID_TRANDS_DESC.code, "(" + code + ")"+ res.getMessage());	
				
			case "304": // The amount in the account is not enough to make the transaction
			case "301": // Amount exceeded daily transaction limit
			case "302": // Transaction amount exceeds the allowed limit
			case "415":  // Transaction amount exceeds the allowed limit for the day
			case "416":  // Number of transactions exceeding the allowed limit in a day
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_LIMIT_DEPOSIT.code, "(" + code + ")" + message);
				
			case "501":  // This transaction does not support refund
			case "993":	 // Unable connect to T24 system		
			case "994":	 // Unable connect to ERS system				
			case "995":	 // Genarate MAC failure				
			case "997":	 // Unable connect to FE system				
			case "999":	 // System has an error. Please contact bank for more details	
			case "027":	 // Transactions rejected by internal systems				
			case "029":	 // Transactions rejected by external systems
			case "0006": // Data.DateTime must not be null
			case "0013": // Data.DateTime is not in the correct format
			case "0022": // Data.TransId wrong format
				
			case "0005": // Data.TransId must not be null
			case "0012": // Data.TransId already exists
			case "0017": // Risk must not be null
			case "0021": // Data.TransId can not be a number
			case "101":  // No data found
			case "102":  // Transaction ID not found
			case "503":  // Transaction is dupplicate
			case "600":  // Client ID invalid		
			case "990":  // MAC invalid
			case "01":   // Wait for confirmation
			case "04":   // Transaction pending payment
			case "06":   // The transaction has been refunded
			case "08":   // Backend response success
			case "028":	 // JSON request invalid		
			case "103":	 // Original payment never received  => Xảy ra khi nào
			case "502":	 // Not eligible to use the service
				
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_FAILED_RESULT.code, "(" + code + ")" + message);	
				
			case "405":  // Name on Card/Account not correct
			case "0019": // Data.CreditorAccount.SourceName must not be null
			case "0026": // Data.CreditorAccount.SourceName can not be a number
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_INVALID_ACCOUNT_NAME.code, "(" + code + ")" + message);	
				
			
			case "500":  // Lỗi hệ thống vui lòng thử lại sau
			case "400":  // Lỗi hệ thống	
			case "996": // Time out
			case "417":	// Timeout from beneficiary bank	
			case "418": // No transaction processing status messages from Napas
			case "991": // Unable to connect to Napas system
			case "992": // Unable to parse message from Napas
			case "68":  // Unable to get message from Napas system
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_PENDING_RESULT.code, "(" + code + ")" + message);
				
			default:
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(PvcbCode.PVCB_PENDING_RESULT.code, "(" + code + ")" + message);
				
			}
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

		String url = baseUrl + "/info/account";
		log.info(">> Execute Request BalancePayRoll PVCB URL: +" + url + "]");

		try {
			ResponseEntity<String> responseEntity = responseEntity(null, url, HttpMethod.GET);

			// Kiểm tra mã phản hồi HTTP
			if (responseEntity == null) {
				// error
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
			}

			String jsonResponse = responseEntity.getBody();

			log.info(">> Execute RESPONSE BalancePayRoll PVCB: "+ jsonResponse + "]");

			ResponseQueryAccount res = mapper.readValue(jsonResponse, ResponseQueryAccount.class);

			int statusCode = responseEntity.getStatusCode().value();
			if (statusCode == 200) {
				
				CreditorAccount creditorAccount = res.getData().getCreditorAccount();
				order.setPayerName(creditorAccount.getSourceName());
				order.setCustomerId(creditorAccount.getSourceNumber());
				order.setCustomerType(creditorAccount.getSourceType());
				order.setAmount(creditorAccount.getAmount());

			} else {
				String code = res.getCode();
				// Xử lý lỗi
				throw new RestException(PvcbCode.PVCB_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			log.error("HTTP server error: {}", e.getMessage());
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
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
			//responseEntity = null;
			responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
			log.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			//responseEntity = null;
			 responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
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
