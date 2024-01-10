package vn.paytech.provider.gateway.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotBlank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.vo.InvoiceDetailVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.VO;

@Entity
@Table(schema = "provider_gw_schema", name = "order")
@Getter
@Setter
@Data
public class Order {
	static Logger log = LoggerFactory.getLogger(Order.class.getName());
//	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id;
	private String customerId;
	private String customerType;
//	private Long merchantId;
	private String serviceProviderRequest;
	private Long amount;
	private String billId;
	private String refId;
	private String payerId;
	private String serviceProvider;
	private String providerCode;
	private String serviceCode;
	private String payerName;
	private String payerEmail;
	private String payerPhone;
	private String payerAddress;
	private String referer;
	@NotBlank(message = "channel is empty")
	private String channel;
	private String data;
	private String ipAddress;
	private String status;
	private String type;
	private String moreInfo;
	private Date createDate;
	private Date updateDate;
	private Long feeFromProvider;
	private Long totalAmount;
	
	public String toString() {
		return this.id + "," + this.customerId ;
	}

	public Order() {
		
	}
	
	public Order(OrderRequest request) {
		BeanUtils.copyProperties(request, this);
	}
	
	public Order(InvoiceDetailVO invoice) {
		BeanUtils.copyProperties(invoice, this);
		this.status = TransactionStatus.CREATED.name();
	}

	@JsonIgnore
	public OrderVO getVO() {
		OrderVO response = new OrderVO();
		BeanUtils.copyProperties(this, response);
		if(this.getData() != null && !this.getData().equals("")) {
			try {
				List<List<VO>> dataList = new ObjectMapper().readValue(this.getData(), new TypeReference<List<List<VO>>>() {});
				
				for(List<VO> list: dataList) {
					for(VO item: list) {
						if(item.getType().equals("KYTT")) {
							response.setMoreInfo(item.getValue());
						}
					}
				}
				
//				List dataList = new ObjectMapper().readValue(this.getData(), List.class);
				
				response.setBillData(dataList);
				
//				List<VO> dataList2 = new ObjectMapper().readValue(new ObjectMapper().writeValueAsString(dataList.get(dataList.size() - 1)), new TypeReference<List<VO>>() {});
//				
//				for(VO item: dataList2) {
//					log.info(item.getType());
//					if(item.getType().equals("KYTT")) {
//						response.setMoreInfo(item.getValue());
//					}
//				}
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
		}
		return response;
	}
	
	@JsonIgnore
	public OrderVO getVOPvcb() {
		OrderVO response = new OrderVO();
		
		response.setId(this.id);
		response.setRefId(this.refId);
		response.setStatus(this.status);
		response.setFee(this.feeFromProvider);
		response.setChannel(this.channel);
		response.setProviderCode(this.providerCode);
		response.setServiceProvider(this.serviceProvider);
		response.setServiceCode(this.serviceCode);
		response.setType(this.type);
		//response.setRefId(this.referer);
		response.setBillId(this.billId);
		response.setAmount(this.amount);
		response.setFee(this.feeFromProvider);
		
		response.setAccountNumber(this.getCustomerId());
		response.setAccountName(this.getPayerName());
		response.setAccountType(this.getCustomerType());
		
		return response;
	}
	
	@JsonIgnore
	public OrderVO getVOPvcbDeposit() {
		OrderVO response = new OrderVO();
		
		response.setId(this.id);
		response.setRefId(this.referer);
		response.setStatus(this.status);
		response.setFee(this.feeFromProvider);
		
		response.setAccountName(this.payerName);
		response.setAccountNumber(this.customerId);
		response.setAccountType(this.customerType);
		response.setAmount(this.amount);
		
		response.setType(this.type);
		response.setBillId(this.billId);
		
		response.setFee(this.feeFromProvider);
		response.setTotalAmount(this.totalAmount);
		
		return response;
	}
	
	public boolean isApproved() {
		return this.status.equals(OrderStatus.APPROVED.name());
	}
	
	@PrePersist
    protected void onCreate() {
        createDate = new Date();
    }

    @PreUpdate
    protected void onUpdate() {
        updateDate = new Date();
    }
}
