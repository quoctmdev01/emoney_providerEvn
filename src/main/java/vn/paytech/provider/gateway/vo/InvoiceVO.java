package vn.paytech.provider.gateway.vo;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceVO {
	private String id;
	private Long amount;
	private Long fee;
	@JsonIgnore
	private ProviderVO provider;
//	@JsonIgnore
	private InvoiceDetailVO invoice;
	private ServiceVO service;
//	private DiscountVO discount;
	private String channel;
	private String status;
	@JsonIgnore
	private String content;
	private List<List<VO>> detail;
	private Date createDate;
	private Date updateDate;
	private String refId;
	private String customerId;
	private String billId;
	private String payerId;
	private String payerName;
	private String payerAddress;
	private String note;
	public String toString() {
		return "TID [" +this.id + "] [" + this.amount + " VND]";
	}

	public InvoiceVO() {
	}
	
	public InvoiceVO(String id) {
		this.id = id;
	}
	public InvoiceVO(String id, Long amount) {
		this.id = id;
		this.amount = amount;
	}
	@JsonIgnore	
	public boolean isCompleted() {
		return status!=null && status.equals(TransactionStatus.COMPLETED.name());
	}
}
