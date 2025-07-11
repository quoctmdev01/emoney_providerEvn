package vn.paytech.provider.gateway.controller;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.client.ProviderServiceClient;
import vn.paytech.provider.gateway.common.JCode.InvoiceCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.OrderCode;
import vn.paytech.provider.gateway.common.JCode.OrderType;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JCode.TraceCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.FormatType;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.entity.Trace;
import vn.paytech.provider.gateway.exception.NotFoundOrderException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.ApproveOrderRequest;
import vn.paytech.provider.gateway.io.EvnPayResponse;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.EvnRevertRequest;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.io.OrderBatchRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.io.Rest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.OrderService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.transaction.CoreInvoice;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.EvncpcUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.ServiceVO;


@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API)
@Slf4j
public class EvnController extends BaseController {
	
	@Value("${evncpc.timeInquiry}")
	private int timeInquiry; 
	
	private final OrderService orderService;
	private final InvoiceService invoiceService;
	private final ProviderServiceClient providerServiceClient;
	private final ProviderService providerService;
	
	public EvnController(OrderService orderService, InvoiceService invoiceService, ProviderServiceClient providerServiceClient, ProviderService providerService) {
		this.orderService = orderService;
		this.invoiceService = invoiceService;
		this.providerServiceClient = providerServiceClient;
		this.providerService = providerService;
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = "/test", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity test(
			
			) throws RestException, Exception {
		
		// validate requestId, mappingId, transactionId
		restTemplate.exchange("https://872618a92c990b02d7e90ea24438fff4.m.pipedream.net", HttpMethod.POST, null, Object.class);

		return response("test");
	}
		
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBill(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBill: " + request);
		super.validateRequest(request);
		boolean kyXaNhat = true;
		
		request.setKyXaNhat(kyXaNhat);
		
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.EVN);
		request.setChannel(channel);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.EVN);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		orderVO.setKyXaNhat(kyXaNhat);
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V2 + URI.EVN + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.EVN);
		request.setChannel(channel);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoiceV2(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		order.setServiceProviderRequest(request.getServiceProvider());
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.EVN);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/check-batch", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBatchBill(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody OrderBatchRequest request) throws Exception {
		log.info("Request searchBatchBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		request.setProviderCode(JConstants.EVN_HN);
		
		List<OrderVO> listOrder = new ArrayList<OrderVO>();
		
		// remove duplicate
		List<String> listCustomerId = Utils.removeDuplicateString(request.getListCustomerId());
		
		for(String customerId: listCustomerId) {
			OrderRequest orderRequest = new OrderRequest(customerId, request.getProviderCode());
			try {
				OrderVO orderVO = (OrderVO) ((Rest) searchBill(traceId, channel, true, orderRequest).getBody()).getData();
				listOrder.add(orderVO);
			} catch (Exception e) {
				log.info(customerId + ": " + e.getMessage());
				continue;
			}
			
		}
		
		return response(listOrder);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payOne(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody ApproveOrderRequest request) throws Exception {
		log.info("STEP 1: Request payBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("STEP 1: Request payBill: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		if(order.isApproved()) {
			log.warn("STEP 1: Request payBill: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);

		Provider provider = providerService.findByName(order.getServiceProvider());
		if(provider == null) {
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBillIds.size() + "): " + lstBillIds);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		if(!provider.isPartialPayment()) {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			taction.setBillId(order.getId());
			taction.setAmount(order.getAmount());
			
			try {
//				log.info("STEP 3a." + 0 +": Request payBill: " + request + " - AuthorizePayment.");
//				taction.authorize();
				
				log.info("STEP 3b." + 0 +": Request payBill: " + request + " - ApprovePayment.");
				taction.approve();
			} catch (ProviderPendingResultException e) {
				order.setStatus(OrderStatus.PENDING.name());
				orderService.save(order);
				throw e;
			} catch (RestException e) {
				order.setStatus(OrderStatus.FAILED.name());
				orderService.save(order);
				throw e;
			} catch (Exception e) {
				log.info(e.getMessage(), e);
				order.setStatus(OrderStatus.PENDING.name());
				orderService.save(order);
				throw e;
			} 
		} else {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			boolean flagSuccessPartial = false;
			for (int i = 0; i < lstBillIds.size(); i++) {
				Map<String, Object> bill = lstBillIds.get(i);
				String billId = bill.get(FormatType.BILLID.name()).toString();
				if(Utils.isNotEmpty(request.getBillId()) && !billId.equals(request.getBillId())) {
					continue;
				}
				taction.setBillId(billId);
	//			taction.setDirectApprove(!provider.isPartialPayment() && i>0);
				
				long billAmount = Long.parseLong(bill.get(FormatType.CURRENCY.name()).toString());
				taction.setAmount(billAmount);
				
				try {
					log.info("STEP 3a." + i +": Request payBill: " + request + " - AuthorizePayment.");
					taction.authorize();
					
				} catch (ProviderPendingResultException e) {
					order.setStatus(OrderStatus.PENDING.name());
					orderService.save(order);
					throw e;
				} catch (RestException e) {
					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
						orderService.save(order);
					}
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					
					order.setStatus(OrderStatus.FAILED.name());
					orderService.save(order);
					if(e.getMessage().equals(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code)) {
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
					}
					if(e.getMessage().equals(MerchantCode.MERCHANT_ERROR.code)) {
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
					}
					throw e;
				} catch (Exception e) {
					log.info(e.getMessage(), e);
					order.setStatus(OrderStatus.FAILED.name());
					orderService.save(order);
					throw e;

				} 
				
				try {
					log.info("STEP 3b." + i +": Request payBill: " + request + " - ApprovePayment.");
					taction.approve();
					
					flagSuccessPartial = true;
				} catch (ProviderPendingResultException e) {
					order.setStatus(OrderStatus.PENDING.name());
					orderService.save(order);
					throw e;
				} catch (RestException e) {
					order.setStatus(OrderStatus.FAILED.name());
					if(!taction.getInvoice().getStatus().equals(order.getStatus())) {
						order.setStatus(taction.getInvoice().getStatus());
					}
					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
					}
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} catch (Exception e) {
					log.info(e.getMessage(), e);
//					order.setStatus(OrderStatus.FAILED.name());
//					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
//					}
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} 
			}
		}
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		orderService.save(order);
		
		if(Utils.isNotProduct(env)) {
			switch (order.getCustomerId().toUpperCase()) {
			case "PC10II0000700":
				order.setStatus(OrderStatus.PENDING.name());
				return response("099", "Test Pending", order.getVO());
			case "PC10II0000701":
				order.setStatus(OrderStatus.PENDING.name());
				return response("099", "Test Pending", order.getVO());
			case "PC10II0000702":
				order.setStatus(OrderStatus.PENDING.name());
				return response("099", "Test Pending", order.getVO());
			default:
				break;
			}
		}
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V2 + URI.EVN + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payOneV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody ApproveOrderRequest request) throws Exception {
		log.info("STEP 1: Request payBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("STEP 1: Request payBill: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		if(order.isApproved()) {
			log.warn("STEP 1: Request payBill: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);

		Provider provider = providerService.findByName(order.getServiceProvider());
		if(provider == null) {
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBillIds.size() + "): " + lstBillIds);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		
		// set cho đúng lại do authorize khác
		String tempServiceProvider = order.getServiceProvider();
		order.setServiceProvider(order.getServiceProviderRequest());
		
		taction.setOrder(order);
		
		if(!provider.isPartialPayment()) {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			taction.setBillId(order.getId());
			taction.setAmount(order.getAmount());
			
			try {
				log.info("STEP 3a." + 0 +": Request payBill: " + request + " - AuthorizePayment.");
				taction.authorize();
				
				log.info("STEP 3b." + 0 +": Request payBill: " + request + " - ApprovePayment.");
				taction.approve();
			} catch (ProviderPendingResultException e) {
				order.setStatus(OrderStatus.PENDING.name());
				orderService.save(order);
				throw e;
			} catch (RestException e) {
				order.setStatus(OrderStatus.FAILED.name());
				orderService.save(order);
				throw e;
			} catch (Exception e) {
				log.info(e.getMessage(), e);
				order.setStatus(OrderStatus.FAILED.name());
				orderService.save(order);
				throw e;
			} 
		} else {
			log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
			boolean flagSuccessPartial = false;
			for (int i = 0; i < lstBillIds.size(); i++) {
				Map<String, Object> bill = lstBillIds.get(i);
				String billId = bill.get(FormatType.BILLID.name()).toString();
				if(Utils.isNotEmpty(request.getBillId()) && !billId.equals(request.getBillId())) {
					continue;
				}
				taction.setBillId(billId);
	//			taction.setDirectApprove(!provider.isPartialPayment() && i>0);
				
				long billAmount = Long.parseLong(bill.get(FormatType.CURRENCY.name()).toString());
				taction.setAmount(billAmount);
				
				try {
					log.info("STEP 3a." + i +": Request payBill: " + request + " - AuthorizePayment.");
					taction.authorize();
					
					log.info("STEP 3b." + i +": Request payBill: " + request + " - ApprovePayment.");
					taction.approve();

					flagSuccessPartial = true;
				} catch (ProviderPendingResultException e) {
					order.setStatus(OrderStatus.PENDING.name());
					orderService.save(order);
					throw e;
				} catch (RestException e) {
					order.setStatus(OrderStatus.FAILED.name());
					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
					}
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} catch (Exception e) {
					log.info(e.getMessage(), e);
					order.setStatus(OrderStatus.FAILED.name());
					if(flagSuccessPartial) {
						order.setStatus(OrderStatus.PENDING.name());
					}
					orderService.save(order);
					if(flagSuccessPartial) {
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi thanh toán 1 phần hóa đơn");
					}
					throw e;
				} 
			}
		}
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		order.setServiceProvider(tempServiceProvider);
		orderService.save(order);
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.EVN + "/inquiry/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiry(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@PathVariable String id) throws Exception {
		log.info("Request inquiry: " + id);
		if(Utils.isEmpty(id)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Optional<Order> _order = orderService.findByIdAndChannel(id, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Order order = _order.get();
				
		List<Invoice> lstInvoiceByOrder = invoiceService.findByOrderId(id);
		
		// approve rồi thì trả về luôn
		if(order.getStatus().equals(OrderStatus.APPROVED.name())) {
			EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
			
			return response(response); 
		}
		
		// với những trường hợp nhiều hơn 1 invoice trong 1 order và có billId trùng nhau thì cho pending để vận hành check thủ công
		if(lstInvoiceByOrder.size() > 1 && EvncpcUtils.hasDuplicateBillId(lstInvoiceByOrder)) {
			log.info("List Invoice > 1 => Pending: " + id);
			order.setStatus("PENDING");
			
			EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
			
			return response(response);
		}
		
		Collections.sort(lstInvoiceByOrder, new Comparator<Invoice>() {
            @Override
            public int compare(Invoice o1, Invoice o2) {
                int result = o2.getCreateDate().compareTo(o1.getCreateDate());
                if (result == 0) {
                	return Long.compare(o2.getSubId(), o1.getSubId());
                }
                return result;
            }
        });
		
		Invoice lastInvoice = lstInvoiceByOrder.get(0);
		
		// Lấy thời gian hiện tại
        Date currentTime = new Date();

        // Lấy thời gian createDate của lastInvoice
        Date createDate = lastInvoice.getCreateDate();

        // Tính khoảng thời gian giữa createDate và thời gian hiện tại
        long diffInMilliseconds = currentTime.getTime() - createDate.getTime();
        long diffInMinutes = diffInMilliseconds / (60 * 1000);
        log.info("Checking... Detect diff minutes: {}", diffInMinutes);
        
        // Kiểm tra xem thời gian hiện tại có lớn hơn 3 phút so với createDate hay không
        if (diffInMinutes < timeInquiry) {
        	log.info("Diff minutes < {} -> Stop inquiry, return PENDING", timeInquiry);
        	order.setStatus("PENDING");
//			orderService.save(order);
			EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
			return response(response);
        }
		
		if(lstInvoiceByOrder.size() == 0) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		List<String> listInvoiceBillIdTemp = new ArrayList<>();
		int numberInvoiceCreated = 0;
		for(Invoice invoiceItem: lstInvoiceByOrder) {
			if(!listInvoiceBillIdTemp.contains(invoiceItem.getBillId())) {
				listInvoiceBillIdTemp.add(invoiceItem.getBillId());
				numberInvoiceCreated++;
			}
		}
		log.info("numberInvoiceCreated: " + numberInvoiceCreated);
		
		// fake for test
		String[] testList = new String[] {"PC10II0000202","PC10II0000203"};
		List<String> stringList = Arrays.asList(testList);
		
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		// check lại số bill khi tạo order mà không bằng số invoice tạo ra trên db thì cho pending tiếp để xử lý tay
		log.info("lstBillIds.size = " + lstBillIds.size());
		
		// nếu hóa đơn cuối trên db không phải hóa đơn đầu tiên trong danh sách hóa đơn ban đầu thì kiểm tra thêm
		if(!lastInvoice.getBillId().equals(lstBillIds.get(0).get("BILLID"))) {
			if(lstBillIds.size() != numberInvoiceCreated && lstBillIds.size() > 1) {
				if(!order.getStatus().equals("PENDING")) {
					order.setStatus("PENDING");
					orderService.save(order);
				}
				
				EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
				
				return response(response);
			}
		}
				
//		if(lstBillIds.size() != 1
//				&& lstBillIds.size() != numberInvoiceCreated
//				&& numberInvoiceCreated > 1
//				&& !stringList.contains(order.getCustomerId())
//				) {
//			if(!order.getStatus().equals("PENDING")) {
//				order.setStatus("PENDING");
//				orderService.save(order);
//			}
//			
//			EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
//			
//			return response(response);
//		}
				
		
		
//		providerServiceClient.setInvoice(lastInvoice);
//		providerServiceClient.setOrder(order);
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
		
		lastInvoice = providerServiceClient.getInvoice();
		
		// nếu chỉ có 1 hóa đơn được tạo ra trong số nhiều hơn 1 hóa đơn
		// mà trạng thái hóa đơn cuối có check với nhà cung cấp là thành công thì sẽ luôn là pending
		if(numberInvoiceCreated == 1 && lstBillIds.size() > 1 && lastInvoice.getStatus().equals("APPROVED")) {
			order.setStatus("PENDING");
			orderService.save(order);
			
			EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
			
			return response(response);
		}
		
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		lstInvoiceByOrder.get(0).setStatus(lastInvoice.getStatus());
		
		// định check cả FAILED nhưng để cho chắc thì cứ 2 hóa đơn và lastInvoice ko phải APPROVED thì cho pending hết
		// chỉ những trường hợp test thì cho FAILED
		if(stringList.contains(lastInvoice.getCustomerId()) && Utils.isNotProduct(env)) {
			if(numberInvoiceCreated > 1 && !lastInvoice.getStatus().equals("APPROVED") && !lastInvoice.getStatus().equals("FAILED")) {
				order.setStatus("PENDING");
				orderService.save(order);
				
				EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
				
				return response(response);
			}
		} else {
			if(numberInvoiceCreated > 1 && !lastInvoice.getStatus().equals("APPROVED")) {
				if(!order.getStatus().equals("PENDING")) {
					order.setStatus("PENDING");
					orderService.save(order);
				}
				
				EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
				
				return response(response);
			}
		}
		
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		
		// Nếu mã khách hàng ở order không khớp với giá trị mã khách hàng trả về khi xử lý truy vấn lại thanh toán
		// thì cho về pending order
		if(!order.getCustomerId().equals(lstInvoiceByOrder.get(0).getCustomerId()) && !order.getStatus().equals("PENDING")) {
			order.setStatus("PENDING");
			orderService.save(order);
		}
		EvnPayResponse response = new EvnPayResponse(order.getVO(), lstInvoiceByOrder);
		
		return response(response);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/revert", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity revert(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody EvnRevertRequest request) throws Exception {
		log.info("Request revert: " + request);
		super.validateRequest(request);

		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("Request revert: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		
		List<Invoice> lstInvoice  = invoiceService.findByOrderId(order.getId());
		
		Collections.sort(lstInvoice, new Comparator<Invoice>() {
            @Override
            public int compare(Invoice o1, Invoice o2) {
                int result = o2.getCreateDate().compareTo(o1.getCreateDate());
                if (result == 0) {
                	return Long.compare(o2.getSubId(), o1.getSubId());
                }
                return result;
            }
        });
		
		if(lstInvoice.size() == 0) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(JConstants.EVN));
		boolean flagSuccessPartial = false;
		try {
			for(Invoice invoice: lstInvoice) {
				TransactionStatus invoiceStatus = TransactionStatus.valueOf(invoice.getStatus());
				switch (invoiceStatus) {
				case APPROVED:
				case REFUND_PENDING:
					InvoiceRequest invoiceRequest = new InvoiceRequest(new OrderRequest(order.getCustomerId(), order.getProviderCode()));
					action.setBean(invoiceRequest);
					action.setInvoice(invoice);
					action.doCancel();
					flagSuccessPartial = true;
					break;
				default:
					continue;
//					throw new RestException(InvoiceCode.INVOICE_STATUS_NOT_APPROVED.code, "Hóa đơn đã " + invoiceStatus.name() + " trước đó");
				}
			}
		} catch (RestException e) {
			if(flagSuccessPartial) {
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Gặp lỗi khi hủy 1 phần hóa đơn");
			}
			throw e;
		}
		catch (Exception e) {
			throw e;
		}
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.FINVIET + URI.EVN + "/check", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillFinvietEvn(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBillFinviet: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);

		request.setProviderCode(JConstants.FINVIET_EVN);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.FINVIET_EVN);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.FINVIET + URI.EVN + "/pay", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity payOneFinvietEvn(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestBody ApproveOrderRequest request) throws Exception {
		log.info("STEP 1: Request payBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		Optional<Order> _order = orderService.findOne(request.getId());
		if(!_order.isPresent()) {
			log.warn("STEP 1: Request payBill: " + request + " - order not found!");
			throw new NotFoundOrderException(OrderCode.ORDER_NOT_FOUND.code);
		}
		Order order = _order.get();
		if(order.isApproved()) {
			log.warn("STEP 1: Request payBill: " + request + " - order approved before!");
			throw new RestException(OrderCode.ORDER_STATUS_APPROVED);
		}
		order.setStatus(OrderStatus.PENDING.name());
		orderService.save(order);

		// lấy bill đã truy vấn trước đó để gạch nợ thay vì query lại
		List<Map<String, Object>> lstBillIds = orderService.getBills(order);
		log.info("STEP 2: Request payBill: " + request + " - lstBillIds (" + lstBillIds.size() + "): " + lstBillIds);
		
		PaymentAction taction = (PaymentAction) context.getBean(Utils.getBeanName(PaymentAction.class));
		taction.setOrder(order);
		
		log.info("STEP 3: Request payBill: " + request + " - START PayBill.");
		taction.setBillId(order.getId());
		taction.setAmount(order.getAmount());
		
		try {
			log.info("STEP 3a." + 0 +": Request payBill: " + request + " - AuthorizePayment.");
			taction.authorize();
			
			log.info("STEP 3b." + 0 +": Request payBill: " + request + " - ApprovePayment.");
			taction.approve();
		} catch (ProviderPendingResultException e) {
			order.setStatus(OrderStatus.PENDING.name());
			orderService.save(order);
			throw e;
		} catch (RestException e) {
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw e;
		} catch (Exception e) {
			log.info(e.getMessage(), e);
			order.setStatus(OrderStatus.FAILED.name());
			orderService.save(order);
			throw e;
		}
		
		log.info("STEP 4: Request payBill: " + request + " - ApproveOrder.");
		order.setStatus(OrderStatus.APPROVED.name());
		orderService.save(order);
		
		
		return response(order.getVO());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V2 + URI.EVN + "/inquiry/{traceIdRequest}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity inquiryV2(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@NotBlank(message="traceIdRequest cannot be Blank")
			@PathVariable String traceIdRequest) throws Exception {
		log.info("Request inquiry: " + traceIdRequest);
		if(Utils.isEmpty(traceIdRequest)) {
			throw new RestException(TraceCode.TRACE_NOT_FOUND);
		}
		
//		Optional<Order> _order = orderService.findByIdAndChannel(id, channel);
//		if(!_order.isPresent()) {
//			throw new RestException(OrderCode.ORDER_NOT_FOUND);
//		}
		
		Optional<Trace> _trace = traceService.findByRequestTraceId(traceIdRequest);
		if(!_trace.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Trace trace = _trace.get();
		String orderId = mapper.readValue(trace.getRequestBody(), Map.class).getOrDefault("id", "").toString();
		if(Utils.isEmpty(orderId)) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Optional<Order> _order = orderService.findByIdAndChannel(orderId, channel);
		
		if(!_order.isPresent()) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		Order order = _order.get();
		
		List<Invoice> _invoice = invoiceService.findByOrderId(order.getId());
		
		if(_invoice.size() == 0) {
			throw new RestException(OrderCode.ORDER_NOT_FOUND);
		}
		
		Collections.sort(_invoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
		
		Invoice lastInvoice = _invoice.get(0);
		
//		providerServiceClient.setInvoice(lastInvoice);
//		providerServiceClient.setOrder(order);
		providerServiceClient.inquiry(order.getCustomerId(), order.getProviderCode(), order, lastInvoice);
		
		lastInvoice = providerServiceClient.getInvoice();
		// để không trả về cho client, response này bảo mật
		lastInvoice.setResponseData(null);
		
		if(!lastInvoice.getStatus().equals(order.getStatus())) {
			order.setStatus(lastInvoice.getStatus());
			orderService.save(order);
		}
		
		return response(lastInvoice);
	}
	
	
	// to-do: V3: truy vấn theo paymentCycle
	@CrossOrigin(origins = "*")
	@PostMapping(value = URI.V1 + URI.EVN + "/check-v3", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity searchBillV3(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@RequestHeader(name = "saveOrder", required = false, defaultValue = "true") boolean saveOrder,
			@Valid @RequestBody OrderRequest request) throws RestException, Exception {
		log.info("Request searchBill: " + request);
		super.validateRequest(request);
		requestBody = mapper.writeValueAsString(request);
		
		log.info("Request searchBill paymentCyle: " + request.getPaymentCycle());

		request.setProviderCode(JConstants.EVN);
		request.setChannel(channel);
		
		InvoiceVO invoiceVO = providerServiceClient.checkInvoice(request);
		
		Order order = new Order(invoiceVO.getInvoice());
		
		ServiceVO serviceVO = invoiceVO.getService();
		if (serviceVO != null) {
			order.setServiceCode(serviceVO.getCode());
		}
		Long amount = invoiceVO.getAmount();
		if (amount == null || amount == 0) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		order.setChannel(channel);
		order.setAmount(amount);
		order.setRefId(traceId);
		order.setPayerId(request.getPayerId());
		order.setServiceProvider(invoiceVO.getProvider().getName());
		order.setData(invoiceVO.getContent());
		order.setCustomerId(request.getCustomerId());
		order.setType(OrderType.PAYMENT.name());
		order.setMoreInfo(request.getMoreInfo());
		order.setProviderCode(JConstants.EVN);
		if(saveOrder)
			order = orderService.save(order);
		OrderVO orderVO = order.getVO();
		
		return response(orderVO);
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.EVN + "/guarantee/{providerName}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity guaranteeNotify(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@PathVariable String providerName
			) throws Exception {
		providerServiceClient.checkGuarantee(providerName);
		List<GuaranteeData> listGuaranteeData = providerServiceClient.getListGuaranteeData();
		
		return response(listGuaranteeData);
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = URI.V1 + URI.EVN + "/payments/{providerName}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity getPayments(
			@RequestHeader(name = "traceId", required = true) String traceId,
			@RequestHeader(name = "channel", required = true) String channel,
			@PathVariable String providerName,
			@RequestParam(name = "fromDate", defaultValue = "") String fromDate,
			@RequestParam(name = "toDate", defaultValue = "") String toDate,
			@RequestParam(name = "page", defaultValue = "1") String page
			) throws Exception {
		EvnPaymentResponse listPayment = providerServiceClient.getPayments(providerName, fromDate, toDate, page);
		
		return response(listPayment);
	}
}
