package vn.paytech.provider.gateway.provider.finviet;

import java.io.IOException;
import java.net.URI;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;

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
import vn.paytech.provider.gateway.common.JConstants.Telco;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.finviet.BillInfoResponse;
import vn.paytech.provider.gateway.io.finviet.CheckTransRequest;
import vn.paytech.provider.gateway.io.finviet.CheckTransResponse;
import vn.paytech.provider.gateway.io.finviet.TopupRequest;
import vn.paytech.provider.gateway.io.finviet.TopupResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.PhoneUtils;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
public class FinviettopupProvider extends CoreProvider {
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
		log.info("authorize");
		invoice.setAmount(order.getAmount());
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		TopupRequest params = new TopupRequest();
		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);

		String reqid = Utils.generateTID();
		params.setReqid(reqid);
		invoice.setRequestIdApprove(reqid);

		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);
		
		Telco telco = PhoneUtils.GetTelcoNameBrPrefix(order.getCustomerId());
		if(Utils.isNotEmpty(order.getServiceCode())) {
			telco = Telco.valueOf(order.getServiceCode());
		}
		String telcoName = "";
		switch (telco) {
		case Viettel:
			telcoName = "vte";
			break;
		case Vinaphone:
			telcoName = "vnp";
			break;
		case Gmobile:
			telcoName = "gmb";
			break;
		case Mobifone:
			telcoName = "mbf";
			break;
		case Vietnamobile:
			telcoName = "vnm";
			break;
		default:
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		params.setPhone(order.getCustomerId());
		params.setAmount(order.getAmount());
		
		if(Utils.isEmpty(telcoName)) throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		params.setTelco(telcoName);
		
		params.setChecksumByHashKey(hashKey);
		
		String apiEnpoint = baseUrl + "/topup";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request approve finviet topup url " + apiEnpoint + ", body: " + requestStr);
		invoice.setRequestApprove(requestStr);
		
		TopupResponse result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), TopupResponse.class).getBody();
		
		String responseStr = mapper.writeValueAsString(result);
		log.info("response approve finviet topup: " + responseStr);
		
		invoice.setResponseApprove(responseStr);
		
		invoice.setRefId(result.getTransid());
		
		handleError(result.getCode(), result.getMessage(), true);
		
		if(result.getCode().equals("0")) {
			changeStatus(TransactionStatus.APPROVED);
		}
	}

	private void handleError(String code, String message, boolean statusChange) {
		switch (code) {
		case "0":
			break;
		case "-1":
			// finviet trả thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "(" +code + ") " + message); 				// 603
		case "101":
			// Lỗi nhà mạng, nạp tiền thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_TELCO_ERROR.code, "(" +code + ") " + message); 				// 611
		case "102":
			// Thuê bao trả sau, nạp tiền thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_ERROR_CAUSE_POSTPAID.code, "(" +code + ") " + message);		// 612
		case "103":
			// Thuê bao mới kích hoạt, nạp tiền thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_ERROR_CAUSE_NEW_THUE_BAO.code, "(" +code + ") " + message);	// 613
		case "104":
			// Thuê bao bị khóa, nạp tiền thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_ERROR_CAUSE_LOCKED_THUE_BAO.code, "(" +code + ") " + message); // 614
		case "105":
			// Thuê bao không hợp lệ, nạp tiền thất bại
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_ERROR_CAUSE_INVALID_THUE_BAO.code, "(" +code + ") " + message); // 615
			
		case "6":
			// tài khoản không đủ tiền??? giống quá hạn mức EVN HN???
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "(" +code + ") " + message);				// 409
			
			
		case "9":
			// pending
			changeStatus(TransactionStatus.PENDING);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, "(" +code + ") " + message); 	// 606
			
		case "3":
			// Số điện thoại không hợp lệ
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.PHONE_INVALID.code, "(" +code + ") " + message);								// 405
		case "4":
			// số tiền không hợp lệ
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID.code, "(" +code + ") " + message);						// 605
		
		
		// các trường hợp này trả 099 lỗi hệ thống để MainApi pending và thử lại
		case "1":
			// checksum không hợp lệ
		case "2":
			// password không đúng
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
		default:
			// mã lỗi không xác định
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "(" +code + ") " + message);								// 099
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
		context = "inquiry";
		
		CheckTransRequest params = new CheckTransRequest();
		params.setUsername(username);
		if(invoice.getRequestIdApprove() == null) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		params.setReqid(invoice.getRequestIdApprove());
		params.setChecksumByHashKey(hashKey);
		
		String apiEnpoint = baseUrl + "/checktrans";
//		apiEnpoint = "https://db27f1e30fd2f2ce826aa3762af194dd.m.pipedream.net";
		String requestStr = mapper.writeValueAsString(params);
		log.info("request inquiry finviet topup url " + apiEnpoint + ", body: " + requestStr);
		
		CheckTransResponse result = rest.exchange(apiEnpoint, HttpMethod.POST, new HttpEntity<>(params), CheckTransResponse.class).getBody();
		
		String responseStr = mapper.writeValueAsString(result);
		log.info("response inquiry finviet topup: " + responseStr);
		
		// handle check trans result
		handleError(result.getCode(), result.getMessage(), false);
		
		if(result.getTrans() != null)
			// handle trans status result
			handleError(result.getTrans().getCode(), result.getTrans().getMessage(), true);
		
		if(result.getTrans().getCode().equals("0")) {
			changeStatus(TransactionStatus.APPROVED);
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
