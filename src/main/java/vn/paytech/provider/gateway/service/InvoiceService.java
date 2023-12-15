package vn.paytech.provider.gateway.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.common.JConstants.InvoiceStatus;
import vn.paytech.provider.gateway.common.JConstants.Status;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.repository.InvoiceRepository;



@Service
public class InvoiceService {
	private static final Logger log = LoggerFactory.getLogger(InvoiceService.class);
	
	@Autowired
	private InvoiceRepository invoiceRepository;
	
	public Invoice findOne(String id) {
		return invoiceRepository.findById(id).get();
	}
	
	public Invoice save(Invoice invoice) {
		invoice = invoiceRepository.save(invoice);
		return invoice;
	}
	
	public int updateStatus(String id, String status, String content, String refId, String requestIdApprove) {
		int affected_row = invoiceRepository.updateStatus(id, status, content, refId, requestIdApprove);
		return affected_row;
	}
	
	public void delete(String id) {
		invoiceRepository.deleteById(id);
	}

	public Invoice create(InvoiceRequest request) {
		Invoice invoice = new Invoice(request);
		invoice.setStatus(Status.ACTIVE.name());

		this.save(invoice);
		log.debug("create invoice " + invoice.getId());
		return invoice;
	}

	public List<Invoice> findByOrderId(String orderId) {
		return invoiceRepository.findByOrderId(orderId);
	}
	
	public Optional<Invoice> findInvoice(String orderId, String refId, String channel){
		return invoiceRepository.findInvoice(orderId, refId, channel);
	}
	
	@Transactional
	public int updateInvoiceStatus(String id, InvoiceStatus status, Date updateDate) {
		return invoiceRepository.updateInvoiceStatus(id, status.name(), updateDate);
	}

	@Transactional
	public int updateInvoiceStatus(String id, InvoiceStatus status, InvoiceStatus currentStatus, Date updateDate) {
		return invoiceRepository.updateInvoiceStatus(id, status.name(), currentStatus.name(), updateDate);
	}

}
