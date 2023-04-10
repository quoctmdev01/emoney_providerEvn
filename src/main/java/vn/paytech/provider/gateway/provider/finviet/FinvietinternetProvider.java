package vn.paytech.provider.gateway.provider.finviet;

import java.io.IOException;
import java.net.URI;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.finviet.BillInfo;
import vn.paytech.provider.gateway.io.finviet.BillInfoInternetRequest;
import vn.paytech.provider.gateway.io.finviet.BillInfoResponse;
import vn.paytech.provider.gateway.io.finviet.BillPayInternetRequest;
import vn.paytech.provider.gateway.io.finviet.BillPayResponse;
import vn.paytech.provider.gateway.io.finviet.CheckTransRequest;
import vn.paytech.provider.gateway.io.finviet.CheckTransResponse;
import vn.paytech.provider.gateway.io.finviet.CustomerInfo;
import vn.paytech.provider.gateway.io.finviet.Trans;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
@Slf4j
public class FinvietinternetProvider extends CoreProvider {
	@Value("${finviet.baseUrl}")
	private String baseUrl;

	@Value("${finviet.username}")
	private String username;

	@Value("${finviet.password}")
	private String password;

	@Value("${finviet.secretKey}")
	private String secretKey;

	@Value("${finviet.hashKey}")
	private String hashKey;

	@Autowired
	RestTemplate rest;
	
	BillInfoResponse resultData;

	OkHttpClient client;
	MediaType mediaType;
	private static final Level LEVEL = Level.NONE;

	String context;
	
	@PostConstruct
	public void init() {
		this.rest.setRequestFactory(new HttpComponentsClientHttpRequestWithBodyFactory());
		
		HttpLoggingInterceptor logging = new HttpLoggingInterceptor(
				new okhttp3.logging.HttpLoggingInterceptor.Logger() {

					@Override
					public void log(String message) {
						log.debug(message);
					}

				});

		logging.setLevel(LEVEL);

		client = new OkHttpClient().newBuilder().addInterceptor(logging).build();

		mediaType = MediaType.parse("application/json");
	}

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException {
		context = "billinfo";
		BillInfoInternetRequest params = new BillInfoInternetRequest();

		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);

		String reqid = Utils.generateTID();
		params.setReqid(reqid);

		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);

		String serviceCode = "adsl";
		params.setServiceCode(serviceCode);

		params.setProviderCode(provider.getName());

		params.setCustomerCode(order.getCustomerId());
		
		params.setAreaCode(area.getAreaCode());

		params.setChecksumByHashKey(hashKey);

		String apiEnpoint = baseUrl + "/billinfo";
		
		String requestStr = mapper.writeValueAsString(params);
		log.info("request authorize finviet internet url " + apiEnpoint + ", body: " + requestStr);
		
		invoice.setRequestIdAuthorize(reqid);
		invoice.setRequestAuthorize(requestStr);

//		resultData = rest.exchange(apiEnpoint, HttpMethod.GET, new HttpEntity<>(params), BillInfoResponse.class).getBody();
//		String responseStr = mapper.writeValueAsString(resultData);
//		log.info("response authorize finviet internet: " + responseStr);

		resultData = new BillInfoResponse();
		String responseStr = "";

		
		// gia lap du lieu test
		switch (order.getCustomerId()) {
		case "NET19001":
			if (!params.getProviderCode().equals("vnpt") || !area.getAreaCode().equals("190100@000026")) {
				resultData.setCode("12");
				break;
			}
			responseStr = "{\r\n" + " \"code\":\"0\",\r\n" + "   \"message\":\"Thành công\",\r\n \"reqid\":\"30207113688005\",\r\n" + "   \"amount\":952236,\r\n" + "   \"minAmt\":null,\r\n \"billInfos\":[\r\n" + "  {\r\n" + " \"billId\":null,\r\n \"billName\":null,\r\n" + "  \"amount\":952236,\r\n \"period\":null\r\n" + "      }\r\n" + "   ],\r\n" + "   \"customerInfo\":{\r\n \"code\":\"NET19001\",\r\n" + "      \"name\":\"Tran Meo TEST NET\",\r\n \"asddress\":null\r\n" + "   },\r\n" + "   \"partialPaymentAllowed\":false\r\n" + "}";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			CustomerInfo customerInfo = new CustomerInfo();
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST NET");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			List<BillInfo> lssBillInfos = new ArrayList<BillInfo>();
			BillInfo billInfo = new BillInfo();
			billInfo.setAmount(100000L);
			billInfo.setBillId("TEST");
			billInfo.setBillName("TEST_BILL_NAME");
			lssBillInfos.add(billInfo);
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(100000L);
			break;

		case "NET19002":
			// checksum khong hop le
			resultData.setCode("1");
			break;
		case "NET19003":
			// pass khong dung
			resultData.setCode("2");
		case "NET19004":
			// requestId da ton tai
			resultData.setCode("8");
			break;
		case "NET19018":
			// quá số lần sai pass
			resultData.setCode("5");
			break;
		case "NET19005":
			// KH hết nợ
			resultData.setCode("13");
			break;
		case "NET19006":
			// mã KH không tồn tại
			resultData.setCode("12");
			break;
		case "NET19007":
			// pendding
			resultData.setCode("9");
			break;
		case "NET19008":
			// Hệ thống bị nghẽn
			resultData.setCode("11");
			break;
		case "NET19009":
			// Tai khoan khong du tien
			resultData.setCode("6");
			break;
		case "NET19010":
		case "NET19011":
		case "NET19012":
		case "NET19013":
		case "NET19014":
		case "NET19015":
		case "NET19016":
		case "NET19019":
		case "NET19020":
		case "NET19021":
		case "NET19022":
		case "NET19023":
		case "NET19024":
		case "NET19025":
		case "NET19026":
		case "NET19027":
		case "NET19028":
		case "NET19029":
		case "NET19030":
			responseStr = "{\r\n" + " \"code\":\"0\",\r\n" + "   \"message\":\"Thành công\",\r\n \"reqid\":\"30207113688005\",\r\n" + "   \"amount\":100000,\r\n" + "   \"minAmt\":null,\r\n \"billInfos\":[\r\n" + "  {\r\n" + " \"billId\":null,\r\n \"billName\":null,\r\n" + "  \"amount\":100000,\r\n \"period\":null\r\n" + "      }\r\n" + "   ],\r\n" + "   \"customerInfo\":{\r\n \"code\":\"NET19001\",\r\n" + "      \"name\":\"Tran Meo TEST NET\",\r\n \"asddress\":null\r\n" + "   },\r\n" + "   \"partialPaymentAllowed\":false\r\n" + "}";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			customerInfo = new CustomerInfo();
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST NET");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			lssBillInfos = new ArrayList<BillInfo>();
			billInfo = new BillInfo();
			billInfo.setAmount(100000L);
			billInfo.setBillId("TEST");
			billInfo.setBillName("TEST_BILL_NAME");
			lssBillInfos.add(billInfo);
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(100000L);
			break;
		case "NET19017":
			responseStr = "{\r\n" + " \"code\":\"0\",\r\n" + "   \"message\":\"Thành công\",\r\n \"reqid\":\"30207113688005\",\r\n" + "   \"amount\":100000,\r\n" + "   \"minAmt\":null,\r\n \"billInfos\":[\r\n" + "  {\r\n" + " \"billId\":null,\r\n \"billName\":null,\r\n" + "  \"amount\":100000,\r\n \"period\":null\r\n" + "      }\r\n" + "   ],\r\n" + "   \"customerInfo\":{\r\n \"code\":\"NET19001\",\r\n" + "      \"name\":\"Tran Meo TEST NET\",\r\n \"asddress\":null\r\n" + "   },\r\n" + "   \"partialPaymentAllowed\":false\r\n" + "}";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			customerInfo = new CustomerInfo();
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST NET");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			lssBillInfos = new ArrayList<BillInfo>();
			billInfo = new BillInfo();
			billInfo.setAmount(100000L);
			billInfo.setBillId("TEST1");
			billInfo.setBillName("TEST_BILL_NAME1");
			lssBillInfos.add(billInfo);
			
			BillInfo billInfo1 = new BillInfo();
			billInfo1.setAmount(200000L);
			billInfo1.setBillId("TEST2");
			billInfo1.setBillName("TEST_BILL_NAME2");
			lssBillInfos.add(billInfo1);
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(200000L);
			break;
		default:
			responseStr = mapper.writeValueAsString(resultData);
			resultData = rest.exchange(apiEnpoint, HttpMethod.GET, new HttpEntity<>(params), BillInfoResponse.class).getBody();
			log.info("response authorize finviet internet: " + responseStr);
			break;
		}
		// gia lap du lieu test

		
		invoice.setResponseAuthorize(responseStr);
		
		handleError(resultData.getCode(), resultData.getMessage(), false);

		invoice.setPayerAddress(Utils.isNotEmpty(resultData.getCustomerInfo().getAsddress()) ? resultData.getCustomerInfo().getAsddress() : "Unknown");
		invoice.setPayerName(resultData.getCustomerInfo().getName());

		invoice.setAmount(resultData.getAmount());
		
		changeStatus(TransactionStatus.AUTHORIZED);
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		context = "billpay";
		if(directApprove) {
			changeStatus(TransactionStatus.APPROVED);
			return;
		}
		BillPayInternetRequest params = new BillPayInternetRequest();
		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);
		
		String reqid = Utils.generateTID();
		params.setReqid(reqid);

		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);

		String serviceCode = "adsl";
		params.setServiceCode(serviceCode);
		params.setProviderCode(provider.getName());
		params.setCustomerCode(order.getCustomerId());
		params.setAmount(order.getAmount());
		params.setAreaCode(order.getServiceCode());
		params.setPayAll(true);
		params.setChecksumByHashKey(hashKey);
		
		String apiEnpoint = baseUrl + "/billpay";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request approve finviet evn url " + apiEnpoint + ", body: " + requestStr);
		
		invoice.setRequestIdApprove(reqid);
		invoice.setRequestApprove(requestStr);

//		BillPayResponse result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), BillPayResponse.class).getBody();
//		String responseStr = mapper.writeValueAsString(result);
//		log.info("response approve finviet internet: " + responseStr);
		
		BillPayResponse result = new BillPayResponse();
		String responseStr = "";

		
		/*
		 * 
		 *  START gia lap du lieu test  
		 *   */
		switch (order.getCustomerId()) {
		case "NET19001":
			// thanh cong
			result.setCode("0");
			result.setMessage("Thành Công");
			break;
		case "NET19010":
			result.setCode("9");
			result.setMessage("Đang xử lý");
			break;
		case "NET19011":
			result.setCode("4");
			result.setMessage("Số tiền không hợp lệ");
			break;
		case "NET19012":
			result.setCode("11");
			result.setMessage("Hệ thống nghẽn");
			break;
		case "NET19013":
			result.setCode("11");
			result.setMessage("Hệ thống nghẽn");
			break;
		case "NET19014":
			result.setCode("-1");
			result.setMessage("Thất Bại");
			break;
		case "NET19015":
			result.setCode("9");
			result.setMessage("Pendding");
			break;
		case "NET19016":
			result.setCode("9");
			result.setMessage("Pendding");
			break;
		case "NET19019":
			result.setCode("6");
			result.setMessage("Tài khoản không đủ tiền");
			break;
		case "NET19020":
			result.setCode("7");
			result.setMessage("Dịch vụ chưa được hỗ trợ hoặc đang bảo trì");
			break;
		case "NET19021":
			result.setCode("8");
			result.setMessage("ReqId đã tồn tại");
			break;
		case "NET19022":
			result.setCode("10");
			result.setMessage("Không tìm thấy thông tin giao dịch");
			break;
		case "NET19023":
			result.setCode("12");
			result.setMessage("Không tìm thấy hóa đơn");
			break;
		case "NET19024":
			result.setCode("13");
			result.setMessage("Hóa đơn không còn nợ");
			break;
		case "NET19025":
		case "NET19026":
		case "NET19027":
		case "NET19028":
		case "NET19029":
		case "NET19030":
			result.setCode("9");
			result.setMessage("Pendding");
			break;
		default:
			result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), BillPayResponse.class).getBody();
			responseStr = mapper.writeValueAsString(result);
			log.info("response approve finviet NET: " + responseStr);
			break;
		}
		/*
		 *  END gia lap du lieu test  
		 *   
		 *   */
		
		invoice.setResponseApprove(responseStr);
		invoice.setRefId(result.getTransid());
		
		handleError(result.getCode(), result.getMessage(), true);
		
		if(result.getCode().equals("0")) {
			changeStatus(TransactionStatus.APPROVED);
		}
	}
	
	void handleError(String code, String message, boolean statusChange) {
		switch (code) {
		case "0":
			break;
		case "-1":
			// finviet trả thất bại
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" +code + ") " + message);
//			throw new ProviderFailedResultException("(" +code + ") " + message);
		
		case "12":
			// không tìm thấy hóa đơn => finviet báo đây là trường hợp không tìm thấy mã khách hàng
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" +code + ") " + message);
		
		case "6":
			// tài khoản không đủ tiền??? giống quá hạn mức EVN HN???
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "(" +code + ") " + message);
			
			
		case "9":
			// pending
			if(statusChange) changeStatus(TransactionStatus.PENDING);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" +code + ") " + message); 	// 606
			

		case "13":
			// khách hàng đã hết nợ
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.INVOICE_PAID.code, "(" +code + ") " + message);
			
		
		// các trường hợp này trả 099 lỗi hệ thống để MainApi pending và thử lại
		case "1":
			// checksum không hợp lệ
		case "2":
			// password không đúng
		case "4":
			// số tiền không hợp lệ
		case "5":
			// quá số lần sai mật khẩu, tài khoản bị khóa
		case "7":
			// finviet trả maintain
		case "8":
			// reqid tồn tại
		case "10":
			// không tìm thấy giao dịch
			switch (context) {
			case "inquiry":
				if(statusChange) changeStatus(TransactionStatus.FAILED);
				throw new RestException(OrderCode.ORDER_NOT_FOUND.code, "(" +code + ") " + message);

			default:
				break;
			}
		case "11":
			// hệ thống bị nghẽn
		default:
			// mã lỗi không xác định
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "(" +code + ") " + message);
		}
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		if(resultData.getAmount() <= 0) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp response tổng số tiền cần thanh toán là " + resultData.getAmount() + " => không hợp lệ");
		}
		List<BillInfo> billInfos = resultData.getBillInfos();
		for (BillInfo billInfo : billInfos) {
			VO detail;
			List<VO> invoice = new ArrayList<VO>();
			if(Utils.isEmpty(billInfo.getPeriod())) {
				if(Utils.isNotProduct(env)) {
					billInfo.setPeriod("1");
				} else 
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp response không kèm đợt thanh toán");
			}
			detail = new VO("Kỳ Thanh toán", billInfo.getPeriod(), "KYTT");
			invoice.add(detail);
			
			if(Utils.isEmpty(billInfo.getBillId())) {
				if(Utils.isNotProduct(env)) {
					billInfo.setBillId("fake_bill_id");
				} else 
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp response không kèm mã hóa đơn");
			}
			detail = new VO("Mã hóa đơn", billInfo.getBillId(), "BILLID");
			invoice.add(detail);

			detail = new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY");
			invoice.add(detail);
			
			if(Utils.isNotEmpty(billInfo.getBillName())) {
				detail = new VO("Tên hóa đơn", billInfo.getBillName(), "BILLNAME");
				invoice.add(detail);
			}
			invoiceDetail.add(invoice);
		}
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		log.info("Inquiry Invoice: " + mapper.writeValueAsString(invoice));
		context = "inquiry";
		CheckTransRequest params = new CheckTransRequest();
		params.setUsername(username);
		if(invoice.getRequestIdApprove() == null) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		params.setReqid(invoice.getRequestIdApprove());
		params.setChecksumByHashKey(hashKey);
		
		String apiEnpoint = baseUrl + "/checktrans";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request inquiry finviet topup url " + apiEnpoint + ", body: " + requestStr);
		
//		CheckTransResponse result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), CheckTransResponse.class).getBody();
//		String responseStr = mapper.writeValueAsString(result);
//		log.info("response inquiry finviet evn: " + responseStr);
		
		CheckTransResponse result = new CheckTransResponse();
		String responseStr = "";		
		
		/*
		 * 
		 *  START gia lap du lieu test  
		 *   */
		Trans trans = new Trans();
		switch (order.getCustomerId()) {
		case "NET19012":
			result.setCode("0");
			result.setMessage("Thành công");
			
			trans.setCode("0");
			trans.setMessage("Thành công");
			result.setTrans(trans);
			break;
		case "NET19013":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("-1");
			trans.setMessage("Thất bại");
			result.setTrans(trans);
			break;
		case "NET19015":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("0");
			trans.setMessage("Thành Công");
			result.setTrans(trans);
			break;
		case "NET19016":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("-1");
			trans.setMessage("Thất bại");
			result.setTrans(trans);
			break;
		case "NET19025":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("9");
			trans.setMessage("Pendding");
			result.setTrans(trans);
			break;
		case "NET19026":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("12");
			trans.setMessage("Không tìm thấy hóa đơn");
			result.setTrans(trans);
			break;
		case "NET19027":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("6");
			trans.setMessage("Tài khoản không đủ tiền");
			result.setTrans(trans);
			break;
		case "NET19028":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("13");
			trans.setMessage("Hóa đơn không còn nợ");
			result.setTrans(trans);
			break;
		case "NET19029":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("10");
			trans.setMessage("Không tìm thấy giao dịch");
			result.setTrans(trans);
			break;
		case "NET19011":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("4");
			trans.setMessage("Số tiền không hợp lệ");
			result.setTrans(trans);
			break;
		case "NET19030":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("8");
			trans.setMessage("ReqId đã tồn tại");
			result.setTrans(trans);
			break;
		default:
			result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), CheckTransResponse.class).getBody();
			responseStr = mapper.writeValueAsString(result);
			log.info("response inquiry finviet NET: " + responseStr);
			break;
		}
		/*
		 *  END gia lap du lieu test  
		 *   
		 *   */
		
		// handle check trans result
		handleError(result.getCode(), result.getMessage(), false);
		
		if(result.getTrans() != null)
			// handle trans status result
			handleErrorInquiry(result.getTrans().getCode(), result.getTrans().getMessage(), true);
		
		if(result.getTrans().getCode().equals("0")) {
			changeStatus(TransactionStatus.APPROVED);
		}
	}
	
	void handleErrorInquiry(String code, String message, boolean statusChange) {
		switch (code) {
		case "0":
			break;
		case "-1":
			// finviet trả thất bại
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			break;		
		case "12":
			// không tìm thấy hóa đơn => finviet báo đây là trường hợp không tìm thấy mã khách hàng
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			break;		
		case "6":
			// tài khoản không đủ tiền??? giống quá hạn mức EVN HN???
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			break;
		case "9":
			// pending
			if(statusChange) changeStatus(TransactionStatus.PENDING);
			break;
		case "13":
			// khách hàng đã hết nợ
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			break;		
			
		// các trường hợp này trả 099 lỗi hệ thống để MainApi pending và thử lại
		case "1":
			// checksum không hợp lệ
		case "2":
			// password không đúng
		case "4":
			// số tiền không hợp lệ
		case "5":
			// quá số lần sai mật khẩu, tài khoản bị khóa
		case "7":
			// finviet trả maintain
		case "8":
			// reqid tồn tại
		case "10":
			// không tìm thấy giao dịch
			switch (context) {
			case "inquiry":
				if(statusChange) changeStatus(TransactionStatus.FAILED);
				throw new RestException(OrderCode.ORDER_NOT_FOUND.code, "(" +code + ") " + message);

			default:
				break;
			}
		case "11":
			// hệ thống bị nghẽn
		default:
			// mã lỗi không xác định
			if(statusChange) changeStatus(TransactionStatus.FAILED);
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "(" +code + ") " + message);
		}
	}

	private static final class HttpComponentsClientHttpRequestWithBodyFactory
			extends HttpComponentsClientHttpRequestFactory {
		@Override
		protected HttpUriRequest createHttpUriRequest(HttpMethod httpMethod, URI uri) {
			if (httpMethod == HttpMethod.GET) {
				return new HttpGetRequestWithEntity(uri);
			}
			return super.createHttpUriRequest(httpMethod, uri);
		}
	}

	private static final class HttpGetRequestWithEntity extends HttpEntityEnclosingRequestBase {
		public HttpGetRequestWithEntity(final URI uri) {
			super.setURI(uri);
		}

		@Override
		public String getMethod() {
			return HttpMethod.GET.name();
		}
	}
	
//	private String mappingProviderCode(String providerCode) {
//		switch (providerCode) {
//		case "INTERNET_VNPT":
//			return "vnpt";
//		default:
//			return "vnpt";
//		}
//	}
}