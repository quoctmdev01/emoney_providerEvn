package vn.paytech.provider.gateway.provider.epay;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.core.JsonProcessingException;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.InvoiceCode;
import vn.paytech.provider.gateway.common.JConstants.InvoiceType;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.InvoiceCancel;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.service.InvoiceCancelService;
import vn.paytech.provider.gateway.utils.Utils;


@Component
@Scope("prototype")
@RefreshScope
public class EpayProvider extends CoreProvider {
	
	@Autowired
	protected InvoiceCancelService invoiceCancelService;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		// TODO Auto-generated method stub
		switch (order.getProviderCode()) {
		case "FINANCE":
			CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Epayfinance"));
			serviceProviderFinance.setOrder(order);
			serviceProviderFinance.setInvoice(invoice);
			serviceProviderFinance.setProvider(provider);
			serviceProviderFinance.setServiceCode(serviceCode);
			serviceProviderFinance.doAuthorize();
			invoice = serviceProviderFinance.getInvoice();
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {
		// TODO Auto-generated method stub
		switch (order.getProviderCode()) {
		case "FINANCE":
			CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Epayfinance"));
			serviceProviderFinance.setRepay(repay);
			serviceProviderFinance.setUseBackup(useBackup);
			serviceProviderFinance.setOrder(order);
			serviceProviderFinance.setInvoice(invoice);
			serviceProviderFinance.setProvider(provider);
			serviceProviderFinance.setServiceCode(serviceCode);
			serviceProviderFinance.approve();
			this.setInvoice(serviceProviderFinance.getInvoice());
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider("Epayfinance"));
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode(serviceCode);
		
		// Tạo InvoiceCancel - Phục vụ cho Hủy Epay
		InvoiceCancel invoiceCancel = new InvoiceCancel(invoice);
		invoiceCancel.setStatus(TransactionStatus.CREATED.name());
		
		int affectedRow = invoiceCancelService.create(invoiceCancel);
		if (affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		serviceProvider.setInvoiceCancel(invoiceCancel);
		
		serviceProvider.cancel();
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		switch (order.getProviderCode()) {
		case "FINANCE":
			CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Epayfinance"));
			serviceProviderFinance.setOrder(order);
			serviceProviderFinance.setInvoice(invoice);
			serviceProviderFinance.setProvider(provider);
			serviceProviderFinance.setServiceCode(serviceCode);
			
			if (invoice.getTypeInvoice().equals(InvoiceType.INQUIRY_REFUND.toString())){
				// Get InvoiceCancel
				List<InvoiceCancel> lstInvoice = invoiceCancelService.findByOrderId(order.getId());
				if(lstInvoice.size() == 0) {
					throw new RestException(InvoiceCode.INVOICE_CANCEL_NOT_FOUND);
				}
				
				// Lấy InvoiceCancel cuối cùng
				Collections.sort(lstInvoice, (inv1, inv2) -> inv2.getCreateDate().compareTo(inv1.getCreateDate()));
				InvoiceCancel lastInvoiceCancel = lstInvoice.get(0);
				
				serviceProviderFinance.setInvoiceCancel(lastInvoiceCancel);
			}
			
			serviceProviderFinance.inquiry();
			invoice = serviceProviderFinance.getInvoice();
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		
	}

}
