package vn.paytech.provider.gateway.transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.client.ProviderServiceClient;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.vo.InvoiceVO;

@Component
@Scope("prototype")
@Getter
@Setter
public class PaymentAction extends CoreTransaction {
	private static final Logger log = LoggerFactory.getLogger(PaymentAction.class);
	
	// billId, order, amount
	private Invoice invoice;
	
	private ProviderServiceClient providerServiceClient;
	
	public PaymentAction(ProviderServiceClient providerServiceClient) {
		this.providerServiceClient = providerServiceClient;
	}
	
	@Override
	public void authorize() throws ProviderPendingResultException, ProviderFailedResultException, Exception {
		InvoiceRequest invoiceRequest = new InvoiceRequest(billId, order.getVO(), amount);
		invoiceRequest.setUseBackup(useBackup);
		invoiceRequest.setRepay(repay);
		invoice = providerServiceClient.authorizeInvoice(invoiceRequest);
	}

	@Override
	public void approve() throws ImediaTopupException, ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
		providerServiceClient.setOrder(order);
		
		invoice.setBillId(billId);
		invoice.setAmount(amount);
		
		invoice.setMonth(month);
		invoice.setYear(year);
		invoice.setLstBillIds(lstBillIds);
		
		providerServiceClient.setInvoice(invoice);
		invoice = providerServiceClient.approveInvoice(repay, useBackup, directApprove);
		
		order = providerServiceClient.getOrder();
	}
}
