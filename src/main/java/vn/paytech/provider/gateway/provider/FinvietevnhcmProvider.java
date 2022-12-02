package vn.paytech.provider.gateway.provider;

import java.io.IOException;
import java.net.URI;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.controller.EvnController;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.finviet.BillRequest;
import vn.paytech.provider.gateway.io.finviet.BillInfo;
import vn.paytech.provider.gateway.io.finviet.BillInfoResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.FinvietUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
@Slf4j
public class FinvietevnhcmProvider extends CoreProvider {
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
		BillRequest params = new BillRequest();

		params.setUsername(username);
		params.setEncryptPassword(secretKey, password);

		String reqid = Utils.generateTID();
		params.setReqid(reqid);

		String reqtime = DateUtils.toNow();
		params.setReqtime(reqtime);

		String serviceCode = "evn";
		params.setServiceCode(serviceCode);

		params.setProviderCode("hcm");

		params.setCustomerCode(order.getCustomerId());

		params.setChecksumByHashKey(hashKey);

		String apiEnpoint = baseUrl + "/billinfo";
//		apiEnpoint = "https://db27f1e30fd2f2ce826aa3762af194dd.m.pipedream.net";
		log.info("request finviet url " + apiEnpoint + ", body: " + mapper.writeValueAsString(params));

		resultData = rest.exchange(apiEnpoint, HttpMethod.GET, new HttpEntity<>(params), BillInfoResponse.class).getBody();
		
		log.info("responseBody: " + mapper.writeValueAsString(resultData));

		invoice.setPayerAddress(resultData.getCustomerInfo().getAsddress());
		invoice.setPayerName(resultData.getCustomerInfo().getName());

		invoice.setAmount(resultData.getAmount());
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		Invoice invoiceTemp = invoice;
		throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
	}

	private String requestFinviet(String url, String method, Object payload) throws IOException {
		JSONObject jsonObject = new JSONObject(payload);
		RequestBody body = RequestBody.create(mediaType, jsonObject.toString());
		Request request = new Request.Builder().url(url).method(method, body)
				.addHeader("Content-Type", "application/json").build();

		Response response = client.newCall(request).execute();

		return response.body().string();
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		if(resultData.getAmount() <= 0) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp response tổng số tiền cần thanh toán là " + resultData.getAmount() + " => không hợp lệ");
		}
		List<BillInfo> billInfos = resultData.getBillInfos();
		VO detail;
		List<VO> invoice = new ArrayList<VO>();
		for (BillInfo billInfo : billInfos) {
			if(Utils.isEmpty(billInfo.getPeriod())) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp response không kèm đợt thanh toán");
			}
			detail = new VO("Đợt", billInfo.getPeriod(), "DOT");
			invoice.add(detail);
			
			if(Utils.isEmpty(billInfo.getBillId())) {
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
		}
		invoiceDetail.add(invoice);
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		// TODO Auto-generated method stub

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