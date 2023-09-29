package vn.paytech.provider.gateway.service.commander;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JConstants.InvoiceStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.service.InvoiceService;

@Service
public class InvoiceCommander {

	private static final Logger logger = LoggerFactory.getLogger(InvoiceCommander.class);

	@Autowired
	private InvoiceService invoiceService;
	
	// @formatter:off
	public NamedCommand doPersistInvoice(Invoice invoice) {
		return new NamedCommand("Persist invoice", () -> {
			invoiceService.save(invoice);
		});
	}
	// @formatter:on

	// @formatter:off
	public NamedCommand doUpdateInvoiceStatus(Invoice invoice, InvoiceStatus status) {
		return new NamedCommand("Update Invoice[" + invoice.getId() + "] status -> " + status.name(), () -> {
			invoice.setUpdateDate(new Date());
			if (invoiceService.updateInvoiceStatus(invoice.getId(), status, InvoiceStatus.valueOf(invoice.getStatus()), invoice.getUpdateDate()) != 1) {
				logger.error("Update invoice status failed. Id : {}, Current Status : {}, Incoming Status : {}", invoice.getId(), invoice.getStatus(), status.name());
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			invoice.setStatus(status.name());
		});
	}
	// @formatter:on

}
