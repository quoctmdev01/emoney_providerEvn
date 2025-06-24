package vn.paytech.provider.gateway.provider.evn.common;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.TimeUnit;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.redis.core.RedisTemplate;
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
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evnspc.request.GetTokenRequest;
import vn.paytech.provider.gateway.io.evnspc.response.GetTokenResponse;


@Component
@Slf4j
public class EvnspcManager {
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;
	
	@Autowired
	protected ObjectMapper mapper;
	
	@Value("${evnspc.timeout}")
	private int timeout;
	
	@Value("${evnspc.tokenExpire}")
	private int tokenExpire;
	
	@Value("${evnspc.userName}")
	private String userName;
	
	@Value("${evnspc.api.endpointLogin}")
	private String endpointLogin;
	
	@Value("${evnspc.username}")
	private String username;
	
	
	/**
	 * Lấy token cho API
	 * @throws JsonProcessingException 
	 * @throws Exception 
	 * @throws JsonProcessingException 
	 */
	public String getToken() throws JsonProcessingException {
		//GetToken từ KEY = TOKEN_KEY_PVCB
		String token = redisTemplate.opsForValue().get("ACCESS_TOKEN_EVNSPC");
		
		if (token == null) {
			//Gọi API login để lấy token mới
			token = fetchToken();
		}
		return token;
	}
	
	/**
	 * Request Get Token bằng API
	 * @throws JsonProcessingException 
	 * @throws Exception 
	 * @throws JsonProcessingException 
	 */
	public String fetchToken() throws JsonProcessingException  {

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		String passToken = redisTemplate.opsForValue().get(username);

		GetTokenRequest getTokenRequest = GetTokenRequest.builder()
				.Username(username)
				.Password(passToken)
				.build();
		
		log.info(">> Execute Request GetToken EVNSPC: [Url: {}, Request: {} ]", endpointLogin, mapper.writeValueAsString(getTokenRequest));

		try {
			HttpEntity<?> entity = new HttpEntity<>(getTokenRequest,headers);
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			// Thực hiện yêu cầu POST
	        ResponseEntity<String> responseEntity = rest.exchange(
	        		endpointLogin,
	                HttpMethod.POST,
	                entity,
	                String.class
	        );

			int statusCode = responseEntity.getStatusCode().value();
			log.info(">> Execute Request GetToken EVNSPC: [StatusCode: {}, Response: {} ]", statusCode, responseEntity.getBody());
			
			if (statusCode == 200) {
				// Đọc nội dung phản hồi
				String jsonResponse = responseEntity.getBody();
				
				GetTokenResponse getTokenResponse = mapper.readValue(jsonResponse, GetTokenResponse.class);

				// Trích xuất token từ phản hồi JSON
				String token = getTokenResponse.getToken();

				// Set token vào redis
				redisTemplate.opsForValue().set("ACCESS_TOKEN_EVNSPC", token, tokenExpire, TimeUnit.MINUTES);

				// Trả về token
				return token;
			} else {
				System.err.println("Error occurred. Status code: " + statusCode);
			}
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}
	
	public <T> ResponseEntity<String> responseEntity(T requestObj, String url, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		String token = getToken();
		
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", 	"Bearer "+token);
		headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(requestObj,headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		log.info(">> Sending request to URL: {}", url);
	    log.info(">> HTTP Method: {}", httpMethod);
	    log.info(">> Request Headers: {}", headers);
	    log.info(">> Request Body: {}", requestObj);
		
		try {
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			
			responseEntity = rest.exchange(url, httpMethod, entity, String.class);
			
			log.error(">> HTTP Response Status: [{}], Body: [{}]", responseEntity.getStatusCode(), responseEntity.getBody());
			
		} catch (HttpClientErrorException e) {
			
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
				redisTemplate.delete("ACCESS_TOKEN_EVNSPC");
				this.getToken();
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Merchant Unauthorized");
			}
			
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
			}else {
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
	
	public ResponseEntity<String> sendMultipartRequest(String filePath, String bankId, String url) 
	        throws Exception {
	    String token = getToken();

	    // 1. Tạo headers và set Authorization
	    HttpHeaders headers = new HttpHeaders();
	    headers.set("Authorization", "Bearer " + token);
	    headers.setContentType(MediaType.MULTIPART_FORM_DATA);

	    // 2. Tạo MultiValueMap để chứa dữ liệu form
	    MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
	    
	    // Đọc file và thêm vào body
	    File file = new File(filePath);
	    if (!file.exists()) {
	        throw new FileNotFoundException("File không tồn tại tại: " + filePath);
	    }
	    body.add("SOURCE_FILE", new FileSystemResource(file));
	    body.add("BANK_ID", bankId);

	    // 3. Tạo HttpEntity với body và headers
	    HttpEntity<MultiValueMap<String, Object>> entity = new HttpEntity<>(body, headers);
	    
	    // Ghi log các thông tin request
	    log.info(">> Sending request to URL: {}", url);
	    log.info(">> Request Headers: {}", headers);
	    log.info(">> Request Body: SOURCE_FILE={}, BANK_ID={}", filePath, bankId);

	    // 4. Gửi request với RestTemplate
	    ResponseEntity<String> responseEntity = null;

	    try {
	        RestTemplate restTemplate = new RestTemplate(getClientHttpRequestFactory());

	        // Gửi POST request
	        responseEntity = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

	        log.info(">> HTTP Response Status: [{}], Body: [{}]", 
	                  responseEntity.getStatusCode(), responseEntity.getBody());

	    } catch (HttpClientErrorException e) {
	        responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), 
	                         e.getResponseHeaders(), e.getStatusCode());
	        log.error("HTTP client error: {}", e.getMessage());
	    } catch (HttpServerErrorException e) {
	        responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), 
	                         e.getResponseHeaders(), e.getStatusCode());
	        log.error("HTTP server error: {}", e.getMessage());
	    } catch (ResourceAccessException e) {
	        if (e.getMessage().contains("ConnectTimeoutException")) {
	            throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, 
	                                   "Connect timeout NCC");
	        }
	        responseEntity = null;
	        log.error("Resource access error: {}", e.getMessage());
	    } catch (Exception e) {
	        responseEntity = null;
	        log.error("Unknown error: {}", e.getMessage(), e);
	    }
	    return responseEntity;
	}
	
}
