package vn.paytech.provider.gateway.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.common.JConstants.Status;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.InvoiceCancel;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.repository.InvoiceCancelRepository;
import vn.paytech.provider.gateway.repository.InvoiceRepository;

@Service
public class InvoiceCancelService {
	private static final Logger log = LoggerFactory.getLogger(InvoiceCancelService.class);

	@Autowired
	private InvoiceCancelRepository invoiceCancelRepository;

	public InvoiceCancel findOne(String id) {
		return invoiceCancelRepository.findById(id).get();
	}

	public InvoiceCancel save(InvoiceCancel invoice) {
		invoice = invoiceCancelRepository.save(invoice);
		return invoice;
	}

	public int updateStatus(String id, String status, String content, String refId, String requestIdApprove) {
		int affected_row = invoiceCancelRepository.updateStatus(id, status, content, refId, requestIdApprove);
		return affected_row;
	}

	public int updateStatusByInvoiceCancel(InvoiceCancel invoice) {
		try {
			invoiceCancelRepository.save(invoice);
			return 1;
		} catch (DataAccessException e) {
			log.error("Lỗi khi lưu dữ liệu Invoice: " + e.getMessage(), e);
			return 0;
		}
	}

	public void delete(String id) {
		invoiceCancelRepository.deleteById(id);
	}

	public int create(InvoiceCancel invoiceCancel) {
		try {
			this.save(invoiceCancel);
			log.debug("create InvoiceCancel " + invoiceCancel.getId());
			return 1;
		} catch (DataAccessException e) {
			log.error("Lỗi khi lưu dữ liệu Invoice: " + e.getMessage(), e);
			return 0;
		}

	}

	public List<InvoiceCancel> findByOrderId(String orderId) {
		return invoiceCancelRepository.findByOrderId(orderId);
	}

}
