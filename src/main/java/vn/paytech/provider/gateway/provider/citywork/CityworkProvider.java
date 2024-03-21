package vn.paytech.provider.gateway.provider.citywork;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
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
import vn.paytech.provider.gateway.io.citywork.BillInfo;
import vn.paytech.provider.gateway.io.citywork.ResponseInquiryBill;
import vn.paytech.provider.gateway.io.citywork.ResponsePayBill;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class CityworkProvider extends CoreProvider {
	@Value("${citywork.baseUrl}")
	private String baseUrl;
	
	@Value("${citywork.timeout}")
	private int timeout;
	
	@Value("${citywork.deploy}")
	private int deploy;
	
	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
 		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl+"/laythongtinhoadonno")
															.queryParam("maKhachHang", order.getCustomerId());
		
		log.info(">> Execute Request QueryWater CITYWORK: [CustomerId: "+order.getCustomerId()+" | "+builder.toUriString()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.GET);
		
		 // Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = responseEntity.getBody();
        log.info(">> Execute RESPONSE QueryWater CITYWORK: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
        // data test
		if (deploy == 1) {
			String emulatorError = TestCitywork.emulatorQuery(order.getCustomerId());
			jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
		}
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
			if (code.equals("1")) {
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
						
						if (name.equals(""))
							name 	= Utils.isNotEmpty(billInfo.getTenKhachHang()) 	? billInfo.getTenKhachHang() 		: "";
						
						if (address.equals(""))
							address = Utils.isNotEmpty(billInfo.getDiaChi()) 	? billInfo.getDiaChi() 		: "";
						
						if (Utils.isNotEmpty(billInfo.getThang()) && Utils.isNotEmpty(billInfo.getNam())) {
							detail = new VO("Kỳ Thanh toán", billInfo.getThang() + "/" + billInfo.getNam(), "KYTT");
							invoice.add(detail);
							
							detail = new VO("Tháng", String.valueOf(billInfo.getThang()), "MONTH");
							invoice.add(detail);
							
							detail = new VO("Năm", String.valueOf(billInfo.getNam()), "YEAR");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getIdHoaDon())) {
							//String billId = String.valueOf(billInfo.getThang()) + String.valueOf(billInfo.getNam()) + billInfo.getSodb();
							String billId = billInfo.getIdHoaDon();
							
							detail = new VO("Mã hóa đơn", billId, "BILLID");
							invoice.add(detail);
						}
						
						if (Utils.isNotEmpty(billInfo.getTongTien())) {
							totalAmount += billInfo.getTongTien();
							
							detail = new VO("Số tiền", String.valueOf(billInfo.getTongTien()), "CURRENCY");
							invoice.add(detail);
						}
						
						detail = new VO("Loại hóa đơn", "--", "MaLoaiHD");
						invoice.add(detail);
						
						detail = new VO("Phí", "--", "TRANFEE");
						invoice.add(detail);
						
						detail = new VO("Tiêu Thụ", String.valueOf(billInfo.getTieuThu()), "SONUOC");
						invoice.add(detail);
						
						invoiceDetail.add(invoice);
						break;
					}
					
				if (invoiceDetail.size() == 0) {
					// Error
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}

				invoice.setAmount(totalAmount);
				invoice.setPayerName(name);
				invoice.setPayerAddress(address);

			} else if (code.equals("4")) {
				// không tìm thấy KH - Khách hàng hết nợ
				throw new RestException(MerchantCode.INVOICE_PAID);
			} 
			else if(code.equals("5")) {
				// không tìm thấy KH
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + "Không tìm thấy mã KH");
			}else {
				// Error
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);

			}
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {

		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/thanhtoan")
														   .queryParam("idHoaDon", invoice.getBillId())
														   .queryParam("maGiaoDich", invoice.getId())
														   .queryParam("soTien", invoice.getAmount());

		log.info(">> Execute Request PaymentWater CITYWORK: [CustomerId: " + order.getCustomerId() + " | " + URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()) + "]");
		
		// 
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if(affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.GET);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentWater CITYWORK: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse+ "]");
		
		// data test
		if (deploy == 1) {
			String emulatorError 	= TestCitywork.emulatorPay(order.getCustomerId(), invoice.getBillId(), invoice.getId(), serviceCodeObj.getUserConnect());
			jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
		}
        //

		invoice.setRequestApprove(builder.toUriString());
		invoice.setResponseApprove(jsonResponse);
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}else {
			ResponsePayBill res = mapper.readValue(jsonResponse, ResponsePayBill.class);
			
			// Kiểm tra mã code
			String code = res.getCode();
			switch (code) {
			case "1": // Thành công
				invoice.setRefId(invoice.getId());
				
				// kiểm tra validate
				if (res.getData() == null || !res.getData().getIdHoaDon().equals(invoice.getBillId()) || !res.getData().getTaiKhoan().equals(serviceCodeObj.getUserConnect())) {
					// Không tồn tại trương Data
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}
				
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			case "5": // Hóa đơn này đã được thanh toán bởi người khác
			case "4": // KH không tồn tại
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.INVOICE_PAID.code, "(" + code + ")" + res.getMessage());
				
			case "2": // Tài khoản đăng nhập không đúng
			case "3": // Địa chỉ IP không đúng
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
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
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/huythanhtoan")
				   										   .queryParam("idHoaDon", invoice.getBillId());

		log.info(">> Execute Request RevertWater CITYWORK: [CustomerId: " + invoice.getCustomerId() + " | "+ URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()) + "]");

		// 
//		int affectedRow = changeStatus(TransactionStatus.REFUND_PENDING);
//		if (affectedRow < 1) {
//			throw new RestException(CommonCode.SYSTEM_ERROR);
//		}

		ResponseEntity<String> responseEntity = responseEntity(builder, HttpMethod.GET);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
		//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		
		// data test
		if (deploy == 1) {
			String emulatorError = TestCitywork.emulatorCancel(invoice.getCustomerId(), invoice.getBillId());
			jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
		}
		//
		
		log.info(">> Execute RESPONSE RevertWater CITYWORK: [CustomerId: " + invoice.getCustomerId() + " | " + jsonResponse+ "]");

		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
		// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		} else {
			ResponsePayBill res = mapper.readValue(jsonResponse, ResponsePayBill.class);

			// Kiểm tra mã code
			String code = res.getCode();
			
			switch (code) {
			case "1": // Thành công
				
				// kiểm tra validate
				if (res.getData() == null || !res.getData().getIdHoaDon().equals(invoice.getBillId())) {
					// Không tồn tại trương Data
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}
				
				int affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			case "2": // Tài khoản đăng nhập không đúng
			case "3": // Địa chỉ IP không đúng
			case "4": // Không tìm thấy hóa đơn hủy thanh toán
			case "5": // Giao dịch không thành công do hóa đơn bị hủy trước đó
			case "6": // Không được hủy gạch nợ hóa đơn này vì không phải là user đã thanh toán
			case "7": // Hóa đơn này đã được kê khai ngân hàng nên không hủy được
			case "8": // Hóa đơn đã quá 24h thanh toán. Bạn không thể hủy bằng dịch vụ này
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Nhà cung cấp phản hồi thất bại: (" + code + ") " + res.getMessage());

				
			default:
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + code + ") " + res.getMessage());

			}

		}
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		// TODO Auto-generated method stub
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl + "/laythongtinthanhtoan")
				   											.queryParam("idHoaDon", invoice.getBillId());

		log.info(">> Execute Request InquiryWater CITYWORK: [CustomerId: " + order.getCustomerId() + " | " +builder.toUriString() + "]");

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
		log.info(">> Execute RESPONSE PaymentWater CITYWORK: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse + "]");

		// data test
		if (deploy == 1) {
			String emulatorError 	= TestCitywork.emulatorInquiry(order.getCustomerId(), invoice.getBillId(), invoice.getId(), serviceCodeObj.getUserConnect());
			jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
		}
        //
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}else {
			ResponseInquiryBill res = mapper.readValue(jsonResponse, ResponseInquiryBill.class);
			
			// Kiểm tra mã code
			String code = res.getCode();
			switch (code) {
			case "1": // Hóa đơn đã được thanh toán
				// Kiểm tra có đúng user thanh toán không
				invoice.setRefId(invoice.getId());

				// kiểm tra validate
				if (res.getData() == null || !res.getData().getIdHoaDon().equals(invoice.getBillId()) || !res.getData().getTaiKhoan().equals(serviceCodeObj.getUserConnect())) {
					// Không tồn tại trương Data
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}
				
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
				
			case "5": // Hóa đơn chưa thanh toán
			case "4": // Không tìm thấy hóa đơn
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
				
			case "2": // Tài khoản đăng nhập không đúng
			case "3": // Địa chỉ IP không đúng
			default :
//				affectedRow = changeStatus(TransactionStatus.PENDING);
//				if (affectedRow < 1)
//					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			}
			
		}
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		
	}
	
	private ResponseEntity<String> responseEntity(UriComponentsBuilder builder, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		
		RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());

		HttpHeaders headers = new HttpHeaders();
		
		// Tạo chuỗi user:pass và mã hóa thành base64
	    String credentials = serviceCodeObj.getUserConnect() + ":" + serviceCodeObj.getPassConnect();
	    String base64Credentials = Base64.getEncoder().encodeToString(credentials.getBytes());
		
		headers.set("Authorization", "Basic "+base64Credentials);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			responseEntity = rest.exchange(URLDecoder.decode(builder.toUriString(), StandardCharsets.UTF_8.toString()),
					httpMethod, entity, String.class);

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
			if (e.getMessage().contains("ConnectTimeoutException") || e.getMessage().contains("Read timed out")) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timeout NCC");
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
	    //int timeoutConnect = timeout * 1000; // Thời gian timeout (đơn vị: mili giây)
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
