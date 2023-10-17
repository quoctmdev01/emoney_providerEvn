/**
 * 
 */
package vn.paytech.provider.gateway.provider.epay;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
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
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.InvoiceType;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.epay.BillInfo;
import vn.paytech.provider.gateway.io.epay.CancelBillEpay;
import vn.paytech.provider.gateway.io.epay.CheckBillEpay;
import vn.paytech.provider.gateway.io.epay.DataPayment;
import vn.paytech.provider.gateway.io.epay.PaymentBillEpay;
import vn.paytech.provider.gateway.io.epay.QueryBillEpay;
import vn.paytech.provider.gateway.io.epay.ResCancelBillEpay;
import vn.paytech.provider.gateway.io.epay.ResCheckBillEpay;
import vn.paytech.provider.gateway.io.epay.ResPayBillEpay;
import vn.paytech.provider.gateway.io.epay.ResQueryBillEpay;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.EpayUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

/**
 * @author Admin
 *
 */
@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EpayfinanceProvider extends CoreProvider {
	@Value("${epay.clientId}")
	private String clientId;
	
	@Value("${epay.prefix}")
	private String prefix;
	
	@Value("${epay.timeout}")
	private int timeout;
	
	@Value("${epay.url}")
	private String urlEpay;
	
	@Value("${epay.postCode}")
	private String postCode;
	
	@Autowired
	EpayUtils epayUtils;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		
		QueryBillEpay queryBillEpay = new QueryBillEpay();
		queryBillEpay.setOperation("9001");
		queryBillEpay.setFinancialCode(serviceCode);
		queryBillEpay.setContractNo(order.getCustomerId());
		//queryBillEpay.setIdNo("");
		
		
		log.info(">> Execute Request QueryFinance Epay: [CustomerId: "+order.getCustomerId()+" | "+queryBillEpay.toJSON()+"]");
		
		ResponseEntity<String> responseEntity = responseEntity(queryBillEpay, HttpMethod.POST);
		
		 // Kiểm tra mã phản hồi HTTP
        if (responseEntity== null) {
        	//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
        }
        
        String jsonResponse = responseEntity.getBody();
        log.info(">> Execute RESPONSE QueryFinance Epay: [CustomerId: "+order.getCustomerId()+" | "+jsonResponse+"]");
        
		// data test
//		String emulatorError = TestEpay.emulatorFinanceQuery(order.getCustomerId());
//		jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
		//
        
        invoice.setRequestAuthorize(queryBillEpay.toJSON());
        invoice.setResponseAuthorize(jsonResponse);
        
        int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
			
		} else {

			ResQueryBillEpay res = mapper.readValue(jsonResponse, ResQueryBillEpay.class);
			
			int code = res.getReturnCode();
			switch (code) {
			case 0:
				if(!res.getBillInfo().getContractNo().equals(order.getCustomerId()))
					// error
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Không khớp customerId");
				
				List<VO> invoiceVO 	= mapVO(res);
				invoiceDetail.add(invoiceVO);

				if (invoiceDetail.size() == 0) {
					// Error
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
				}

				BillInfo billInfo 	= res.getBillInfo();
				String name 				= Utils.isNotEmpty(res.getCustomerInfo().getCustomerName()) 	? res.getCustomerInfo().getCustomerName() 		: "";
				String address 				= Utils.isNotEmpty(billInfo.getAddress()) 						? billInfo.getAddress()		 					: "";
				Long amountPayment   	= Utils.isNotEmpty(billInfo.getCurrentAmountNeedPayment())   		? billInfo.getCurrentAmountNeedPayment() 		: 0L;
				Long fee				= Utils.isNotEmpty(billInfo.getFee())								? billInfo.getFee()								: 0L;

				invoice.setAmount(amountPayment);
				invoice.setPayerName(name);
				invoice.setPayerAddress(address);
				invoice.setFee(fee);
				
				break;
			
			case 134: // không tìm thấy mã hợp đồng
			case 141: // không tìm thấy mã hóa đơn
			case 142: // Đơn vị tài hính hoặc hóa đơn không chính xác
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + code + ")" + "Không tìm thấy mã KH");
				
			case 143: // hóa đơn đã được thanh toán
				throw new RestException(MerchantCode.INVOICE_PAID.code);
			
			default:
				
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
			}
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {

		PaymentBillEpay req = new PaymentBillEpay();
		req.setOperation("9002");
		req.setFinancialCode(serviceCode);
		
		String referenceId = order.getReferer(); // EPAY|EP|20230726|1234567890
		req.setReferenceId(referenceId);
		req.setBillId(invoice.getBillId());
		req.setCurrentPaymentAmount(invoice.getAmount());
		req.setPostCode(postCode);
		
		log.info(">> Execute Request PaymentFinance Epay: [CustomerId: " + order.getCustomerId() + " | " + req.toJSON() + "]");


//		int affectedRow = changeStatus(TransactionStatus.PENDING);
//		if (affectedRow < 1) {
//			throw new RestException(CommonCode.SYSTEM_ERROR);
//		}

		ResponseEntity<String> responseEntity = responseEntity(req, HttpMethod.POST);

		if (responseEntity == null) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE PaymentFinance Epay: [CustomerId: " + order.getCustomerId() + " | " + jsonResponse + "]");
		
		// data test
//        String emulatorError 	= TestEpay.emulatorFinancePay(order.getCustomerId(), referenceId);
//        jsonResponse = emulatorError !="" ? emulatorError 	: jsonResponse;
//        // giả lập timeout
//        if (order.getCustomerId().equals("FE199900003")){
//        	throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
//        }
        
        //

		invoice.setRequestApprove(req.toJSON());
		invoice.setResponseApprove(jsonResponse);

		int affectedRow = 0;
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		} else {
			ResPayBillEpay res = mapper.readValue(jsonResponse, ResPayBillEpay.class);

			int code = res.getReturnCode();

			switch (code) {
			case 0: // Thành công
				if (!res.getPaymentInfo().getReferenceId().equals(referenceId))
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Không khớp referenceId");
					
				invoice.setRefId(referenceId);
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				break;
			
			case 99:  // Giao dịch pendding
			case 101: // Lỗi trong quá trình xử lý epay
			case 132: // lỗi kết nối đơn vị tài chính
			case 133: // Lỗi xử lý đơn vị tài chính
			case 135: // Lỗi xử lý giữa Epay và đơn vị tài chính
				
				
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + res.getMessage());
				
			case 143: // Đã thanh toán cho hóa đơn này
			case 148: // Mã giao dịch bên đối tác gửi lên đã thanh toán
				
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(MerchantCode.INVOICE_PAID.code, "(" + code + ")" + res.getMessage());
				
			case 146: // Sai về số tiền thanh toán, thanh toán số tiền lớn hoặc nhỏ hơn số tiền được phép thanh toán.
			case 145: // Số tiền thanh toán không đúng định dạng số hoặc quá lớn	
			case 144: // Số tiền thanh toán là bắt buộc
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID.code, "(" + code + ")" + res.getMessage());
				
			case 110: // ClientID không chính xác
			case 111: // ClientID đã bị xóa khỏi hệ thống
			case 112: // ClientID chưa được kích hoạt
			case 113: // Client IP không chính xác với danh sách IP đăng ký
			case 114: // Chữ ký không chính xác
			case 115: // Thời gian truyền lên không được quá 5 phút so với thời điểm Epay nhận được request
			case 116: // Thời gian truyền lên sai vì lý do khác
			case 120: // Mã Operation là bắt buộc
			case 121: // Mã Operation không chính xác
			case 122: // Mã đơn vị tài chính không chính xác
			case 123: // Chứng minh nhân dân gửi lên không đúng định dạng
			case 124: // Mã thu ngân không được quá 30 ký tự
			case 125: // Tên thu ngân không được quá 40 ký tự
			case 126: // Địa chỉ thanh toán không được quá 100 ký tự
			case 130: // Mã hợp đồng là bắt buộc
			case 131: // Mã hợp đồng bắt buộc có độ dài từ 10->22 ký tự
			case 134: // Không tìm thấy mã hợp đồng
			case 136: // Chứng minh nhân dân gửi lên không khớp với hợp đồng
			case 140: // Mã hóa đơn là bắt buộc
			case 141: // Hệ thống không tìm thấy hóa đơn
			case 142: // Đơn vị tài chính hoặc hóa đơn không chính xác
			case 147: // Mã giao dịch bên đối tác gửi lên là bắt buộc
			case 149: // Hệ thống không tìm thấy giao dịch
			case 150: // Mã đơn vị tài chính hoặc mã giao dịch bên đối tác gửi lên không chính xác
			case 151: // Mã giao dịch đối tác gửi lên không đúng định dạng
			case 201: // Giao dịch thất bại do thanh toán vượt quá số lần cho phép trên một hợp đồng.	
			case 202: // postCode không được để trống
			case 203: // Ghi chú hủy GD là bắt buôc và có độ dài < 500 ký tự
			case 204: // Số điện thoại không đúng định dạng
			case 205: // Giao dịch thanh toán trùng với một giao dịch đang chờ xử lý trước đó.
			case 206: // Loại hợp đồng là bắt buộc.
			case 207: // Loại hợp đồng không chính xác.
			case 208: // Mục đích thành toán là bắt buộc.
			case 209: // Mục đích thành toán không chính xác.
			case 198: // Hợp đồng này của Fe Credit, không phải của VPBank
			case 199: // Hợp đồng này của VPBank, không phải của Fe Credit
				
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + res.getMessage());
				
				
			default:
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
		
		CancelBillEpay req = new CancelBillEpay();
		req.setOperation("9004");
		req.setFinancialCode(serviceCode);
		
		//String referenceId = prefix + "EP" + DateUtils.toDateYYYYMMDD(new Date()) + Utils.uniqueNumeric(10); // EPAY|EP|20230726|1234567890
		req.setReferenceId(invoice.getRefId());
		
		if (Utils.isNotEmpty(invoice.getReason()))
			req.setReason(invoice.getReason());
		
		if (Utils.isNotEmpty(invoice.getNote()))
			req.setNote(invoice.getNote());
		
		if (Utils.isNotEmpty(invoice.getUpdateContactNo()))
			req.setUpdateContractNo(invoice.getUpdateContactNo());
		
		if (Utils.isNotEmpty(invoice.getAmountCancel()))
			req.setCancelPaymentAmount(invoice.getAmountCancel());
		
		log.info(">> Execute Request CancelFinance Epay: [CustomerId: " + invoice.getCustomerId() + " | " + req.toJSON() + "]");
		
		// Update pending Table InvoiceCancel
		changeStatusCancel(TransactionStatus.REFUND_PENDING);
		
		// data test
//		if (invoice.getCustomerId().equals("FE1999000267")) {
//			try {
//				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
//			} catch (InterruptedException e) {
//				// Xử lý ngoại lệ nếu cần
//			}
//		}
		
		ResponseEntity<String> responseEntity = responseEntity(req, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE CancelFinance Epay: [CustomerId: " + invoice.getCustomerId() + " | " + jsonResponse + "]");

		// data test
//		String emulatorError = TestEpay.emulatorFinanceCancel(invoice.getCustomerId());
//		jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
		//
		
		// data test
//		if (invoice.getCustomerId().equals("FE1999000264")) {
//			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
//		}
//		if (invoice.getCustomerId().equals("FE1999000266")) {
//			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
//		}
		
		
		invoiceCancel.setRequestRefund(req.toJSON());
		invoiceCancel.setResponseRefund(jsonResponse);
		
		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
		
		ResCancelBillEpay res = mapper.readValue(jsonResponse, ResCancelBillEpay.class);
		int code = res.getReturnCode();
		
		int affectedRow = 0;
		int affectedRowCancel = 0;
		switch (code) {
		case 0: // Thành công
			if (res.getCancel() == 0) {
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if (affectedRow < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);

				// Update table InvoiceCancel
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUNDED);
				if (affectedRowCancel < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);

			} else {
				// hủy pendding
				// Update table InvoiceCancel
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_PENDING);
				if (affectedRowCancel < 1)
					throw new RestException(CommonCode.SYSTEM_ERROR);

				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "Nhà cung cấp phản hồi hủy pendding: (" + code + ") " + res.getMessage());
			}
			break;

		case 110: // ClientID không chính xác
		case 111: // ClientID đã bị xóa khỏi hệ thống
		case 112: // ClientID chưa được kích hoạt
		case 113: // Client IP không chính xác với danh sách IP đăng ký
		case 114: // Chữ ký không chính xác
		case 115: // Thời gian truyền lên không được quá 5 phút so với thời điểm Epay nhận được request
		case 116: // Thời gian truyền lên sai vì lý do khác
		case 120: // Mã Operation là bắt buộc
		case 121: // Mã Operation không chính xác
		case 152: // Lý do hủy là bắt buộc
		case 153: // Lý do hủy không chính xác (không nằm trong danh sách mà Epay cung cấp)
		case 157: // Giao dịch yêu cầu hủy đã được ghi nhận trước đó
		case 158: // Giao dịch yêu cầu hủy đã được hủy thành công trước đó.
		case 159: // Mô tả lý do hủy không được vượt quá 300 ký tự
		case 160: // Mô tả lý do hủy không được chứa các ký tự đặc biệt
		case 161: // Đơn vị tài chính này không hỗ trợ điều chỉnh giao dịch một phần
		case 162: // Số tiền muốn hủy là bắt buộc với yêu cầu điều chỉnh số tiền giao dịch
		case 163: // Số tiền muốn hủy phải lớn hơn hoặc bằng 20.000 vnđ và không được lớn hơn số tiền thanh toán ban đầu – 50.000 vnđ
		case 203: // (Note) Ghi chú hủy GD là bắt buôc và có độ dài < 500 ký tự
		case 134: // Không tìm thấy mã hợp đồng
		case 141: // Hệ thống không tìm thấy hóa đơn
		case 149: // Hệ thống không tìm thấy giao dịch
		case 154: // Mã hợp đồng mới là bắt buộc
		case 155: // Mã hợp đồng mới bắt buộc có độ dài từ 10->22 ký tự
		case 156: // Mã hợp đồng sai (do trùng với mã cũ, format không chính xác…)
		case 142: // Đơn vị tài chính hoặc hóa đơn không chính xác
		case 147: // Mã giao dịch bên đối tác gửi lên là bắt buộc
		case 150: // Mã đơn vị tài chính hoặc mã giao dịch bên đối tác gửi lên không chính xác
		case 151: // Mã giao dịch đối tác gửi lên không đúng định dạng
		case 122: // Mã đơn vị tài chính không chính xác
			
			affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_FAILED);
			if (affectedRowCancel < 1)
				throw new RestException(CommonCode.SYSTEM_ERROR);
			
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,"Nhà cung cấp phản hồi thất bại: (" + code + ") " + res.getMessage());

		default:
			affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_PENDING);
			if (affectedRowCancel < 1)
				throw new RestException(CommonCode.SYSTEM_ERROR);
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi: (" + code + ") " + res.getMessage());

		}
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		
		CheckBillEpay req  = new CheckBillEpay();
		req.setOperation("9005");
		req.setFinancialCode(serviceCode);
		req.setReferenceId(invoice.getRefId());

		log.info(">> Execute Request InquiryFinance Epay: [ Type:"+invoice.getTypeInvoice()+" | CustomerId: " + order.getCustomerId() + " | " +req.toJSON() + "]");

		ResponseEntity<String> responseEntity = responseEntity(req, HttpMethod.POST);

		// Kiểm tra mã phản hồi HTTP
		if (responseEntity == null) {
			//  error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}

		String jsonResponse = responseEntity.getBody();
		log.info(">> Execute RESPONSE InquiryFinance Epay: [Type:"+invoice.getTypeInvoice()+" | CustomerId: " + order.getCustomerId() + " | " + jsonResponse + "]");
		
		// data test
//		String emulatorError = TestEpay.emulatorFinanceInquiry(order.getCustomerId(), invoice.getRefId());
//		jsonResponse = emulatorError != "" ? emulatorError : jsonResponse;
		//

		int statusCode = responseEntity.getStatusCode().value();
		if (statusCode != 200) {
			// error
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp");
		}
		
		ResCheckBillEpay res = mapper.readValue(jsonResponse, ResCheckBillEpay.class);
		
		if (invoice.getTypeInvoice().equals(InvoiceType.INQUIRY_APPROVED.toString())) 
			handleErrorInquiryApproved(res);
		else 
			handleErrorInquiryRefund(res);
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		
	}
	
	private <T> ResponseEntity<String> responseEntity(T requestObj, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		long time	=	System.currentTimeMillis();
		SimpleDateFormat formatter= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date(time);
		
		String requestData 	= clientId.concat(String.valueOf(time/1000));
		String requestTime 	= formatter.format(date);
		//String data 		= mapper.writeValueAsString(requestObj);
		String sign			= EpayUtils.signV2(requestData);

		HttpHeaders headers = new HttpHeaders();
		
		headers.set("ClientID", 	clientId);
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
	
	private List<VO> mapVO(ResQueryBillEpay  res){
		VO detail;
		List<VO> invoiceVO 	= new ArrayList<VO>();
		
		BillInfo billInfo 	= res.getBillInfo();
		
		invoiceVO.add(createVO("Họ Tên", res.getCustomerInfo().getCustomerName(), "CUSTOMER_NAME"));
		
		invoiceVO.add(createVO("CCCD/CMT", res.getCustomerInfo().getIdNo(), "Id_NO"));
		
		invoiceVO.add(createVO("Mã hóa đơn", billInfo.getBillId(), "BILLID"));

		invoiceVO.add(createVO("Số tiền cần thanh toán", billInfo.getCurrentAmountNeedPayment(), "CURENT_AMOUNT_PAYMENT"));
		
		invoiceVO.add(createVO("Số tiền tối thiểu", billInfo.getMinAmount(), "MIN_AMOUNT"));
		
		invoiceVO.add(createVO("Số tiền thanh toán nhỏ nhất", billInfo.getMinRange(), "MIN_RANGE"));
		
		invoiceVO.add(createVO("Số tiền thanh toán lớn nhất",billInfo.getMaxRange(), "MAX_RANGE"));
		
		invoiceVO.add(createVO("Hạn thanh toán", billInfo.getCurrentPaymentExpire(), "CURRENT_DATE_PAYMENT"));
		
		invoiceVO.add(createVO("Tổng số tiền còn lại", billInfo.getTotalAmount() == null ? 0L : billInfo.getTotalAmount(), "TOTAL_AMOUNT"));
		
		invoiceVO.add(createVO("Số tiền nợ còn lại", billInfo.getOweAmount(), "OWE_AMOUNT"));
		
		invoiceVO.add(createVO("Ngày hết hạn thanh toán", billInfo.getExpireDate(), "EXPRICE_DATE"));
		
		invoiceVO.add(createVO("Phí thu hộ", billInfo.getFee(), "FEE"));
		
		invoiceVO.add(createVO("Kỳ thanh toán",billInfo.getCycleDate(), "KYTT"));
		
		detail = new VO("Loại hóa đơn", "--", "MaLoaiHD");
		
		invoiceVO.add(detail);
		
		return invoiceVO;
	}
	
	
	private VO createVO(String name, Object value, String type) {
		return new VO(name, value != null  ? value.toString() : "", type);
	}
	
	private void handleErrorInquiryApproved(ResCheckBillEpay res) {
		int code = res.getReturnCode();
		String message = res.getMessage();
		int affectedRow = 0;
		
		switch (code) {
		case 0: // thành công
			DataPayment dataPayment = res.getDataPayment();

			switch (dataPayment.getPaymentStatus()) {
			case 0: // thanh toán thành công
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case 1: // GD hủy thành công
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case 2: // đổi hợp đồng thành công
				break;
			case 3: // hủy/đổi/điều chỉnh không được chấp nhận
				break;
			case 4: // hủy/đổi/điều chỉnh đang chờ phản hồi
				break;
			case 5: // điều chỉnh tiền thành công
				break;
			case 6: // giao dịch thất bại

				affectedRow = changeStatus(TransactionStatus.FAILED);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + message);
			case 7: // giao dịch pendding
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);

			default:
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
			}
			return;
			
		case 101: 	// Lỗi trong quá trình xử lý bên Epay	
		case 99: 	// Giao dịch pendding
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
		
		case 110: 	// ClientID không chính xác
		case 111: 	// ClientID đã bị xóa khỏi hệ thống
		case 112: 	// ClientID chưa được kích hoạt
		case 113: 	// Client IP không chính xác với danh sách IP đăng ký
		case 114: 	// Chữ ký không chính xác
		case 115: 	// Thời gian truyền lên không được quá 5 phút so với thời điểm Epay nhận được request
		case 116: 	// Thời gian truyền lên sai vì lý do khác
		case 120: 	// Mã Operation là bắt buộc
		case 121: 	// Mã Operation không chính xác
		case 122: 	// Mã đơn vị tài chính không chính xác
		case 147: 	// Mã giao dịch bên đối tác gửi lên là bắt buộc
		case 148: 	// Mã giao dịch bên đối tác gửi lên đã thanh toán
		case 149: 	// Hệ thống không tìm thấy giao dịch
		case 150: 	// Mã đơn vị tài chính hoặc mã giao dịch bên đối tác gửi lên không chính xác
		case 151: 	// Mã giao dịch đối tác gửi lên không đúng định dạng
		case 205: 	// Giao dịch thanh toán trùng với một giao dịch đang chờ xử lý trước đó.
			affectedRow = changeStatus(TransactionStatus.FAILED);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + message);
			
		default :
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
		}
		
	}
	
	private void handleErrorInquiryRefund(ResCheckBillEpay res) {
		int code = res.getReturnCode();
		String message = res.getMessage();
		
		int affectedRow = 0;
		int affectedRowCancel = 0;
		
		switch (code) {
		case 0: // thành công
			DataPayment dataPayment = res.getDataPayment();

			switch (dataPayment.getPaymentStatus()) {
//			case 0: // thanh toán thành công
//				affectedRow = changeStatus(TransactionStatus.APPROVED);
//				if (affectedRow < 1) {
//					changeStatus(TransactionStatus.PENDING);
//					throw new RestException(CommonCode.SYSTEM_ERROR);
//				}
//				break;
			case 1: // GD hủy thành công
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if (affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUNDED);
				if (affectedRowCancel < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case 2: // đổi hợp đồng thành công
				break;
			case 3: // hủy/đổi/điều chỉnh không được chấp nhận
				
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_FAILED);
				if (affectedRowCancel < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + message);
				
			case 4: // hủy/đổi/điều chỉnh đang chờ phản hồi
				
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_PENDING);
				if (affectedRowCancel < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case 5: // điều chỉnh tiền thành công
				break;
			case 6: // giao dịch thất bại

//				affectedRow = changeStatus(TransactionStatus.FAILED);
//				if (affectedRow < 1) {
//					changeStatus(TransactionStatus.PENDING);
//					throw new RestException(CommonCode.SYSTEM_ERROR);
//				}
//				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + message);
				
			case 7: // giao dịch pendding
//				affectedRow = changeStatus(TransactionStatus.PENDING);
//				if (affectedRow < 1) {
//					changeStatus(TransactionStatus.PENDING);
//					throw new RestException(CommonCode.SYSTEM_ERROR);
//				}
//				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);

			default:
				affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_PENDING);
				if (affectedRowCancel < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
			}
			return;
			
		case 101: 	// Lỗi trong quá trình xử lý bên Epay	
		case 99: 	// Giao dịch pendding
			affectedRow = changeStatusCancel(TransactionStatus.PENDING);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
			
		
		case 110: 	// ClientID không chính xác
		case 111: 	// ClientID đã bị xóa khỏi hệ thống
		case 112: 	// ClientID chưa được kích hoạt
		case 113: 	// Client IP không chính xác với danh sách IP đăng ký
		case 114: 	// Chữ ký không chính xác
		case 120: 	// Mã Operation là bắt buộc
		case 121: 	// Mã Operation không chính xác
		case 122: 	// Mã đơn vị tài chính không chính xác
		case 147: 	// Mã giao dịch bên đối tác gửi lên là bắt buộc
		case 148: 	// Mã giao dịch bên đối tác gửi lên đã thanh toán
		case 149: 	// Hệ thống không tìm thấy giao dịch
		case 150: 	// Mã đơn vị tài chính hoặc mã giao dịch bên đối tác gửi lên không chính xác
		case 151: 	// Mã giao dịch đối tác gửi lên không đúng định dạng
		case 205: 	// Giao dịch thanh toán trùng với một giao dịch đang chờ xử lý trước đó.
			affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_FAILED);
			if (affectedRowCancel < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
		throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" + code + ")" + message);	
			
		default :
			affectedRowCancel = changeStatusCancel(TransactionStatus.REFUND_PENDING);
			if (affectedRowCancel < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" + code + ")" + message);
		}
		
	}

}
