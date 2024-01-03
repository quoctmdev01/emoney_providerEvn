package vn.paytech.provider.gateway.service.connect.impl;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import javax.annotation.PostConstruct;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;
import vn.paytech.provider.gateway.entity.InsurancePremium;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.exception.result.FailedResultRestException;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderRequest;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderResponse;
import vn.paytech.provider.gateway.io.insurance.InsuranceQueryRequest;
import vn.paytech.provider.gateway.io.insurance.igloo.AddOns;
import vn.paytech.provider.gateway.io.insurance.igloo.Address;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyRequest;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.CustomerInfo;
import vn.paytech.provider.gateway.io.insurance.igloo.Extension;
import vn.paytech.provider.gateway.io.insurance.igloo.GetPolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.IglooResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.Insured;
import vn.paytech.provider.gateway.io.insurance.igloo.Options;
import vn.paytech.provider.gateway.io.insurance.igloo.Premium;
import vn.paytech.provider.gateway.service.InsurancePremiumService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.service.connect.InsuranceConnect;
import vn.paytech.provider.gateway.vo.VO;

@Component
public class IglooInsuranceConnect implements InsuranceConnect {

	private static final Logger logger = LoggerFactory.getLogger(IglooInsuranceConnect.class);

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private ProviderService providerService;

	@Autowired
	private InsurancePremiumService insurancePremiumService;

	@Value("${igloo.baseUrl}")
	private String baseUrl;

	@Value("${igloo.username}")
	private String username;

	@Value("${igloo.secretKey}")
	private String secretKey;

	@Value("${igloo.motor.paPersonPremium:20000}")
	private long paPersonMotorPremium;

	@Value("${igloo.process.period:6000}")
	private long processPeriod;

	private Provider provider;

	private Properties vehicleTypeProps;

	private Properties motorVehicleTypeProps;

	private Properties originTypeProps;

	private Properties periodProps;

	private DateFormat formatter;

	private DateFormat dateTimeFormatter;

	private DateFormat defaultFormatter;

	@PostConstruct
	private void init() throws IOException {
		this.provider = providerService.findByName(InsuranceIssuer.IGLOO.name().toLowerCase());
		this.formatter = new SimpleDateFormat("dd/MM/yyyy");
		this.dateTimeFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		this.defaultFormatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		this.periodProps = PropertiesLoaderUtils
				.loadProperties(new ClassPathResource("Insurance/Igloo/period-config.properties"));
		this.originTypeProps = PropertiesLoaderUtils
				.loadProperties(new ClassPathResource("Insurance/Igloo/origin-config.properties"));
		this.vehicleTypeProps = PropertiesLoaderUtils
				.loadProperties(new ClassPathResource("Insurance/Igloo/vehicle-type-config.properties"));
		this.motorVehicleTypeProps = PropertiesLoaderUtils
				.loadProperties(new ClassPathResource("Insurance/Igloo/motor-vehicle-type-config.properties"));
	}

	@Override
	public Provider getProvider() {
		return provider;
	}

	/**
	 * Calculate Premium
	 */
	@Override
	public Long calculatePremium(InsuranceQueryRequest request) {
		switch (request.getInsuranceProduct()) {
		case INSURANCE_CAR:
			return calculateCarTPLPremium(request);
		case INSURANCE_MOTOR:
			request.setSeatsNumber(0);
			request.setTonnage(0);
			return calculateMotorTPLPremium(request);
		default:
			throw new FailedResultRestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
	}

	public Long calculateCarTPLPremium(InsuranceQueryRequest request) {
		IglooResponse<Premium> response = null;
		String responseStr = null;
		Extension requestDto = new Extension();
		AddOns addOns = new AddOns();
		requestDto.setAdd_ons(addOns);
		requestDto.setSeats_number(request.getSeatsNumber());
		requestDto.setPeriod(getPeriod(request.getPeriod()));
		requestDto.setTonnage(request.getTonnage());
		requestDto.setVehicle_type(getVehicleType(request.getVehicleType()));

		if (request.getPaPersonNumber() > 0) {
			addOns.setEnabled(true);
			switch (new Long(request.getPaPersonAmount()).intValue()) {
			case 20000000:
				addOns.setOptions(new Options(String.valueOf(request.getPaPersonNumber())));
				break;
			default:
				throw new RestException(CommonCode.REQUEST_INVALID.code,
						"Mức trách nhiệm lái phụ không hỗ trợ : " + request.getPaPersonAmount());
			}
		}

		String path = String.format("/v1/%s/partner/car/calculate_premium", username);
		String url = baseUrl + path;

		HttpHeaders headers = new HttpHeaders();
		String unixTime = String.valueOf(System.currentTimeMillis() / 1000L);
		headers.add("Unix-Time", unixTime);
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.add("Authorization",
				generateSHA1HMAC(secretKey, getRawData(HttpMethod.POST, MediaType.APPLICATION_JSON, unixTime, path)));

		try {
			logger.info("IGLOO - Caculate Premium url: {}", url);
			logger.info("IGLOO - Caculate Premium body request: {}", mapper.writeValueAsString(requestDto));
		} catch (JsonProcessingException e) {
			logger.warn("Lỗi khi log json");
			logger.error(e.getMessage(), e);
		}

		preCalculatePremium(requestDto);
		try {
			HttpEntity<Extension> requestEntity = new HttpEntity<>(requestDto, headers);
			response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
					new ParameterizedTypeReference<IglooResponse<Premium>>() {
					}).getBody();
		} catch (HttpClientErrorException e) {
			responseStr = e.getResponseBodyAsString();
			logger.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			responseStr = e.getResponseBodyAsString();
			// Handle HTTP server error
			logger.error("HTTP server error: {}", e.getMessage());
		} catch (ResourceAccessException e) {
			// Handle resource access error
			response = null;
			logger.error("Resource access error: {}", e.getMessage());
		} catch (HttpMessageNotReadableException e) {
			// Handle message not readable error
			response = null;
			logger.error("Message not readable error: {}", e.getMessage());
		} catch (Exception e) {
			response = null;
			// Handle error
			logger.error(e.getMessage(), e);
		}

		if (StringUtils.hasText(responseStr)) {
			try {
				response = mapper.readValue(responseStr, new TypeReference<IglooResponse<Premium>>() {
				});
			} catch (JsonProcessingException e) {
				response = null;
				logger.error(e.getMessage(), e);
			}
		}

		try {
			logger.info("IGLOO - Caculate Premium body response: {}", mapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			logger.warn("Lỗi khi log json");
			logger.error(e.getMessage(), e);
		}

		if (response == null) {
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		}
		
		postCalculatePremium(response);

		switch (Optional.ofNullable(response.getCode()).orElse("")) {
		case "200":
			break;
		default:
			throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Nhà cung cấp trả về kết quả thất bại : " + response.getCode() + ", message : "
							+ response.getMessage());
		}

		try {
			long amount = (long) Double.parseDouble(response.getData().getBase_premium());
			long total = (long) Double.parseDouble(response.getData().getTotal_premium_include_tax());
			long addOnPremium = (long) Double.parseDouble(response.getData().getAdd_on_premium());
			long amountIncludedTax = amount + amount * 10 / 100;
			if (amountIncludedTax + addOnPremium != total) {
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code,
						"Dữ liệu phí của nhà cung cấp không hợp lệ.");
			}
			request.setInsurancePremium(amountIncludedTax);
			request.setPaPersonPremium(addOnPremium);
			return total;
		} catch (RestException e) {
			throw e;
		} catch (Exception e) {
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code,
					"Dữ liệu phí của nhà cung cấp không hợp lệ.");
		}
	}

	public Long calculateMotorTPLPremium(InsuranceQueryRequest request) {
		InsurancePremium insurancePremium = insurancePremiumService
				.findInsurancePremium(request.getInsuranceIssuer(), request.getVehicleType(), request.getPeriod(), null,
						null, false, false, "ACTIVE")
				.orElseThrow(
						() -> new RestException(CommonCode.NOT_FOUND.code, "Không tìm thấy thông tin cấu hình phí."));

		long paPersonPremium = getPaPersonPremium(request.getPaPersonNumber(), request.getPaPersonAmount(),
				request.getPeriod());
		request.setInsurancePremium(insurancePremium.getPremium());
		request.setPaPersonPremium(paPersonPremium);
		return insurancePremium.getPremium() + paPersonPremium;
	}

	/**
	 * Create Policy
	 */
	@Override
	public InsuranceOrderResponse createPolicy(InsuranceQueryRequest queryData, InsuranceOrderRequest requestData,
			Invoice invoice) {
		IglooResponse<CreatePolicyResponse> response = null;
		String responseStr = null;

		Extension extension = new Extension();
		AddOns addOns = new AddOns();
		Options options = new Options();
		addOns.setOptions(options);
		extension.setAdd_ons(addOns);
		extension.setPeriod(getPeriod(queryData.getPeriod()));

		CustomerInfo customerInfo = new CustomerInfo();
		customerInfo.setCustomer_id(queryData.getCustomerId());
		customerInfo.setFull_name(requestData.getCustomerName());
		customerInfo.setPhone_area_code("+84");
		customerInfo.setPhone_number(
				requestData.getPhoneNumber().startsWith("0") ? requestData.getPhoneNumber().substring(1)
						: requestData.getPhoneNumber());
		customerInfo.setEmail(requestData.getEmail());
		customerInfo.setGender(getGenderByCode(requestData.getGender()));
		customerInfo.setDate_of_birth(requestData.getDateOfBirth());
		customerInfo.setOccupation("");
		Address address = new Address();
		address.setAddressLine(requestData.getAddress());
		customerInfo.setAddress(address);

		Insured insured = new Insured();
		insured.setChassis_number(requestData.getChassisNumber());
		insured.setEngine_number(requestData.getEngineNumber());
		insured.setPlate_number(requestData.getPlateNumber());

		CreatePolicyRequest requestDto = new CreatePolicyRequest();

		switch (queryData.getInsuranceProduct()) {
		case INSURANCE_CAR:
			insured.setBrand(requestData.getBrand());
			insured.setModel(requestData.getModel());
			insured.setOrigin(getOrigin(requestData.getOrigin()));
			extension.setSeats_number(queryData.getSeatsNumber());
			extension.setTonnage(queryData.getTonnage());
			extension.setVehicle_type(getVehicleType(queryData.getVehicleType()));
			requestDto.setProduct_type("Car-TPL");
			requestDto.setProduct_key("BSH-TPL-Car");
			requestDto.setPlan_key("BSH-TPL-Car-Yearly");
			break;
		case INSURANCE_MOTOR:
			requestDto.setProduct_type("Motor-TPL");
			requestDto.setProduct_key("BSH-TPL-Motor");
			requestDto.setPlan_key("BSH-TPL-Motor-Yearly");
			extension.setVehicle_type(getMotorVehicleType(queryData.getVehicleType()));

			requestData.setBrand(null);
			requestData.setModel(null);
			requestData.setOrigin(null);
			break;
		default:
			throw new FailedResultRestException(CommonCode.REQUEST_INVALID.code,
					"Sản phẩm không được ncc hỗ trợ : " + queryData.getInsuranceProduct());
		}

		if (queryData.getPaPersonNumber() > 0) {
			addOns.setEnabled(true);
		}
		options.setPa_person_num(String.valueOf(queryData.getPaPersonNumber()));

		requestDto.setPartner_order_id(invoice.getId());
		requestDto.setCoverage_period(getPeriod(queryData.getPeriod()));
		try {
			requestDto.setPolicy_start_date(formatter.format(defaultFormatter.parse(queryData.getPolicyStartDate())));
		} catch (Exception e) {
			throw new FailedResultRestException(CommonCode.REQUEST_INVALID.code, "policyStartDate không hợp lệ");
		}
		requestDto.setPartner_order_time(dateTimeFormatter.format(invoice.getCreateDate()));
		requestDto.setCustomer_info(customerInfo);
		requestDto.setInsured(insured);
		requestDto.setExtension(extension);

		String path = String.format("/v1/%s/partner/policies", username);
		String url = baseUrl + path;

		HttpHeaders headers = new HttpHeaders();
		String unixTime = String.valueOf(System.currentTimeMillis() / 1000L);
		headers.add("Unix-Time", unixTime);
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.add("Authorization",
				generateSHA1HMAC(secretKey, getRawData(HttpMethod.POST, MediaType.APPLICATION_JSON, unixTime, path)));

		try {
			logger.info("IGLOO - Create Policy url: {}", url);
			logger.info("IGLOO - Create Policy body request: {}", mapper.writeValueAsString(requestDto));
		} catch (JsonProcessingException e) {
			logger.warn("Lỗi khi log json");
			logger.error(e.getMessage(), e);
		}

		preCreatePolicy(requestDto, invoice);

		try {
			HttpEntity<CreatePolicyRequest> requestEntity = new HttpEntity<>(requestDto, headers);
			response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
					new ParameterizedTypeReference<IglooResponse<CreatePolicyResponse>>() {
					}).getBody();
			logger.info("Igloo calculate premium response : {}", response);
		} catch (HttpClientErrorException e) {
			responseStr = e.getResponseBodyAsString();
			logger.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			responseStr = e.getResponseBodyAsString();
			// Handle HTTP server error
			logger.error("HTTP server error: {}", e.getMessage());
		} catch (ResourceAccessException e) {
			// Handle resource access error
			response = null;
			logger.error("Resource access error: {}", e.getMessage());
		} catch (HttpMessageNotReadableException e) {
			// Handle message not readable error
			response = null;
			logger.error("Message not readable error: {}", e.getMessage());
		} catch (Exception e) {
			response = null;
			// Handle error
			logger.error(e.getMessage(), e);
		}

		postCreatePolicy(requestDto, invoice, response);

		if (StringUtils.hasText(responseStr)) {
			try {
				response = mapper.readValue(responseStr, new TypeReference<IglooResponse<CreatePolicyResponse>>() {
				});
			} catch (JsonProcessingException e) {
				response = null;
				logger.error(e.getMessage(), e);
			}
		}

		try {
			logger.info("IGLOO - Create Policy body response: {}", mapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			logger.warn("Lỗi khi log json");
			logger.error(e.getMessage(), e);
		}

		if (response == null) {
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		}

		switch (Optional.ofNullable(response.getCode()).orElse("")) {
		case "200":
			break;
		case "400000":
			throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Nhà cung cấp trả về kết quả thất bại : " + response.getCode() + ", message : "
							+ response.getMessage());
		default:
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code,
					"Nhà cung cấp trả về kết quả chưa xác định : " + response.getCode() + ", message : "
							+ response.getMessage());
		}

		return new InsuranceOrderResponse(response.getData().getPolicy_id(), getPolicyData(invoice));
	}

	/**
	 * Inquiry
	 */
	@Override
	public List<VO> getPolicyData(Invoice invoice) {
		IglooResponse<GetPolicyResponse> response = null;
		String responseStr = null;

		String path = String.format("/v1/%s/partner/policy", username);
		String url = baseUrl + path + String.format("?partner_order_id=%s", invoice.getId());

		HttpHeaders headers = new HttpHeaders();
		String unixTime = String.valueOf(System.currentTimeMillis() / 1000L);
		headers.add("Unix-Time", unixTime);
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.add("Authorization",
				generateSHA1HMAC(secretKey, getRawData(HttpMethod.GET, MediaType.APPLICATION_JSON, unixTime, path)));

		logger.info("IGLOO - Get Policy url: {}", url);

		waitingProviderProcess(invoice);

		try {
			response = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers),
					new ParameterizedTypeReference<IglooResponse<GetPolicyResponse>>() {
					}).getBody();
		} catch (HttpClientErrorException e) {
			responseStr = e.getResponseBodyAsString();
			logger.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			responseStr = e.getResponseBodyAsString();
			// Handle HTTP server error
			logger.error("HTTP server error: {}", e.getMessage());
		} catch (ResourceAccessException e) {
			// Handle resource access error
			response = null;
			logger.error("Resource access error: {}", e.getMessage());
		} catch (HttpMessageNotReadableException e) {
			// Handle message not readable error
			response = null;
			logger.error("Message not readable error: {}", e.getMessage());
		} catch (Exception e) {
			response = null;
			// Handle error
			logger.error(e.getMessage(), e);
		}

		postInquiryPolicy(response, invoice);

		if (StringUtils.hasText(responseStr)) {
			try {
				response = mapper.readValue(responseStr, new TypeReference<IglooResponse<GetPolicyResponse>>() {
				});
			} catch (JsonProcessingException e) {
				response = null;
				logger.error(e.getMessage(), e);
			}
		}

		try {
			logger.info("IGLOO - Get Policy body response: {}", mapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			logger.warn("Lỗi khi log json");
			logger.error(e.getMessage(), e);
		}

		if (response == null) {
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		}

		switch (Optional.ofNullable(response.getCode()).orElse("")) {
		case "200":
			break;
		case "404001":
			throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY.code,
					"Nhà cung cấp trả về kết quả thất bại : " + response.getCode() + ", message : "
							+ response.getMessage());
		default:
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code,
					"Nhà cung cấp trả về kết quả chưa xác định : " + response.getCode() + ", message : "
							+ response.getMessage());
		}

		switch (response.getData().getStatus()) {
		case "Policy Issued":
		case "Policy Expire":
		case "Policy Ended":
			break;
		case "PolicyCreate":
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code,
					"Nhà cung cấp đang phát hành bảo hiểm, hãy thử lại sau.");
		case "UnderWriting Rejected":
			throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Nhà cung cấp phát hành bảo hiểm thất bại : " + response.getData().getStatus());
		default:
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code,
					"Nhà cung cấp trả về trạng thái bảo hiểm chưa xác định : " + response.getData().getStatus());
		}

		if (new Double(response.getData().getPremium()).longValue() != invoice.getAmount()) {
			throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID.code, "Số tiền không khớp : PolicyPremium["
					+ response.getData().getPremium() + "], InvoiceAmount[" + invoice.getAmount() + "]");
		}

		List<VO> vos = new ArrayList<VO>();

		vos.add(new VO("Ngày kết thúc", null, "END_AT"));
		vos.add(new VO("Ngày hết hạn", defaultFormatter.format(new Date(response.getData().getExpire_at())),
				"EXPIRE_AT"));
		vos.add(new VO("Ngày kích hoạt", defaultFormatter.format(new Date(response.getData().getIssued_at())),
				"ISSUED_AT"));
		vos.add(new VO("Ngày bắt đầu", defaultFormatter.format(new Date(response.getData().getStart_at())),
				"START_AT"));
		vos.add(new VO("Phí", response.getData().getPremium(), "PREMIUM"));
		vos.add(new VO("Url bảo hiểm", response.getData().getCoi_url(), "CONTRACT_URL"));
		vos.add(new VO("Số bảo hiểm", response.getData().getCoi_no(), "POLICY_NO"));

		return vos;
	}

	private void waitingProviderProcess(Invoice invoice) {
		Date now = new Date();
		long time = now.getTime() - invoice.getUpdateDate().getTime();
		if (time < processPeriod) {
			try {
				Thread.sleep(processPeriod - time);
			} catch (InterruptedException e) {
				logger.error(e.getMessage(), e);
			}
		}
	}

	private long getPaPersonPremium(int paPersonNumber, long paPersonAmount, String period) {
		switch (paPersonNumber) {
		case 0:
			return 0l;
		case 1:
			switch (new Long(paPersonAmount).intValue()) {
			case 10000000:
				switch (period) {
				case "1":
					return paPersonMotorPremium;
				case "2":
					return paPersonMotorPremium * 2;
				default:
					throw new RestException(CommonCode.REQUEST_INVALID.code,
							"period không hợp lệ cho tính phí người ngồi trên xe : " + period);
				}
			default:
				throw new RestException(CommonCode.REQUEST_INVALID.code,
						"paPersonAmount không hợp lệ : " + paPersonAmount);
			}
		default:
			throw new RestException(CommonCode.REQUEST_INVALID.code, "paPersonNumber không hợp lệ : " + paPersonNumber);
		}
	}

	private String getPeriod(String key) {
		return Optional.ofNullable(periodProps.get(key))
				.orElseThrow(() -> new RestException(CommonCode.REQUEST_INVALID.code, "Period không hợp lệ."))
				.toString();
	}

	private String getOrigin(String key) {
		return Optional.ofNullable(originTypeProps.get(key))
				.orElseThrow(() -> new RestException(CommonCode.REQUEST_INVALID.code, "Origin không hợp lệ."))
				.toString();
	}

	private String getVehicleType(String key) {
		return Optional.ofNullable(vehicleTypeProps.get(key)).orElseThrow(
				() -> new RestException(CommonCode.REQUEST_INVALID.code, "Vehicle type không được hỗ trợ : " + key))
				.toString();
	}

	private String getMotorVehicleType(String key) {
		return Optional.ofNullable(motorVehicleTypeProps.get(key)).orElseThrow(
				() -> new RestException(CommonCode.REQUEST_INVALID.code, "Vehicle type không được hỗ trợ : " + key))
				.toString();
	}

	private String getGenderByCode(String code) {
		switch (Optional.ofNullable(code).orElse("3")) {
		case "1":
			return "Nam";
		case "2":
			return "Nữ";
		default:
			return "Ẩn";
		}
	}

	private String getRawData(HttpMethod method, MediaType contentType, String unixTime, String path) {
		return String.format("%s\n%s\n%s\n%s", method.name(), contentType.toString(), unixTime, path);
	}

	private String generateSHA1HMAC(String key, String data) {
		try {
			Mac hmacSHA1 = Mac.getInstance("HmacSHA1");
			SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA1");
			hmacSHA1.init(secretKey);
			hmacSHA1.update(data.getBytes(StandardCharsets.UTF_8));

			byte[] hmacBytes = hmacSHA1.doFinal();
			return Base64.getEncoder().encodeToString(hmacBytes);
		} catch (Exception e) {
			return null;
		}
	}

	protected void preCalculatePremium(Extension requestDto) {

	}

	protected void postCalculatePremium(IglooResponse<Premium> response) {

	}

	// For testing
	protected void preCreatePolicy(CreatePolicyRequest requestDto, Invoice invoice) {

	}

	protected void postCreatePolicy(CreatePolicyRequest requestDto, Invoice invoice,
			IglooResponse<CreatePolicyResponse> response) {

	}

	protected void postInquiryPolicy(IglooResponse<GetPolicyResponse> response, Invoice invoice) {

	}

}
