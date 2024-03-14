package vn.paytech.provider.gateway.client;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.transaction.CoreInvoice;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.VO;

@Service
@Scope("prototype")
@Getter
@Setter
public class ProviderServiceClient {
	static Logger log = LoggerFactory.getLogger(ProviderServiceClient.class);
	
	@Autowired
	protected ApplicationContext context;
	
	@Autowired
	ObjectMapper mapper;
	
	protected Invoice invoice;
	protected Order order;
	public List<List<VO>> invoiceDetail = new ArrayList<List<VO>>();
	
	protected List<GuaranteeData> listGuaranteeData = new ArrayList<>();
	protected List<EvnPaymentData> listPaymentData = new ArrayList<>();
	
	public void inquiry(String customerId, String providerCode, Order order, Invoice invoice) throws Exception {
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(providerCode));
		
		InvoiceRequest invoiceRequest = new InvoiceRequest(new OrderRequest(order.getCustomerId(), order.getProviderCode()));
		//
		invoiceRequest.getOrder().setServiceCode(order.getServiceCode());
		invoiceRequest.getOrder().setServiceProvider(order.getServiceProvider());
		
		action.setInvoice(invoice);
		action.setOrder(order);
		action.setBean(invoiceRequest);
		action.doLoadProvider();
		action.inquiry();
		this.invoice = action.getInvoice();
	}
	
	public InvoiceVO checkInvoice(OrderRequest request) throws Exception {
		String providerCode = request.getProviderCode();
		
		CoreInvoice action = null;
		try {
			action = (CoreInvoice) context.getBean(Utils.getBeanAction(providerCode));
		}catch (Exception e) {
			log.error(e.getMessage(), e);
			throw e;
		}
		log.info("CoreInvoice ==>[" + request + "]");
		action.setBean(new InvoiceRequest(request));
		log.info("setBean ==>[" + request + "]");
		action.setInvoice(new Invoice(new InvoiceRequest(request)));
		log.info("doCheck ==>[" + request + "]");
		action.doCheck();
		action.doTransformByPaymentCycle();
		Invoice invoice = action.getInvoice();
		invoice.setStatus(TransactionStatus.CREATED.name());
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		// InvoiceDetailVO invoiceDetail = invoice.getVO().getInvoice();
		InvoiceVO invoiceVO = invoice.getVO();
		Provider provider = action.getProvider();
		if (provider != null) {
			invoiceVO.setProvider(provider.getVO());
		}
		switch (status) {
		case CREATED:
			return invoiceVO;
		default:
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
	}
	
	public InvoiceVO checkInvoiceV2(OrderRequest request) throws Exception {
		String providerCode = request.getProviderCode();
		
		CoreInvoice action = null;
		try {
			action = (CoreInvoice) context.getBean(Utils.getBeanAction(providerCode + "2"));  // luồng EVN số 2 để test thử, nếu ok áp dụng luôn
		}catch (Exception e) {
			log.error(e.getMessage(), e);
			throw e;
		}
		log.info("CoreInvoice ==>[" + request + "]");
		action.setBean(new InvoiceRequest(request));
		log.info("setBean ==>[" + request + "]");
		action.setInvoice(new Invoice(new InvoiceRequest(request)));
		log.info("doCheck ==>[" + request + "]");
		action.doCheck();
		Invoice invoice = action.getInvoice();
		invoice.setStatus(TransactionStatus.CREATED.name());
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		// InvoiceDetailVO invoiceDetail = invoice.getVO().getInvoice();
		InvoiceVO invoiceVO = invoice.getVO();
		Provider provider = action.getProvider();
		if (provider != null) {
			invoiceVO.setProvider(provider.getVO());
		}
		switch (status) {
		case CREATED:
			return invoiceVO;
		default:
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
	}
	
	public Invoice authorizeInvoice(InvoiceRequest request) throws ProviderPendingResultException, ProviderFailedResultException, Exception {
		CoreInvoice action = null;
		
		try {
//			action = (CoreInvoice) context.getBean(Utils.getBeanAction(Utils.isEmpty(request.getOrder().getServiceProviderRequest()) ? request.getOrder().getProviderCode() : request.getOrder().getServiceProvider()));// EVN, TOPUP
			action = (CoreInvoice) context.getBean(Utils.getBeanAction(request.getOrder().getProviderCode()));// EVN, TOPUP
		} catch (Exception e) {
			log.error("Request payBill: " + request.getOrder().getId() + " - ERROR getProviderAction for bill : " + request.getBillId() + ": " + e.getMessage(), e);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		action.setBean(request);
		action.setUseBackup(request.isUseBackup());
		action.setRepay(request.isRepay());
		action.createInvoice();

		//action.authorize();
		invoiceDetail = action.getInvoiceDetail();
		
		return action.getInvoice();
	}
	
	public Invoice approveInvoice(boolean repay, boolean useBackup, boolean directApprove) throws ImediaTopupException, ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
//		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(Utils.isEmpty(order.getServiceProviderRequest()) ? order.getProviderCode() : order.getServiceProvider()));// EVN, TOPUP, topupcard
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(order.getProviderCode()));// EVN, TOPUP, topupcard
		InvoiceRequest request = new InvoiceRequest(invoice, order.getVO());
		action.setBean(request);
		action.setOrder(order);
		action.setUseBackup(useBackup);
		action.setRepay(repay);
		action.setInvoiceDetail(invoiceDetail);
		action.setDirectApprove(directApprove);
		
		action.setInvoice(invoice);
		action.doApprove();
		invoice = action.getInvoice();
		order = action.getOrder();
		
		return invoice;
	}

	public void checkGuarantee(String providerName) throws JsonProcessingException, RemoteException {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(providerName));
		serviceProvider.guarantee();
		listGuaranteeData = serviceProvider.getListGuaranteeData();
	}
	
	public EvnPaymentResponse getPayments(String providerName, String fromDate, String toDate, String page) throws JsonMappingException {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(providerName));
		return serviceProvider.payments(fromDate, toDate, page);
	}
}
