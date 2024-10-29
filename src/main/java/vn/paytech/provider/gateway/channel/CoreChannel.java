package vn.paytech.provider.gateway.channel;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.config.LoggingInterceptor;
import vn.paytech.provider.gateway.config.ResponseWrapper;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
public abstract class CoreChannel {
	private static final Logger log = LoggerFactory.getLogger(CoreChannel.class);
	
	@Autowired
	protected ObjectMapper mapper;
	
	@Autowired
	protected RestTemplate restTemplate;
	
	@Autowired
	protected Environment env;
	
	@Value("${mockup.url-mock-60s:http://localhost:9090/provider-gw/api/mockup/wait-60s}")
	protected String urlMockup60s;
	
	@Value("${mockup.url-mock-120s:http://localhost:9090/provider-gw/api/mockup/wait-120s}")
	protected String urlMockup120s;
	
	public abstract ClientHttpRequestFactory clientHttpRequestFactory();
	
	protected <E, R, T> T request(HttpMethod httpMethod, HttpHeaders headers, Class<E> requestType, HttpEntity requestEntity, Class<T> responseType, String url, boolean enableLog) throws JsonProcessingException {
		LoggingInterceptor interceptor = new LoggingInterceptor(requestType, responseType, enableLog);
		
		List<ClientHttpRequestInterceptor> interceptors = restTemplate.getInterceptors();
		
		if (CollectionUtils.isEmpty(interceptors)) {
		    interceptors = new ArrayList<>();
		}
		
		interceptors.removeIf(i -> i instanceof LoggingInterceptor);
		
		interceptors.add(interceptor);
		restTemplate.setInterceptors(interceptors);
		
		String responseStr = null;
		T response = null;
		
		ResponseEntity<T> responseEntity = null;
				
		try {
            responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, responseType);

            // Get response
            response = responseEntity.getBody();
            
            return response;
        } catch (HttpClientErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP client error
            log.error("HTTP client error: {}", e.getMessage());
        } catch (HttpServerErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP server error
            log.error("HTTP server error: {}", e.getMessage());
        } catch (ResourceAccessException e) {
            // Handle resource access error
        	response = null;
            log.error("Resource access error: {}", e.getMessage());
        } catch (HttpMessageNotReadableException e) {
            // Handle message not readable error
        	response = null;
            log.error("Message not readable error: {}", e.getMessage());
        } catch (Exception e) {
        	response = null;
            // Handle error
            log.error(e.getMessage(), e);
        }
		
//        log.info("{} response: {}", responseType.getSimpleName(), responseStr);
        
        if(responseStr != null) {
        	try {
				response = mapper.readValue(responseStr, responseType);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
		
		return response;
	}
	
	protected <E, R, T> ResponseWrapper<T> requestExtend1(HttpMethod httpMethod, HttpHeaders headers, Class<E> requestType, HttpEntity requestEntity, Class<T> responseType, String url, boolean enableLog) throws JsonProcessingException {
		if(Utils.isNotProduct(env)) {
			restTemplate = new RestTemplate(clientHttpRequestFactory());
		}
		
		LoggingInterceptor interceptor = new LoggingInterceptor(requestType, responseType, enableLog);
		
		List<ClientHttpRequestInterceptor> interceptors = restTemplate.getInterceptors();
		
		if (CollectionUtils.isEmpty(interceptors)) {
		    interceptors = new ArrayList<>();
		}
		
		interceptors.removeIf(i -> i instanceof LoggingInterceptor);
		
		interceptors.add(interceptor);
		restTemplate.setInterceptors(interceptors);
		
		String responseStr = null;
		T responseBody = null;
		HttpHeaders responseHeaders = null;
		int responseStatusCode;
		
		ResponseEntity<T> responseEntity = null;
				
		try {
            responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, responseType);

            // Get response
            responseBody = responseEntity.getBody();
            responseHeaders = responseEntity.getHeaders();
            responseStatusCode = responseEntity.getStatusCodeValue();
                        
            return new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
        } catch (HttpClientErrorException e) {
        	responseHeaders = e.getResponseHeaders();
        	responseStatusCode = e.getRawStatusCode();
        	
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP client error
            log.error("HTTP client error: {}", e.getMessage());
        } catch (HttpServerErrorException e) {
        	responseHeaders = e.getResponseHeaders();
        	responseStatusCode = e.getRawStatusCode();
        	
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP server error
            log.error("HTTP server error: {}", e.getMessage());
        } catch (ResourceAccessException e) {
            // Handle resource access error
        	responseHeaders = null;
        	responseStatusCode = 500;
        	
        	responseStr = e.getRootCause().getMessage();
            log.error("Resource access error: {}", e.getMessage());
        } catch (HttpMessageNotReadableException e) {
            // Handle message not readable error
        	responseHeaders = null;
        	responseStatusCode = 500;
        	
        	responseStr = null;
            log.error("Message not readable error: {}", e.getMessage());
        } catch (Exception e) {
        	responseHeaders = null;
        	responseStatusCode = 500;
        	
        	responseStr = null;
            // Handle error
            log.error(e.getMessage(), e);
        }
		
//        log.info("{} response: {}", responseType.getSimpleName(), responseStr);
        
        if(responseStr != null) {
        	try {
        		responseBody = mapper.readValue(responseStr, responseType);
			} catch (JsonProcessingException e) {
				try {
					responseBody = (T) responseStr;
				} catch (Exception e2) {
					responseBody = null;
					log.error(e2.getMessage(), e2);
				}
				
				log.error(e.getMessage(), e);
			}
        } else {
        	responseBody = null;
        	log.error("Provider Response null!");
        }
		
        return new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
	}
	
	protected <E, R, T> ResponseWrapper<T> requestExtendVer2(HttpMethod httpMethod, HttpHeaders headers, HttpEntity<?> requestEntity, Class<T> responseType, String url, boolean enableLog) throws JsonProcessingException {
		
		String responseStr = null;
		T responseBody = null;
		HttpHeaders responseHeaders = null;
		int responseStatusCode;
		
		ResponseEntity<T> responseEntity = null;
				
		try {
			RestTemplate rest = new RestTemplate(clientHttpRequestFactory());
			
            responseEntity = rest.exchange(url, httpMethod, requestEntity, responseType);

            // Get response
            responseBody = responseEntity.getBody();
            responseHeaders = responseEntity.getHeaders();
            responseStatusCode = responseEntity.getStatusCodeValue();
                        
            return new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
        } catch (HttpClientErrorException e) {
        	responseHeaders = e.getResponseHeaders();
        	responseStatusCode = e.getRawStatusCode();
        	
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP client error
            log.error("HTTP client error: {}", e.getMessage());
        } catch (HttpServerErrorException e) {
        	responseHeaders = e.getResponseHeaders();
        	responseStatusCode = e.getRawStatusCode();
        	
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP server error
            log.error("HTTP server error: {}", e.getMessage());
        } catch (ResourceAccessException e) {
            // Handle resource access error
        	responseHeaders = null;
        	
        	if (e.getMessage().contains("ConnectTimeoutException")) {
        		responseStatusCode = Integer.valueOf(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code);
			} else {
				responseStatusCode = 500;
			}
        	
        	responseStr = e.getRootCause().getMessage();
            log.error("Resource access error: {}", e.getMessage());
        } catch (HttpMessageNotReadableException e) {
            // Handle message not readable error
        	responseHeaders = null;
        	responseStatusCode = 500;
        	
        	responseStr = null;
            log.error("Message not readable error: {}", e.getMessage());
        } catch (Exception e) {
        	responseHeaders = null;
        	responseStatusCode = 500;
        	
        	responseStr = null;
            // Handle error
            log.error(e.getMessage(), e);
        }
		
//        log.info("{} response: {}", responseType.getSimpleName(), responseStr);
        
        if(responseStr != null) {
        	try {
        		responseBody = mapper.readValue(responseStr, responseType);
			} catch (JsonProcessingException e) {
				try {
					responseBody = (T) responseStr;
				} catch (Exception e2) {
					responseBody = null;
					log.error(e2.getMessage(), e2);
				}
				
				//log.error(e.getMessage(), e);
			}
        } else {
        	responseBody = null;
        	log.error("Provider Response null!");
        }
		
        return new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
	}
}
