package vn.paytech.provider.gateway.channel;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.io.evnhn.BillDetailRequest;
import vn.paytech.provider.gateway.io.evnhn.BillDetailResponse;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentRequest;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentRequest;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.GetBillRequest;
import vn.paytech.provider.gateway.io.evnhn.GetBillResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeRequest;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeResponse;
import vn.paytech.provider.gateway.io.evnhn.RevertRequest;
import vn.paytech.provider.gateway.io.evnhn.RevertResponse;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerRequest;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerResponse;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Component
@Scope("prototype")
@Slf4j
@Getter
@Setter
@RefreshScope
public class EvnhanoiChannel extends CoreChannel {
	@Value("${evnhn_v2.baseUrl}")
	private String baseUrl;
	
	@Value("${evnhn_v2.apiAccId}")
	private int apiAccId;
	
	@Value("${evnhn_v2.apiKey}")
	private String apiKey;
	
	@Value("${evnhn_v2.bankCode}")
	private String bankCode;
	
	HttpHeaders headers = new HttpHeaders();
	
	String request;
	String response;
	
	@PostConstruct
	private void init() throws ServiceException {
		headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
	}
	
	private String getMgrCodeByCustCode(String custCode) {
		String mgrCode = custCode.substring(0, 4) + "00";
		return mgrCode;
	}
	
	public SearchCustomerResponse searchCustomer(String custName, String custCode, String custAddress, String custSogcs, int maxResult) {
		SearchCustomerRequest request = new SearchCustomerRequest();
		// Set BaseRequest properties
		request.setTime(System.currentTimeMillis());
        request.setApiAccId(apiAccId);
        
        request.setCustName(custName);
        request.setCustCode(custCode);
        request.setCustAddress(custAddress);
        request.setCustSogcs(custSogcs);
        request.setMaxResult(maxResult);
        
     // Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = custName + "_" + custAddress + "_" + custCode + "_" + custSogcs + "_" + maxResult + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
     // Create request entity
        HttpEntity<SearchCustomerRequest> requestEntity = new HttpEntity<>(request, headers);
        
        String url = baseUrl + "/ws2/evng2/V1/customers";
        
        SearchCustomerResponse response = null;
        String responseStr = null;
        
        try {
        	log.info("searchCustomer URL : " + url);
			log.info("searchCustomer Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        try {
            ResponseEntity<SearchCustomerResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, SearchCustomerResponse.class);
            // Get response
            response = responseEntity.getBody();
            
            log.info("searchCustomer response: " + mapper.writeValueAsString(response));
            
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
        log.info("searchCustomer response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, SearchCustomerResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public GetBillResponse getBill(String custCode) throws JsonMappingException {
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		GetBillRequest request = new GetBillRequest();
		// Set BaseRequest properties
		request.setTime(System.currentTimeMillis());
        request.setApiAccId(apiAccId);
        
        request.setMgrCode(mgrCode);
        request.setCustCode(custCode);
        request.setBankCode(bankCode);
		
        // Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = mgrCode + "_" + custCode + "_" + bankCode + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<GetBillRequest> requestEntity = new HttpEntity<>(request, headers);
        
        String url = baseUrl + "/ws2/evng2/V1/bills";
        
        GetBillResponse response = null;
        String responseStr = null;
        
        try {
        	log.info("getBill URL : " + url);
			log.info("getBill Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        try {
            ResponseEntity<GetBillResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, GetBillResponse.class);
            // Get response
            response = responseEntity.getBody();
            
            log.info("getBill response: " + mapper.writeValueAsString(response));
            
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
        log.info("getBill response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, GetBillResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public BillDetailResponse billDetail(String custCode, String billId) {
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		BillDetailRequest request = new BillDetailRequest();
		request.setApiAccId(apiAccId);
		request.setTime(System.currentTimeMillis());
		
		request.setMgrCode(mgrCode);
		request.setCustCode(custCode);
		request.setBillId(billId);
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = mgrCode + "_" + custCode + "_" + billId + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<BillDetailRequest> requestEntity = new HttpEntity<>(request, headers);
        
        String url = baseUrl + "/ws2/evng2/V1/bill-details";
        
        try {
        	log.info("billDetail URL : " + url);
			log.info("billDetail Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        BillDetailResponse response = null;
        String responseStr = null;
        
        try {
            ResponseEntity<BillDetailResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, BillDetailResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("billDetail response: " + mapper.writeValueAsString(response));
            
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
        
        log.info("billDetail response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, BillDetailResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public DoPaymentResponse doPayment(String custCode, String transCode, long amount, String postType, String billId) throws JsonMappingException, JsonProcessingException {
		String paymentDate = DateUtils.toDateString(JConstants.yyyyMMddHHmmss);
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		DoPaymentRequest request = new DoPaymentRequest();
		request.setApiAccId(apiAccId);
		request.setTime(System.currentTimeMillis());
		
		request.setCustCode(custCode);
		request.setBankCode(bankCode);
		request.setMgrCode(mgrCode);
		request.setTransCode(transCode);
		request.setAmount(amount);
		request.setPaymentDate(paymentDate);
		request.setPostType(postType);
		request.setBillId(billId);

		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = mgrCode + "_" + custCode + "_" + bankCode + "_" + transCode + "_" + String.valueOf(amount) + "_" + paymentDate + "_" + postType + "_" + billId + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<DoPaymentRequest> requestEntity = new HttpEntity<>(request, headers);
        
        String url = baseUrl + "/ws2/evng2/V1/payments";
        
        try {
        	log.info("doPayment URL : " + url);
			log.info("doPayment Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        DoPaymentResponse response = null;
        String responseStr = null;
        
        try {
            ResponseEntity<DoPaymentResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, DoPaymentResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("doPayment response: " + mapper.writeValueAsString(response));
            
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
        
        log.info("doPayment response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, DoPaymentResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public RevertResponse revert(String custCode, String transId) throws NoSuchAlgorithmException, JsonMappingException {
		String url = baseUrl + "/ws2/evng2/V1/reverts";
		String cancelDate = DateUtils.toDateString(JConstants.yyyyMMddHHmmss);
		String transCancelCode = Utils.generateTransactionCode();
		
		RevertRequest request = new RevertRequest();
		request.setApiAccId(apiAccId);
		request.setTime(System.currentTimeMillis());
		
		request.setCustCode(custCode);
		request.setBankCode(bankCode);
		request.setTransId(transId);
		request.setTransCancelCode(transCancelCode);
		request.setCancelDate(cancelDate);
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = custCode + "_" + bankCode + "_" + transId + "_" + transCancelCode + "_" + cancelDate + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<RevertRequest> requestEntity = new HttpEntity<>(request, headers);
        
        
        RevertResponse response = null;
        String responseStr = null;
        
        try {
        	log.info("revert URL : " + url);
			log.info("revert Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        try {
            ResponseEntity<RevertResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, RevertResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("revert response: " + mapper.writeValueAsString(response));
            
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
        
        log.info("revert response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, RevertResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public DailyPaymentResponse dailyPayment(String dateFind, String custCode, String billId, String transCode) throws JsonMappingException {
		DailyPaymentResponse response = null;
		String responseStr = null;
		String url = baseUrl + "/ws2/evng2/V1/daily-payments";
		DailyPaymentRequest request = new DailyPaymentRequest();
		request.setApiAccId(apiAccId);
		request.setBankCode(bankCode);
		request.setTime(System.currentTimeMillis());
		
		request.setDateFind(dateFind);
		request.setCustCode(custCode);
		request.setBillId(billId);
		request.setTransCode(transCode);
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = dateFind + "_" + bankCode + "_" + billId + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<DailyPaymentRequest> requestEntity = new HttpEntity<>(request, headers);
        
        try {
        	log.info("dailyPayment URL : " + url);
			log.info("dailyPayment Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		try {
            ResponseEntity<DailyPaymentResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, DailyPaymentResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("dailyPayment response: " + mapper.writeValueAsString(response));
            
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
		
        log.info("dailyPayment response: " + responseStr);
        
        if(responseStr != null) {
        	try {
				response = mapper.readValue(responseStr, DailyPaymentResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
		
		return response;
	}
	
	public GuaranteeResponse guarantee(String dateFrom, String dateTo) throws JsonMappingException {
		GuaranteeResponse response = null;
		String responseStr = null;
		String mgrCode = "null";
		String url = baseUrl + "/ws2/evng2/V1/notify-guarantee";
		
		GuaranteeRequest request = new GuaranteeRequest();
		request.setApiAccId(apiAccId);
		request.setBankCode(bankCode);
		request.setTime(System.currentTimeMillis());
		
		request.setDateFrom(dateFrom);
		request.setDateTo(dateTo);
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = bankCode + "_" + mgrCode + "_" + dateFrom + "_" + dateTo + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(apiAccId);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        // Create request entity
        HttpEntity<GuaranteeRequest> requestEntity = new HttpEntity<>(request, headers);
        
        try {
        	log.info("guarantee URL : " + url);
			log.info("guarantee Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		try {
            ResponseEntity<GuaranteeResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, GuaranteeResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("guarantee response: " + mapper.writeValueAsString(response));
            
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
		
        log.info("guarantee response: " + responseStr);
        
        if(responseStr != null) {
        	try {
				response = mapper.readValue(responseStr, GuaranteeResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
		
		return response;
	}
}
