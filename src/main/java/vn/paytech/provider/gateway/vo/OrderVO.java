package vn.paytech.provider.gateway.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.google.gson.Gson;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.utils.Utils;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderVO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String key="A8ts3rWyYMBZW4WJ";
	private String id;
	private Long amount =0L;
	private String returnUrl;
	private String backUrl;
	private String serviceProviderRequest;
	
	private String customerId;
	private String customerType;
	
	
	private String billId;
	
	private String refId;
	
	private String payerId;
	private String payerName;
	private String payerEmail;
	
	private String payerPhone;
	
	private String payerAddress;
	private String referer;
	private String ipAddress;
	private String channel;
	private Long merchantId;
	private String merchantName; //mã merchant
	private String providerCode; //mã dịch vụ
	private String serviceProvider;
	private String serviceCode;
	private String paymentMethod;
	private String paymentCycle;
	private String status;
	private Long fee = 0L;
	private Date createDate;
	private Date updateDate;
	private String bankCode;
	private List<List<VO>> billData;
	private String type;
	private String moreInfo;
	private String url;
	private String client;
	private boolean kyXaNhat;
	
	private String accountName;
	private String accountNumber;
	private String accountType;
	
	//
	private Long totalAmount =0L;
	
	public OrderVO() {
		
	}
	
	public OrderVO(OrderRequest request) {
		this.id = Utils.generateTID();
		BeanUtils.copyProperties(request, this);
	}
	
	public String toJSON() {
		return new Gson().toJson(this);
	}
}
