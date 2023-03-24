package vn.paytech.provider.gateway.provider.finviet;

import java.io.IOException;
import java.net.URI;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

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
import okhttp3.ConnectionPool;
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
import vn.paytech.provider.gateway.io.finviet.BillInfoRequest;
import vn.paytech.provider.gateway.io.finviet.BillInfo;
import vn.paytech.provider.gateway.io.finviet.BillInfoResponse;
import vn.paytech.provider.gateway.io.finviet.BillPayRequest;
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
public class FinvietwaterProvider extends CoreProvider {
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

		client = new OkHttpClient().newBuilder()
				.callTimeout(5, TimeUnit.SECONDS).connectTimeout(5, TimeUnit.SECONDS)
				.readTimeout(5, TimeUnit.SECONDS).addInterceptor(logging).build();

		mediaType = MediaType.parse("application/json");
	}

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException {
		context = "billinfo";
		BillInfoRequest params = new BillInfoRequest();

		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);

		String reqid = Utils.generateTID();
		params.setReqid(reqid);

		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);

		String serviceCode = "water";
		params.setServiceCode(serviceCode);

		params.setProviderCode(provider.getName());
		params.setCustomerCode(order.getCustomerId());
		params.setChecksumByHashKey(hashKey);
		String apiEnpoint = baseUrl + "/billinfo";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request authorize finviet water url " + apiEnpoint + ", body: " + requestStr);
		
		invoice.setRequestIdAuthorize(reqid);
		invoice.setRequestAuthorize(requestStr);

//		resultData = rest.exchange(apiEnpoint, HttpMethod.GET, new HttpEntity<>(params), BillInfoResponse.class).getBody();
//		String responseStr = mapper.writeValueAsString(resultData);
//		log.info("response authorize finviet evn: " + responseStr);
		
		resultData = new BillInfoResponse();
		String responseStr = "";

		/* 
		 * START gia lap du lieu test 
		 * 
		 * */
		CustomerInfo customerInfo = new CustomerInfo();
		List<BillInfo> lssBillInfos = new ArrayList<BillInfo>();
		BillInfo billInfo;
		switch (order.getCustomerId()) {
		case "19001":
			// requestId da ton tai
			resultData.setCode("8");
			break;

		case "19002":
			// checksum khong hop le
			resultData.setCode("1");
			break;
		case "19003":
			// pass khong dung
			resultData.setCode("2");
			break;
		case "19004":
			// requestId da ton tai
			resultData.setCode("5");
			break;
		case "100001":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668175\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"},{\"billId\" : \"31668176\",\"billName\" : Nợ phí,\"amount\" : 90000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 1");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668175");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(90000L);
			billInfo.setBillId("31668176");
			billInfo.setBillName("Nợ phí");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(490000L);
			break;
		case "100002":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668177\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 2");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668177");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100003":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668179\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 3");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668179");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100004":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668181\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 4");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668181");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100005":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668183\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 5");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668183");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100006":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668184\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 6");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668184");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);

			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100007":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"3166815\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 7");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668185");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
		case "100008":
			responseStr="{\"code\" : \"0\",\"message\" : \"Thành công\",\"reqid\" : \"30213135982588\",\"amount\" : 400000,\"minAmt\" : null,\"billInfos\" : [ {\"billId\" : \"31668186\",\"billName\" :nợ cước,\"amount\" : 400000,\"period\" : \"1/2023\"} ],\"customerInfo\" : {\"code\" : \"06456512374\",\"name\" : \"Lương Xuân Trường\",\"asddress\" : null},\"partialPaymentAllowed\" : false}\r\n" +"";
			resultData.setCode("0");
			resultData.setMessage("Thành công");
			
			customerInfo.setCode("0");
			customerInfo.setName("Tran Meo TEST 7");
			customerInfo.setAsddress("Ha Noi");
			resultData.setCustomerInfo(customerInfo);
			
			billInfo = new BillInfo();
			billInfo.setAmount(400000L);
			billInfo.setBillId("31668186");
			billInfo.setBillName("Nợ cước");
			lssBillInfos.add(billInfo);
			
			resultData.setBillInfos(lssBillInfos);
			resultData.setAmount(400000L);
			break;
			
		case "100009":
			resultData.setCode("12");
			resultData.setMessage("Không tìm thấy hóa đơn");
			break;
		case "100010":
			resultData.setCode("11");
			resultData.setMessage("Hệ thống nghẽn");
			break;
		case "100011":
			resultData.setCode("6");
			resultData.setMessage("Tài khoản không đủ tiền");
			break;
		case "100012":
			resultData.setCode("9");
			resultData.setMessage("Giao dịch đang xử lý");
			break;

		default:
			resultData = rest.exchange(apiEnpoint, HttpMethod.GET, new HttpEntity<>(params), BillInfoResponse.class).getBody();
			responseStr = mapper.writeValueAsString(resultData);
			log.info("response authorize finviet evn: " + responseStr);
			break;
		}
		/* 
		 * END gia lap du lieu test 
		 * 
		 * */
		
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
		BillPayRequest params = new BillPayRequest();
		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);
		
		String reqid = Utils.generateTID();
		params.setReqid(reqid);
		
		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);
		
		String serviceCode = "water";
		params.setServiceCode(serviceCode);
		
		params.setProviderCode(order.getServiceProvider().toLowerCase());
		params.setCustomerCode(order.getCustomerId());
		params.setAmount(order.getAmount());
		params.setPayAll(true);
		params.setChecksumByHashKey(hashKey);
		
		String apiEnpoint = baseUrl + "/billpay";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request approve finviet evn url " + apiEnpoint + ", body: " + requestStr);
		
		invoice.setRequestIdApprove(reqid);
		invoice.setRequestApprove(requestStr);
		
//		BillPayResponse result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), BillPayResponse.class).getBody();	
//		String responseStr = mapper.writeValueAsString(result);
//		log.info("response approve finviet evn: " + responseStr);
		
		BillPayResponse result = new BillPayResponse();;
		
		String responseStr = "";

		/*
		 * 
		 *  START gia lap du lieu test  
		 *   */
		switch (order.getCustomerId()) {
		case "19001":
			// thanh cong
			result.setCode("0");
			result.setMessage("Thành Công");
			break;
		case "100001":
			result.setCode("0");
			result.setMessage("Thành Công");
			break;
		case "100002":
			result.setCode("9");
			result.setMessage("Chờ xử lý");
			break;
		case "100003":
			result.setCode("9");
			result.setMessage("Chờ xử lý");
			break;
		case "100004":
			result.setCode("-1");
			result.setMessage("Thất bại");
			break;
		case "100005":
			result.setCode("0");
			result.setMessage("Chờ xử lý");
			break;
		case "100006":
			result.setCode("-1");
			result.setMessage("Thất bại");
			break;
		case "100007":
			result.setCode("0");
			result.setMessage("Thành công");
			break;
		case "100008":
			result.setCode("4");
			result.setMessage("Số tiền không hợp lệ");
			break;
		default:
			result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), BillPayResponse.class).getBody();
			
			responseStr = mapper.writeValueAsString(result);
			log.info("response approve finviet evn: " + responseStr);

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
		if(order.getCustomerId().equals("PE04010020077")) {
			
		}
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
		case "11":
			// hệ thống bị nghẽn
		case "10":
			// không tìm thấy giao dịch
			switch (context) {
			case "inquiry":
				if(statusChange) changeStatus(TransactionStatus.FAILED);
				throw new RestException(OrderCode.ORDER_NOT_FOUND.code, "(" +code + ") " + message);

			default:
				break;
			}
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
		case "100003":
			result.setCode("0");
			result.setMessage("Thành công");
			
			trans.setCode("-1");
			trans.setMessage("Giao dịch thất bại");
			result.setTrans(trans);
			break;
		case "100005":
			result.setCode("0");
			result.setMessage("0 Thành công");
			
			trans.setCode("0");
			trans.setMessage("0 Thành công");
			result.setTrans(trans);
			break;
//		case "100006":
//			result.setCode("0");
//			result.setMessage("Thành công");
//			
//			trans.setCode("10");
//			trans.setMessage("Không tồn tại reqId");
//			result.setTrans(trans);
//			break;
//		case "100007":
//			result.setCode("0");
//			result.setMessage("0 Thành công");
//			
//			trans.setCode("0");
//			trans.setMessage("0 Thành công");
//			result.setTrans(trans);
//			break;
		default:
			result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), CheckTransResponse.class).getBody();
			
			responseStr = mapper.writeValueAsString(result);
			log.info("response inquiry finviet evn: " + responseStr);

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
}