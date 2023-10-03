package vn.paytech.provider.gateway.service.facade;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CalculatePremium;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.TransactionalExecutorService;
import vn.paytech.provider.gateway.service.commander.InvoiceCommander;
import vn.paytech.provider.gateway.service.commander.OrderCommander;
import vn.paytech.provider.gateway.service.connect.InsuranceConnect;
import vn.paytech.provider.gateway.vo.OrderVO;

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

		order.setData(mapper.writeValueAsString(request));

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				orderCommander.doPersistOrder(order)
		);
		// @formatter:on

		return getVO(order);
	}

	public OrderVO createPolicy(InsuranceOrderRequest request, String channel) throws Exception {
		Order order = orderService
				.findByRefIdAndChannel(
						Optional.ofNullable(request.getRequestId()).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "requestId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		if (OrderStatus.valueOf(order.getStatus()) != OrderStatus.CREATED) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Đơn hàng đang xử lý, không thể tạo thêm.");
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
		request.setCustomerId(order.getCustomerId());
		request.setServiceProvider(order.getServiceProvider());
		request.setServiceCode(order.getServiceCode());
		request.setPolicyStartDate(orderRequest.getPolicyStartDate());
		request.setPeriod(orderRequest.getPeriod());
		request.setSeatsNumber(orderRequest.getSeatsNumber());
		request.setTonnage(orderRequest.getTonnage());
		request.setVehicleType(orderRequest.getVehicleType());

		InsuranceConnect insuranceConnect = applicationContext
				.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());

		order.setPayerName(request.getCustomerName());
		order.setPayerAddress(request.getAddress());
		order.setPayerPhone(request.getPhoneNumber());
		order.setPayerEmail(request.getEmail());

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

		request.setInvoiceId(invoice.getId());

		String policyId = null;

		try {
			policyId = insuranceConnect.createPolicy(request);
		} catch (FailedResultRestException e) {
			// @formatter:off
			transactionalExecutorService.transactionalExecute(
					orderCommander.doUpdateOrderStatus(order, OrderStatus.FAILED),
					invoiceCommander.doUpdateInvoiceStatus(invoice, InvoiceStatus.FAILED)
			);
			// @formatter:on
			throw e;
		}

		if (!StringUtils.hasText(policyId)) {
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR);
		}

		invoice.setRefId(policyId);
		invoice.setStatus(InvoiceStatus.APPROVED.name());

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				invoiceCommander.doPersistInvoice(invoice),
				orderCommander.doUpdateOrderStatus(order, OrderStatus.APPROVED)
		);
		// @formatter:on

		OrderVO response = getVO(order);
		logger.info("Đang lấy policy data Invoice[{}]", invoice.getId());
		response.setBillData(insuranceConnect.getPolicyData(invoice));
		return response;
	}

	public OrderVO inquiry(String requestId, String channel) {
		Order order = orderService
				.findByRefIdAndChannel(
						Optional.ofNullable(requestId).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "requestId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		OrderVO response = getVO(order);

		if (OrderStatus.valueOf(order.getStatus()) == OrderStatus.APPROVED) {
			List<Invoice> invoices = invoiceService.findByOrderId(order.getId());
			if (invoices.size() != 1) {
				throw new RestException("Không tìm thấy hóa đơn sang nhà cung cấp.");
			}
			InsuranceConnect insuranceConnect = applicationContext
					.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());
			response.setBillData(insuranceConnect.getPolicyData(invoices.get(0)));
		}
		return response;
	}

	public OrderVO getVO(Order order) {
		OrderVO response = new OrderVO();
		BeanUtils.copyProperties(order, response);
		return response;
	}

}
