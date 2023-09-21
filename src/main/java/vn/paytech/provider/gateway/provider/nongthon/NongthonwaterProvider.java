package vn.paytech.provider.gateway.provider.nongthon;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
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
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.StatusNongThon;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.nongthon.BillInfo;
import vn.paytech.provider.gateway.io.nongthon.CancelBillRequset;
import vn.paytech.provider.gateway.io.nongthon.CancelBillResponse;
import vn.paytech.provider.gateway.io.nongthon.GetBillRequset;
import vn.paytech.provider.gateway.io.nongthon.PayBillRequset;
import vn.paytech.provider.gateway.io.nongthon.PayBillResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class NongthonwaterProvider extends CoreProvider {
	@Value("${nongthon.urlApi}")
	private String baseUrl;
	
	@Value("${nongthon.timeout}")
	private int timeout;
	
	@Autowired
	JwtTokenManager tokenManager;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
		String  url = "";
		
		GetBillRequset getBillRequset = new GetBillRequset();
		getBillRequset.setDanhBa(order.getCustomerId());
		
		if (!Utils.isNotEmpty(invoice.getBillId())) {

			url = baseUrl + "/api/Bill/GetBill";
			getBillRequset.setHoaDonId(0);
		} else {

			url = baseUrl + "/api/Bill/GetBillDetail";
			getBillRequset.setHoaDonId(Long.parseLong(invoice.getBillId()));
		}
		
		
		log.info(">> Execute Request QueryWater NongThon: [CustomerId: "+order.getCustomerId()+" | "+getBillRequset.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(url,getBillRequset, HttpMethod.POST);
		
		 // Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = responseEntity.getBody();
        log.info(">> Execute RESPONSE QueryWater NongThon: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
//      // data test
//      String emulatorError 	= TestNongthon.emulatorQuery(order.getCustomerId());
//      jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
//      //
        
        invoice.setRequestAuthorize(getBillRequset.toJSON());
        invoice.setResponseAuthorize(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");

		} else {
			//ResponseGetCongNo res = mapper.readValue(jsonResponse, ResponseGetCongNo.class);

			JsonNode rootNode = mapper.readTree(jsonResponse);
			
			String message 	= rootNode.get("message").asText();
			String code 	= rootNode.get("errorCode").asText();

			// Kiểm tra mã code
			if (code.equals("0")) {
				JsonNode dataNode = rootNode.get("data");
				
				if (dataNode == null || dataNode.isNull()) {
					// Không tồn tại trương Data
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}
				
				List<BillInfo> billData = new ArrayList<>();
				
				if (dataNode.isObject()) {
					
					// Sử dụng cho trường hợp gọi API GetBillDetail => chỉ trả về 1 bill
					BillInfo billInfo = mapper.readValue(dataNode.traverse(), BillInfo.class);
					billData.add(billInfo);
				}else if (dataNode.isArray()) {
					
					// Sử dụng cho trường hợp gọi API GetBill => trả về list bill
					billData = mapper.readValue(dataNode.traverse(), new TypeReference<List<BillInfo>>() {});
					
				}
				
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
						
						if (billInfo.getTrangThaiThanhToan() != StatusNongThon.ConNo.value)
							continue;

						if (name.equals(""))
							name 	= Utils.isNotEmpty(billInfo.getTenKH()) 	? billInfo.getTenKH() 		: "";
						
						if (address.equals(""))
							address = Utils.isNotEmpty(billInfo.getSo()) 	? billInfo.getSo() 		: "";
						
						if (Utils.isNotEmpty(billInfo.getKy()) && Utils.isNotEmpty(billInfo.getNam())) {
							detail = new VO("Kỳ Thanh toán", billInfo.getKy() + "/" + billInfo.getNam(), "KYTT");
							invoice.add(detail);
							
							detail = new VO("Tháng", String.valueOf(billInfo.getKy()), "MONTH");
							invoice.add(detail);
							
							detail = new VO("Năm", String.valueOf(billInfo.getNam()), "YEAR");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getId())) {
							
							detail = new VO("Mã hóa đơn",  String.valueOf(billInfo.getId()), "BILLID");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getTongCong())) {
							totalAmount += billInfo.getTongCong();
							
							detail = new VO("Số tiền", String.valueOf(billInfo.getTongCong()), "CURRENCY");
							invoice.add(detail);
						}
						
						detail = new VO("Loại hóa đơn", "--", "MaLoaiHD");
						detail = new VO("Đợt", "", "DOT");
						invoice.add(detail);
						
						invoiceDetail.add(invoice);
					}
					
				if (invoiceDetail.size() == 0) {
					// Error
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}


				invoice.setAmount(totalAmount);
				invoice.setPayerName(name);
			    invoice.setPayerAddress(address);

			} else {
				// Error
				switch (code) {
				case "10": // sai tên đăng nhập
					throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
					
				case "11": // không tìm thấy số danh bạ
				case "12": // sai định dạng 
					throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + "Không tìm thấy mã KH");
					
				case "15": // đã thanh toán
					throw new RestException(MerchantCode.INVOICE_PAID);

				default:
					throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
				}

			}
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {
		
		// 
//		int affectedRow = changeStatus(TransactionStatus.PENDING);
//		if(affectedRow < 1) {
//			throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
//		}
		int affectedRow = 0;
		
		String url = baseUrl + "/api/Bill/PayBill";
		
		PayBillRequset payBillRequset = new PayBillRequset();
		payBillRequset.setDanhBa(order.getCustomerId());
		payBillRequset.setIds(invoice.getLstBillIds());
		
		String maGiaoDich = Utils.generateTID();
		payBillRequset.setMaGiaoDich(maGiaoDich);

		log.info(">> Execute Request PaymentWater NongThon: [CustomerId: " + order.getCustomerId() + " | " + payBillRequset.toJSON() + "]");
		
		ResponseEntity<String> responseEntity = responseEntity(url, payBillRequset, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentWater NongThon: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse+ "]");

		invoice.setRequestApprove(payBillRequset.toJSON());
		invoice.setResponseApprove(jsonResponse);
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}else {
			PayBillResponse res = mapper.readValue(jsonResponse, PayBillResponse.class);
			
			// Kiểm tra mã code
			int code = res.getErrorCode();
			
//			// data test
//	        String emulatorError 	= TestNongthon.emulatorPay(order.getCustomerId(), invoice.getBillId());
//	        code = emulatorError !="" ? Integer.valueOf(emulatorError) 	: code;
//	        //
			
			try {
				Thread.sleep(5000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			
			switch (code) {
			case 0: // Thành công
				invoice.setRefId(maGiaoDich);
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
				break;
			case 13: // thanh toán thất bại
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
			case 12: // Sai định dạng danh bạ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
			case 10: // Sai tên đăng nhập
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
			default :
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new ProviderPendingResultException(CommonCode.SYSTEM_ERROR);
				throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			}
			
			
		}
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		String url = baseUrl + "/api/Bill/CancelBill";
		
		CancelBillRequset req = new CancelBillRequset();
		req.setDanhBa(invoice.getCustomerId());
		req.setIds(invoice.getLstBillIds());
		req.setMaGiaoDich(invoice.getRefId());

		log.info(">> Execute Request RevertWater NONGTHON: [CustomerId: " + invoice.getCustomerId() + " | "+ req.toJSON() + "]");

		ResponseEntity<String> responseEntity = responseEntity(url, req, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
		//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE RevertWater NONGTHON: [CustomerId: " + invoice.getCustomerId() + " | " + jsonResponse+ "]");

		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
		// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		} else {
			CancelBillResponse res = mapper.readValue(jsonResponse, CancelBillResponse.class);

			// Kiểm tra mã code
			int code = res.getErrorCode();
			
//			// data test
//	        String emulatorError 	= TestNongthon.emulatorCancel(invoice.getCustomerId(), invoice.getBillId());
//	        code = emulatorError !="" ? Integer.valueOf(emulatorError) 	: code;
//	        //

	        int affectedRow = 0;
			switch (code) {
			case 0: // Thành công
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			case 14: // Hủy thất bại
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Nhà cung cấp phản hồi thất bại: (" + code + ") " + res.getMessage());

			case 12: // Sai định dạng số danh bạ
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Nhà cung cấp phản hồi thất bại: (" + code + ") " + res.getMessage());
				
			case 10: // Sai tên đăng nhập
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Nhà cung cấp phản hồi thất bại: (" + code + ") " + res.getMessage());
				
			default :
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + code + ") " + res.getMessage());

			}

		}
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		
		String  url = baseUrl + "/api/Bill/GetBill";
		
		GetBillRequset getBillRequset = new GetBillRequset();
		getBillRequset.setDanhBa(invoice.getCustomerId());
		getBillRequset.setHoaDonId(0);	

		log.info(">> Execute Request InquiryWater NongThon: [CustomerId: " + order.getCustomerId() + " | " +getBillRequset.toJSON() + "]");

		// 
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if (affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}

		ResponseEntity<String> responseEntity = responseEntity(url, getBillRequset, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE InquiryWater NongThon: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse + "]");

//		// data test
//        String emulatorError 	= TestSawaco.emulatorInquiry(order.getCustomerId());
//        jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
//        //
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
		
		PayBillResponse res = mapper.readValue(jsonResponse, PayBillResponse.class);
		
		// Kiểm tra mã code
		int code = res.getErrorCode();
		
		switch (code) {
		case 0: // Thành công
//			invoice.setRefId(invoice.getId());
//			affectedRow = changeStatus(TransactionStatus.APPROVED);
//			if (affectedRow < 1)
//				throw new RestException(CommonCode.SYSTEM_ERROR);
//			break;
		case 15: // thanh toán thất bại
//			affectedRow = changeStatus(TransactionStatus.FAILED);
//			if (affectedRow < 1)
//				throw new RestException(CommonCode.SYSTEM_ERROR);
//			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
			
		case 12: // Sai định dạng danh bạ
//			affectedRow = changeStatus(TransactionStatus.FAILED);
//			if (affectedRow < 1)
//				throw new RestException(CommonCode.SYSTEM_ERROR);
//			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + res.getMessage());
			
		case 10: // Sai tên đăng nhập
//			affectedRow = changeStatus(TransactionStatus.FAILED);
//			if (affectedRow < 1)
//				throw new RestException(CommonCode.SYSTEM_ERROR);
//			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
			
		case 11: // không tìm thấy danh bạ
//			affectedRow = changeStatus(TransactionStatus.FAILED);
//			if (affectedRow < 1)
//				throw new RestException(CommonCode.SYSTEM_ERROR);
//			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
			
		default :
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if (affectedRow < 1)
				throw new RestException(CommonCode.SYSTEM_ERROR);
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT);
			
		}
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		
	}
	
	private <T> ResponseEntity<String> responseEntity(String url, T requestObj, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{

		HttpHeaders headers = new HttpHeaders();
		
		headers.set("Authorization", "Bearer " + tokenManager.getToken());
		headers.setContentType(MediaType.APPLICATION_JSON);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(requestObj,headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			
			responseEntity = rest.exchange(url, httpMethod, entity, String.class);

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
			if (e.getMessage().contains("ConnectTimeoutException")) {
				throw new ProviderPendingResultException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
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
	    
//		// data test
//		int emulatorError = TestNongthon.emulatorTimeOut(order);
//		timeoutConnect = emulatorError != 0 ? emulatorError : timeoutConnect;
//		//
		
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
