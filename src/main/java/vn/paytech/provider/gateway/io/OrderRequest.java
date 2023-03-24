package vn.paytech.provider.gateway.io;

import javax.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
	@NotBlank(message="customerId cannot be Blank")
	String customerId;
	
	String providerCode;
//	@NotBlank(message="serviceProvider cannot be Blank")
	String serviceProvider;		// imedia, xpay
	String serviceCode;			// Viettel, Mobifone, Vinaphone
	String type;
	String payerId;
	String billId;
	String channel;
	Long amount;
	String areaCode;
	String paymentCycle;
	boolean kyXaNhat = false;
	
//	@NotBlank(message="traceId cannot be Blank")
//	String traceId;
	
	String moreInfo;
	
	public String toString() {
		return "customerId: " + customerId;
	}
	
	public OrderRequest(String customerId, String providerCode) {
		this.customerId = customerId;
		this.providerCode = providerCode;
	}
}
