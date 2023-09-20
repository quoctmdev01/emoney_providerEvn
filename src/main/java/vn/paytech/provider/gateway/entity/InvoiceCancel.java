package vn.paytech.provider.gateway.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.service.Service;
import vn.paytech.provider.gateway.vo.InvoiceDetailVO;
import vn.paytech.provider.gateway.vo.InvoiceVO;

@Entity
@Table(schema = "provider_gw_schema", name = "invoice_cancel")
@NamedQuery(name = "InvoiceCancel.findAll", query = "SELECT t FROM InvoiceCancel t")
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceCancel implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private final static AtomicLong subIdCounter = new AtomicLong(System.nanoTime());
	
	@PrePersist
	void sub_id() {
	    this.subId = subIdCounter.incrementAndGet();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id;
	private String invoiceId;
	
	@Column(name = "sub_id")
	private Long subId;
//	private String parentId;

	private Long amount;
//	private Long fee;
	@ManyToOne(cascade= CascadeType.DETACH)
	@JoinColumn(name = "service_id")
	private Service service;
	@ManyToOne(cascade= CascadeType.DETACH)
	@JoinColumn(name = "provider_id")
	@JsonIgnore
	private Provider provider;
	private String customerId;
	private String billId;
	private String payerId;
	private String payerName;
	private String payerAddress;
	private String orderId;
	private String content;
	private String channel;
	private String type;
	private String method;
	@JsonIgnore
	private String data;
	private String refId;
	private String status;
	@Temporal(TemporalType.TIMESTAMP)
	private Date createDate;
	@Temporal(TemporalType.TIMESTAMP)
	private Date updateDate;
	@Temporal(TemporalType.TIMESTAMP)
	private Date responseDate;
	private String responseData;
	
	private String requestIdAuthorize;
	private String requestIdApprove;
	private String requestAuthorize;
	private String requestApprove;
	private String responseAuthorize;
	private String responseApprove;
	private String requestRefund;
	private String responseRefund;
	
	@Transient
	private String month;
	@Transient
	private String year;
	
	@Transient
	private String reason;
	@Transient
	private String note;
	@Transient
	private String updateContactNo;
	@Transient
	private Long amountCancel;
	@Transient
	private Long fee;

	public InvoiceCancel() {

	}

	public String toString() {
		return "[id=" + this.id + "]";
	}

	public InvoiceCancel(Invoice invoice) {
		this.invoiceId = invoice.getId();
		
		this.amount = invoice.getAmount();
		this.provider = invoice.getProvider();
		this.customerId = invoice.getCustomerId();
		this.billId = invoice.getBillId();
		this.payerId = invoice.getPayerId();
		this.payerName = invoice.getPayerName();
		this.payerAddress = invoice.getPayerAddress();
		this.orderId = invoice.getOrderId();
		this.content = invoice.getContent();
		this.channel = invoice.getChannel();
		this.type = invoice.getType();
		this.method = invoice.getMethod();
		this.data = invoice.getData();
		this.refId = invoice.getRefId();
		
		this.requestIdAuthorize = invoice.getRequestIdAuthorize();
		this.requestIdApprove = invoice.getRequestIdApprove();
		this.requestAuthorize = invoice.getRequestAuthorize();
		this.requestApprove  = invoice.getRequestApprove();
		this.responseAuthorize = invoice.getResponseAuthorize();
		this.responseApprove = invoice.getResponseApprove();
		
		this.createDate = new Date();
		this.updateDate = new Date();
	}
	
	@JsonIgnore
	public InvoiceVO getVO() throws JsonMappingException, JsonProcessingException{
		InvoiceVO response = new InvoiceVO();
		BeanUtils.copyProperties(this, response);
		//response.setMerchant(this.getMerchant().getVO());
		if (this.getProvider() != null) {
			response.setProvider(this.getProvider().getVO());
		}
		
		if (this.getService() != null) {
			response.setService(this.getService().getVO());
		}
		
				
		InvoiceDetailVO detail = new InvoiceDetailVO();
		detail.setPayerName(this.payerName);
		detail.setCustomerId(this.customerId);
		detail.setPayerAddress(this.payerAddress);
		response.setContent(this.data);
		response.setInvoice(detail);
		return response;
	}
	
    @PreUpdate
    protected void onUpdate() {
        updateDate = new Date();
    }
}
