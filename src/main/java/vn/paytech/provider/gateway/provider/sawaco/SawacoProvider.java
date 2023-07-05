package vn.paytech.provider.gateway.provider.sawaco;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.sawaco.BillInfo;
import vn.paytech.provider.gateway.io.sawaco.ResponseSetCongNo;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class SawacoProvider extends CoreProvider {
	@Value("${sawaco.baseUrl}")
	private String baseUrl;
	
	@Value("${sawaco.timeout}")
	private int timeout;
	
	@Value("${sawaco.bankId}")
	private String bankId;
	
	@Value("${sawaco.kenhgiaodichid}")
	private String kenhgiaodichid;
	
	@Autowired
	TokenManager tokenManager;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
 		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl+"/api/Bank/GetCongNoBySodb")
															.queryParam("sodb", order.getCustomerId());
		
		log.info(">> Execute Request QueryWater SAWACO: [CustomerId: "+order.getCustomerId()+" | "+builder.toUriString()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.GET);
		
		 // Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = responseEntity.getBody();
        log.info(">> Execute RESPONSE QueryWater SAWACO: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
        // data test
        String emulatorError 	= TestSawaco.emulatorQuery(order.getCustomerId());
        jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
        //
        
        invoice.setRequestAuthorize(builder.toUriString());
        invoice.setResponseAuthorize(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");

		} else {
			//ResponseGetCongNo res = mapper.readValue(jsonResponse, ResponseGetCongNo.class);

			JsonNode rootNode = mapper.readTree(jsonResponse);
			
			String message 	= rootNode.get("message").asText();
			String code 	= rootNode.get("code").asText();

			// Kiểm tra mã code
			if (code.equals("200")) {
				JsonNode dataNode = rootNode.get("data");
				
				if (dataNode == null || dataNode.isNull()) {
					// Không tồn tại trương Data
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}
				
				List<BillInfo> billData = mapper.readValue(dataNode.traverse(), new TypeReference<List<BillInfo>>() {});
				if (billData.size() == 0) {
					// error KH hết nợ
					throw new RestException(MerchantCode.INVOICE_PAID);
				}

				long totalAmount = 0L;
				String name = "";
				String address = "";
					
					for (BillInfo billInfo : billData) {
						VO detail;
						List<VO> invoice = new ArrayList<VO>();
						
						if (billInfo.isHetno())
							continue;

						if (name.equals(""))
							name 	= Utils.isNotEmpty(billInfo.getTenkh()) 	? billInfo.getTenkh() 		: "";
						
						if (address.equals(""))
							address = Utils.isNotEmpty(billInfo.getDiachi()) 	? billInfo.getDiachi() 		: "";
						
						if (Utils.isNotEmpty(billInfo.getThang()) && Utils.isNotEmpty(billInfo.getNam())) {
							detail = new VO("Kỳ Thanh toán", billInfo.getThang() + "/" + billInfo.getNam(), "KYTT");
							invoice.add(detail);
							
							detail = new VO("Tháng", String.valueOf(billInfo.getThang()), "MONTH");
							invoice.add(detail);
							
							detail = new VO("Năm", String.valueOf(billInfo.getNam()), "YEAR");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getSodb())) {
							String billId = String.valueOf(billInfo.getThang()) + String.valueOf(billInfo.getNam()) + billInfo.getSodb();
							
							detail = new VO("Mã hóa đơn", billId, "BILLID");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getTienconno())) {
							totalAmount += billInfo.getTienconno();
							
							detail = new VO("Số tiền", String.valueOf(billInfo.getTienconno()), "CURRENCY");
							invoice.add(detail);
						}
						
						detail = new VO("Tên hóa đơn", "TN", "BILLNAME");
						invoice.add(detail);
						
						invoiceDetail.add(invoice);
					}
					
				if (invoiceDetail.size() == 0) {
					// Error
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}

				// So hoa don con no
				int soHoDonConNo = invoiceDetail.size();
				if (!Utils.isNotEmpty(message) || soHoDonConNo != Integer.parseInt(message)) {
					// soHoDonConNo
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}

				invoice.setAmount(totalAmount);
				invoice.setPayerName(name);
				invoice.setPayerAddress(address);

			} else if (code.equals("204")) {
				// không tìm thấy KH
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + "Không tìm thấy mã KH");
			} else {
				// Error
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);

			}
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {

		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/api/Bank/PostSetCongNo")
														   .queryParam("sodb", 				order.getCustomerId())
														   .queryParam("thang", 			invoice.getMonth())
														   .queryParam("nam", 				invoice.getYear())
														   .queryParam("amount", 			invoice.getAmount())
														   .queryParam("kenhgiaodichid", 	kenhgiaodichid)
														   .queryParam("tranid", 			invoice.getId())
														   .queryParam("bankid", 			bankId)
														   .queryParam("dateofbank", 		DateUtils.toDateYYYY_MM_DD_HH_mm_ss(invoice.getCreateDate()));

		log.info(">> Execute Request PaymentWater SAWACO: [CustomerId: " + order.getCustomerId() + " | " + URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()) + "]");
		
		// 
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if(affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentWater SAWACO: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse+ "]");

		invoice.setRequestApprove(builder.toUriString());
		invoice.setResponseApprove(jsonResponse);
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}else {
			ResponseSetCongNo res = mapper.readValue(jsonResponse, ResponseSetCongNo.class);
			
			// Kiểm tra mã code
			String code = res.getCode();
			
			// data test
	        String emulatorError 	= TestSawaco.emulatorPay(order.getCustomerId(), invoice.getBillId());
	        code = emulatorError !="" ? emulatorError 	: code;
	        //
			
			switch (code) {
			case "200": // Thành công
				invoice.setRefId(invoice.getId());
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			case "201": // KH hết nợ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.INVOICE_PAID.code, "(" + code + ")" + res.getMessage());
				
			case "400": // Số tiền TT không hợp lệ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			case "402": // Thời gian format không hợp lệ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new ProviderFailedResultException("Nhà cung cấp phản hồi mã lỗi: " + code);
				
			case "204": // KH không tồn tại
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + res.getMessage());
				
			case "417": // Lỗi không xác định
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			default :
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			}
			
			
		}
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/api/Bank/PostSetCongNo")
				   .queryParam("sodb", 				order.getCustomerId())
				   .queryParam("thang", 			invoice.getMonth())
				   .queryParam("nam", 				invoice.getYear())
				   .queryParam("amount", 			invoice.getAmount())
				   .queryParam("bankid", 			bankId)
				   .queryParam("dateofbank", 		DateUtils.toDateYYYY_MM_DD_HH_mm_ss(invoice.getCreateDate()));

		log.info(">> Execute Request PaymentWater SAWACO: [CustomerId: " + order.getCustomerId() + " | "
				+ URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()) + "]");

		// 
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if (affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}

		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
		//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentWater SAWACO: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse
				+ "]");

		invoice.setRequestApprove(builder.toUriString());
		invoice.setResponseApprove(jsonResponse);

		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
		// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		} else {
			ResponseSetCongNo res = mapper.readValue(jsonResponse, ResponseSetCongNo.class);

			// Kiểm tra mã code
			String code = res.getCode();

			// data test
			String emulatorError = TestSawaco.emulatorPay(order.getCustomerId(), invoice.getBillId());
			code = emulatorError != "" ? emulatorError : code;
			//

			switch (code) {
			case "200": // Thành công
				invoice.setRefId(invoice.getId());
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			case "201": // KH hết nợ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.INVOICE_PAID.code, "(" + code + ")" + res.getMessage());

			case "400": // Số tiền TT không hợp lệ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());

			case "402": // Thời gian format không hợp lệ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new ProviderFailedResultException("Nhà cung cấp phản hồi mã lỗi: " + code);

			case "204": // KH không tồn tại
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code,
						"(" + code + ")" + res.getMessage());

			case "417": // Lỗi không xác định
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());

			default:
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());

			}

		}
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		// TODO Auto-generated method stub
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/api/Bank/GetCongNoInforByTransactionID")
				   											.queryParam("transactionid",  invoice.getId());

		log.info(">> Execute Request InquiryWater SAWACO: [CustomerId: " + order.getCustomerId() + " | " +builder.toUriString() + "]");

		// 
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if (affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}

		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.GET);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentWater SAWACO: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse + "]");

		// data test
        String emulatorError 	= TestSawaco.emulatorInquiry(order.getCustomerId());
        jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
        //
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
		
		//ResponseGetCongNo res = mapper.readValue(jsonResponse, ResponseGetCongNo.class);
		
		JsonNode rootNode = mapper.readTree(jsonResponse);
		
		String message 	= rootNode.get("message").asText();
		String code 	= rootNode.get("code").asText();
		// Kiểm tra mã code
		if (code.equals("200")) {
			JsonNode dataNode = rootNode.get("data");
			
			if (dataNode == null || dataNode.isNull()) {
				// Không tồn tại trương Data
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
			}
			
			List<BillInfo> billData = mapper.readValue(dataNode.traverse(), new TypeReference<List<BillInfo>>() {});

			if (billData.size() == 0) {
				// Không tìm thấy giao dịch
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1) {
					changeStatus(TransactionStatus.PENDING);
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
			}
			
			for (BillInfo billInfo : billData) {
				if (billInfo.isHetno()) {
					// Đã hết nợ
					affectedRow = changeStatus(TransactionStatus.APPROVED);
					if (affectedRow < 1) {
						changeStatus(TransactionStatus.PENDING);
						throw new RestException(CommonCode.SYSTEM_ERROR);
					}
				} else {
					// Còn nợ
					affectedRow = changeStatus(TransactionStatus.PENDING);
					if (affectedRow < 1) {
						changeStatus(TransactionStatus.PENDING);
						throw new RestException(CommonCode.SYSTEM_ERROR);
					}
					
					throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
				}
			}
			
		} else {
			// Error
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);

		}
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		
	}
	
	private ResponseEntity<String> responseEntity(UriComponentsBuilder builder, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		
		RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());

		HttpHeaders headers = new HttpHeaders();
		
		headers.set("Authorization", "Basic " + tokenManager.getToken());

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			responseEntity = rest.exchange(URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()),
					httpMethod, entity, String.class);

		} catch (HttpClientErrorException e) {

			if (e.getStatusCode().value() == HttpStatus.UNAUTHORIZED.value()) {
				// het token. gọi lại authorize()
				tokenManager.token = null;
			} 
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
	    //int timeout = timout * 1000; // Thời gian timeout (đơn vị: mili giây)
		//Test timeout
		int timeoutConnect = timeout;
		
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
