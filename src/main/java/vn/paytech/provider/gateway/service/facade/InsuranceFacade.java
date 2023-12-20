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
import vn.paytech.provider.gateway.io.insurance.InsuranceQueryRequest;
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

	public OrderVO calculatePremium(InsuranceQueryRequest queryData, String channel) throws Exception {
		Set<ConstraintViolation<InsuranceQueryRequest>> violations = validator.validate(queryData,
				CalculatePremium.class);
		if (!violations.isEmpty()) {
			String msg = violations.stream().map(ConstraintViolation<InsuranceQueryRequest>::getMessage)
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
			policyStartDate = formatter.parse(queryData.getPolicyStartDate());
		} catch (Exception e) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "policyStartDate không hợp lệ");
		}

		if (policyStartDate.before(cal.getTime())) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "policyStartDate không hợp lệ");
		}

		InsuranceConnect insuranceConnect = applicationContext
				.getBean(queryData.getInsuranceIssuer().getConnectClazz());
		Order order = new Order();
		order.setChannel(channel);
		order.setRefId(queryData.getRequestId());
		order.setServiceProvider(queryData.getServiceProvider());
		order.setServiceCode(queryData.getServiceCode());
		order.setCustomerId(queryData.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setProviderCode(JConstants.INSURANCE);
		long amount = insuranceConnect.calculatePremium(queryData);
		order.setAmount(amount);
		order.setStatus(OrderStatus.CREATED.name());

		Date date = new Date();
		order.setCreateDate(date);
		order.setUpdateDate(date);

		order.setData(mapper.writeValueAsString(queryData));

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				orderCommander.doPersistOrder(order)
		);
		// @formatter:on
		return getVO(order, queryData);
	}

	public OrderVO createPolicy(String requestId, String channel, String orderId, InsuranceOrderRequest requestData)
			throws Exception {
		Order order = orderService
				.findByIdAndChannel(
						Optional.ofNullable(orderId).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "requestId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		if (OrderStatus.valueOf(order.getStatus()) != OrderStatus.CREATED) {
			throw new RestException(OrderCode.ORDER_STATUS_INVALID.code, "Đơn hàng đang xử lý, không thể tạo thêm.");
		}

		Set<ConstraintViolation<InsuranceOrderRequest>> violations = validator.validate(requestData,
				InsuranceProduct.valueOf(order.getServiceCode()).getValidationGroupClazz());

		if (!violations.isEmpty()) {
			String msg = violations.stream().map(ConstraintViolation<InsuranceOrderRequest>::getMessage)
					.collect(Collectors.joining(", "));
			throw new RestException(CommonCode.REQUEST_INVALID.code, msg);
		}

		if (InsuranceProduct.valueOf(order.getServiceCode()) == InsuranceProduct.INSURANCE_CAR
				&& !StringUtils.hasText(requestData.getPlateNumber())
				&& (!StringUtils.hasText(requestData.getChassisNumber())
						|| !StringUtils.hasText(requestData.getChassisNumber()))) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Vui lòng nhập đầy đủ thông tin xe.");
		}

		InsuranceQueryRequest queryData = mapper.readValue(order.getData(), InsuranceQueryRequest.class);

		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);

		if (formatter.parse(queryData.getPolicyStartDate()).before(cal.getTime())) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Đơn hàng đã hết hạn.");
		}

		InsuranceConnect insuranceConnect = applicationContext
				.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());

		order.setPayerName(requestData.getCustomerName());
		order.setPayerAddress(requestData.getAddress());
		order.setPayerPhone(requestData.getPhoneNumber());
		order.setPayerEmail(requestData.getEmail());

		Date date = new Date();
		Invoice invoice = new Invoice();
		invoice.setRefId(requestId);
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
		invoice.setData(mapper.writeValueAsString(requestData));

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				invoiceCommander.doPersistInvoice(invoice),
				orderCommander.doUpdateOrderStatus(order, OrderStatus.PENDING),
				orderCommander.doPersistOrder(order)
		);
		// @formatter:on

		InsuranceOrderResponse response = null;

		try {
			response = insuranceConnect.createPolicy(queryData, requestData, invoice);
		} catch (FailedResultRestException e) {
			// @formatter:off
			transactionalExecutorService.transactionalExecute(
					orderCommander.doUpdateOrderStatus(order, OrderStatus.CREATED),
					invoiceCommander.doUpdateInvoiceStatus(invoice, InvoiceStatus.FAILED)
			);
			// @formatter:on
			throw e;
		}

		invoice.setBillId(response.getRefId());
		invoice.setStatus(InvoiceStatus.APPROVED.name());

		// @formatter:off
		transactionalExecutorService.transactionalExecute(
				invoiceCommander.doPersistInvoice(invoice),
				orderCommander.doUpdateOrderStatus(order, OrderStatus.APPROVED)
		);
		// @formatter:on

		OrderVO orderVO = getVO(order, queryData);
		orderVO.getBillData().get(0).addAll(response.getData());
		orderVO.setRefId(invoice.getId());
		orderVO.setStatus(invoice.getStatus());
		return orderVO;
	}

	public OrderVO inquiry(String orderId, String requestId, String channel) throws Exception {
		Order order = orderService
				.findByIdAndChannel(
						Optional.ofNullable(orderId).orElseThrow(
								() -> new RestException(CommonCode.REQUEST_INVALID.code, "orderId không hợp lệ.")),
						channel)
				.orElseThrow(() -> new RestException(OrderCode.ORDER_NOT_FOUND));

		InsuranceConnect insuranceConnect = null;
		List<VO> policyData = new ArrayList<VO>();

		Invoice invoice = invoiceService.findInvoice(order.getId(), requestId, channel).orElseThrow(
				() -> new RestException(OrderCode.BILL_NOT_FOUND.code, "Không tìm thấy hóa đơn sang nhà cung cấp."));

		switch (InvoiceStatus.valueOf(invoice.getStatus())) {
		case PENDING:
			insuranceConnect = applicationContext
					.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());
			try {
				policyData = insuranceConnect.getPolicyData(invoice);
				// @formatter:off
				transactionalExecutorService.transactionalExecute(
						orderCommander.doUpdateOrderStatus(order, OrderStatus.APPROVED),
						invoiceCommander.doUpdateInvoiceStatus(invoice, InvoiceStatus.APPROVED)
				);
				// @formatter:on
			} catch (FailedResultRestException e) {
				logger.info("Nhà cung cấp trả về kết quả thất bại, invoice -> FAILED");
				logger.error(e.getMessage());
				// @formatter:off
				transactionalExecutorService.transactionalExecute(
						orderCommander.doUpdateOrderStatus(order, OrderStatus.CREATED),
						invoiceCommander.doUpdateInvoiceStatus(invoice, InvoiceStatus.FAILED)
				);
				// @formatter:on
			} catch (Exception e) {
				logger.error(e.getMessage());
				throw e;
			}
			break;
		case APPROVED:
			insuranceConnect = applicationContext
					.getBean(InsuranceIssuer.valueOf(order.getServiceProvider()).getConnectClazz());
			policyData = insuranceConnect.getPolicyData(invoice);
			break;
		default:
			break;
		}

		OrderVO response = getVO(order, mapper.readValue(order.getData(), InsuranceQueryRequest.class));
		response.getBillData().get(0).addAll(policyData);
		response.setRefId(invoice.getId());
		response.setStatus(invoice.getStatus());
		return response;
	}

	public OrderVO getVO(Order order, InsuranceQueryRequest queryData) {
		OrderVO response = new OrderVO();
		BeanUtils.copyProperties(order, response, "refId");

		List<List<VO>> list = new ArrayList<List<VO>>();
		List<VO> data = new ArrayList<VO>();
		list.add(data);

		addVOData(data, "Tổng phí bảo hiểm và lái phụ", order.getAmount(), "TOTAL_AMOUNT");
		addVOData(data, "Phí bảo hiểm", queryData.getInsurancePremium(), "AMOUNT");
		addVOData(data, "Phí lái phụ", queryData.getPaPersonPremium(), "AMOUNT_EXTRA");
		addVOData(data, "Ngày hết hạn thanh toán", queryData.getPolicyStartDate(), "EXPRICE_DATE");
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
