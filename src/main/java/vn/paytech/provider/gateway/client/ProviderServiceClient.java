package vn.paytech.provider.gateway.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.transaction.CoreInvoice;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;

@Service
public class ProviderServiceClient {
	static Logger log = LoggerFactory.getLogger(ProviderServiceClient.class);
	
	@Autowired
	protected ApplicationContext context;
	
	@Autowired
	ObjectMapper mapper;
	
	public void inquiry(String customerId, String providerCode) throws Exception {
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(providerCode));
		action.inquiry();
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
			action = (CoreInvoice) context.getBean(Utils.getBeanAction(request.getOrder().getProviderCode()));// EVNHN, Zo-ta,
			// topupcard
		} catch (Exception e) {
			log.error("Request payBill: " + request.getOrder().getId() + " - ERROR getProviderAction for bill : " + request.getBillId() + ": " + e.getMessage(), e);
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		action.setBean(request);
		
		action.createInvoice();

		action.authorize();
		
		return action.getInvoice();
	}
	
	public Invoice approveInvoice(Invoice invoice, OrderVO order) throws ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
		CoreInvoice action = (CoreInvoice) context.getBean(Utils.getBeanAction(order.getProviderCode()));// EVN, TOPUP, topupcard
		InvoiceRequest request = new InvoiceRequest(invoice, order);
		action.setBean(request);
		action.setInvoice(invoice);
		action.doApprove();
		invoice = action.getInvoice();
		
		return invoice;
	}
}
