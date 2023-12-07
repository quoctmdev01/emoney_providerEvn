package vn.paytech.provider.gateway.service.facade;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;
import vn.paytech.provider.gateway.common.JConstants.InsuranceProduct;
import vn.paytech.provider.gateway.common.JConstants.InvoiceStatus;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.exception.result.FailedResultRestException;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderRequest;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CalculatePremium;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.TransactionalExecutorService;
import vn.paytech.provider.gateway.service.commander.InvoiceCommander;
import vn.paytech.provider.gateway.service.commander.OrderCommander;
import vn.paytech.provider.gateway.service.connect.InsuranceConnect;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.VO;

@Service
public class InsuranceFacade {

	private static final Logger logger = LoggerFactory.getLogger(InsuranceFacade.class);

	@Autowired
	private ApplicationContext applicationContext;

	@Autowired
	private OrderService orderService;

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private TransactionalExecutorService transactionalExecutorService;

	@Autowired
	private OrderCommander orderCommander;

	@Autowired
	private InvoiceCommander invoiceCommander;

	@Autowired
	private Validator validator;

	@Autowired
	private ObjectMapper mapper;

	private DateFormat formatter;

	@PostConstruct
	private void init() {
		this.formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	}

	public OrderVO calculatePremium(InsuranceOrderRequest request, String requestId, String channel) throws Exception {
		request.setRequestId(requestId);
		Set<ConstraintViolation<InsuranceOrderRequest>> violations = validator.validate(request,
				CalculatePremium.class);
		if (!violations.isEmpty()) {
			String msg = violations.stream().map(ConstraintViolation<InsuranceOrderRequest>::getMessage)
					.collect(Collectors.joining(", "));
			throw new RestException(CommonCode.REQUEST_INVALID.code, msg);
		}

		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);

		Date policyStartDate = null;

		try {
			policyStartDate = formatter.parse(request.getPolicyStartDate());
		} catch (Exception e) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "policyStartDate không hợp lệ");
		}

		if (policyStartDate.before(cal.getTime())) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "policyStartDate không hợp lệ");
		}

		InsuranceConnect insuranceConnect = applicationContext.getBean(request.getInsuranceIssuer().getConnectClazz());
		Order order = new Order();
		order.setChannel(channel);
		order.setRefId(request.getRequestId());
		order.setServiceProvider(request.getServiceProvider());
		order.setServiceCode(request.getServiceCode());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setProviderCode(JConstants.INSURANCE);
		long amount = insuranceConnect.calculatePremium(request);
		order.setAmount(amount);
		order.setStatus(OrderStatus.CREATED.name());

		Date date = new Date();
		order.setCreateDate(date);
		order.setUpdateDate(date);

		InsuranceOrderRequest orderRequest = new InsuranceOrderRequest();
		BeanUtils.copyProperties(request, orderRequest, "customerName", "address", "phoneNumber", "email",
				"chassisNumber", "engineNumber", "plateNumber", "origin", "brand", "model", "invoiceId");

		order.setData(mapper.writeValueAsString(orderRequest));

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				orderCommander.doPersistOrder(order)
		);
		// @formatter:on
		return getVO(order, orderRequest);
	}

	public OrderVO createPolicy(InsuranceOrderRequest request, String channel) throws Exception {
		Order order = orderService
				.findByRefIdAndChannel(
						Optional.ofNullable(request.getRequestId()).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "requestId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		if (OrderStatus.valueOf(order.getStatus()) != OrderStatus.CREATED) {
			throw new RestException(OrderCode.ORDER_STATUS_INVALID.code, "Đơn hàng đang xử lý, không thể tạo thêm.");
		}

		Set<ConstraintViolation<InsuranceOrderRequest>> violations = validator.validate(request,
				InsuranceProduct.valueOf(order.getServiceCode()).getValidationGroupClazz());
		if (!violations.isEmpty()) {
			String msg = violations.stream().map(ConstraintViolation<InsuranceOrderRequest>::getMessage)
					.collect(Collectors.joining(", "));
			throw new RestException(CommonCode.REQUEST_INVALID.code, msg);
		}

		if (InsuranceProduct.valueOf(order.getServiceCode()) == InsuranceProduct.INSURANCE_CAR
				&& !StringUtils.hasText(request.getPlateNumber()) && (!StringUtils.hasText(request.getChassisNumber())
						|| !StringUtils.hasText(request.getChassisNumber()))) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Vui lòng nhập đầy đủ thông tin xe.");
		}

		InsuranceOrderRequest orderRequest = mapper.readValue(order.getData(), InsuranceOrderRequest.class);

		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);

		if (formatter.parse(orderRequest.getPolicyStartDate()).before(cal.getTime())) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Đơn hàng đã hết hạn.");
		}

		request.setCustomerId(order.getCustomerId());
		request.setServiceProvider(order.getServiceProvider());
		request.setServiceCode(order.getServiceCode());
		request.setPeriod(orderRequest.getPeriod());
		request.setPolicyStartDate(orderRequest.getPolicyStartDate());
		request.setSeatsNumber(orderRequest.getSeatsNumber());
		request.setTonnage(orderRequest.getTonnage());
		request.setPaPersonNumber(orderRequest.getPaPersonNumber());
		request.setPaPersonAmount(orderRequest.getPaPersonAmount());
		request.setVehicleType(orderRequest.getVehicleType());
		request.setInsurancePremium(orderRequest.getInsurancePremium());
		request.setPaPersonPremium(orderRequest.getPaPersonPremium());

		InsuranceConnect insuranceConnect = applicationContext
				.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());

		order.setPayerName(request.getCustomerName());
		order.setPayerAddress(request.getAddress());
		order.setPayerPhone(request.getPhoneNumber());
		order.setPayerEmail(request.getEmail());
		order.setData(mapper.writeValueAsString(request));

		Date date = new Date();
		Invoice invoice = new Invoice();
		invoice.setProvider(insuranceConnect.getProvider());
		invoice.setAmount(order.getAmount());
		invoice.setCustomerId(order.getCustomerId());
		invoice.setPayerId(order.getPayerId());
		invoice.setPayerName(order.getPayerName());
		invoice.setPayerAddress(order.getPayerAddress());
		invoice.setOrderId(order.getId());
		invoice.setChannel(order.getChannel());
		invoice.setType(order.getType());
		invoice.setCreateDate(date);
		invoice.setUpdateDate(date);
		invoice.setStatus(InvoiceStatus.PENDING.name());

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				orderCommander.doPersistOrder(order),
				invoiceCommander.doPersistInvoice(invoice),
				orderCommander.doUpdateOrderStatus(order, OrderStatus.PENDING)
		);
		// @formatter:on

		InsuranceOrderResponse response = null;

		try {
			response = insuranceConnect.createPolicy(request, invoice);
		} catch (FailedResultRestException e) {
			// @formatter:off
			transactionalExecutorService.transactionalExecute(
					orderCommander.doUpdateOrderStatus(order, OrderStatus.FAILED),
					invoiceCommander.doUpdateInvoiceStatus(invoice, InvoiceStatus.FAILED)
			);
			// @formatter:on
			throw e;
		}

		invoice.setRefId(response.getRefId());
		invoice.setStatus(InvoiceStatus.APPROVED.name());

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				invoiceCommander.doPersistInvoice(invoice),
				orderCommander.doUpdateOrderStatus(order, OrderStatus.APPROVED)
		);
		// @formatter:on

		OrderVO orderVO = getVO(order, orderRequest);
		try {
			orderVO.getBillData().get(0).addAll(response.getData());
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		}
		return orderVO;
	}

	public OrderVO inquiry(String requestId, String channel) throws Exception {
		Order order = orderService
				.findByRefIdAndChannel(
						Optional.ofNullable(requestId).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "requestId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		List<VO> policyData = new ArrayList<VO>();
		List<Invoice> invoices = null;
		InsuranceConnect insuranceConnect = null;

		switch (OrderStatus.valueOf(order.getStatus())) {
		case PENDING:
			insuranceConnect = applicationContext
					.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());
			invoices = invoiceService.findByOrderId(order.getId());
			if (invoices.size() != 1) {
				throw new RestException(OrderCode.BILL_NOT_FOUND.code, "Không tìm thấy hóa đơn sang nhà cung cấp.");
			}

			try {
				policyData = insuranceConnect.getPolicyData(invoices.get(0));
				// @formatter:off
				transactionalExecutorService.transactionalExecute(
						orderCommander.doUpdateOrderStatus(order, OrderStatus.APPROVED),
						invoiceCommander.doUpdateInvoiceStatus(invoices.get(0), InvoiceStatus.APPROVED)
				);
				// @formatter:on
			} catch (FailedResultRestException e) {
				logger.info("Nhà cung cấp trả về kết quả thất bại, order -> FAILED");
				logger.error(e.getMessage());
				// @formatter:off
				transactionalExecutorService.transactionalExecute(
						orderCommander.doUpdateOrderStatus(order, OrderStatus.FAILED),
						invoiceCommander.doUpdateInvoiceStatus(invoices.get(0), InvoiceStatus.FAILED)
				);
				// @formatter:on
			} catch (Exception e) {
				logger.error(e.getMessage());
				order.setStatus(OrderStatus.PENDING.name());
			}
			break;
		case APPROVED:
			insuranceConnect = applicationContext
					.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());
			invoices = invoiceService.findByOrderId(order.getId());
			if (invoices.size() != 1) {
				throw new RestException(OrderCode.BILL_NOT_FOUND.code, "Không tìm thấy hóa đơn sang nhà cung cấp.");
			}
			policyData = insuranceConnect.getPolicyData(invoices.get(0));
			break;
		default:
			break;
		}

		OrderVO response = getVO(order, mapper.readValue(order.getData(), InsuranceOrderRequest.class));
		response.getBillData().get(0).addAll(policyData);
		return response;
	}

	public OrderVO getVO(Order order, InsuranceOrderRequest request) {
		OrderVO response = new OrderVO();
		BeanUtils.copyProperties(order, response);

		List<List<VO>> list = new ArrayList<List<VO>>();
		List<VO> data = new ArrayList<VO>();
		list.add(data);

//		addVOData(data, "Mã khách hàng", request.getCustomerId(), "CUSTOMER_ID");
//		addVOData(data, "Nhà cung cấp", request.getServiceProvider(), "SERVICE_PROVIDER");
//		addVOData(data, "Sản phẩm", request.getServiceCode(), "SERVICE_CODE");
//		addVOData(data, "Thời hạn", request.getPeriod(), "PERIOD");
//		if (request.getInsuranceProduct() == InsuranceProduct.INSURANCE_CAR) {
//			addVOData(data, "Số ghế xe", String.valueOf(request.getSeatsNumber()), "SEATS_NUMBER");
//			addVOData(data, "Trọng tải", String.valueOf(request.getTonnage()), "TONNAGE");
//			addVOData(data, "Xuất xứ xe", request.getOrigin(), "ORIGIN");
//			addVOData(data, "Hãng xe", request.getBrand(), "BRAND");
//			addVOData(data, "Mẫu xe", request.getModel(), "MODEL");
//		}
//		addVOData(data, "Loại xe", request.getVehicleType(), "VEHICLE_TYPE");
//		addVOData(data, "Tên khách hàng", request.getCustomerName(), "CUSTOMER_NAME");
//		addVOData(data, "Địa chỉ", request.getVehicleType(), "ADDRESS");
//		addVOData(data, "Số điện thoại", request.getPhoneNumber(), "PHONE_NUMBER");
//		addVOData(data, "Email", request.getEmail(), "EMAIL");
//		addVOData(data, "Số khung", request.getChassisNumber(), "CHASSIS_NUMBER");
//		addVOData(data, "Số máy", request.getEngineNumber(), "ENGINE_NUMBER");
//		addVOData(data, "Biển số xe", request.getPlateNumber(), "PLATE_NUMBER");

		addVOData(data, "Tổng phí bảo hiểm và lái phụ", order.getAmount(), "TOTAL_AMOUNT");
		addVOData(data, "Phí bảo hiểm", request.getInsurancePremium(), "AMOUNT");
		addVOData(data, "Phí lái phụ", request.getPaPersonPremium(), "AMOUNT_EXTRA");
		addVOData(data, "Ngày hết hạn thanh toán", request.getPolicyStartDate(), "EXPRICE_DATE");
		addVOData(data, "Phí thu hộ", 0, "FEE");
		addVOData(data, "Loại hóa đơn", "--", "MaLoaiHD");

		response.setBillData(list);
		return response;
	}

	private void addVOData(List<VO> list, String key, Number value, String type) {
		addVOData(list, key, String.valueOf(value), type);
	}

	private void addVOData(List<VO> list, String key, String value, String type) {
		if (StringUtils.hasText(value)) {
			list.add(new VO(key, value, type));
		}
	}

}
