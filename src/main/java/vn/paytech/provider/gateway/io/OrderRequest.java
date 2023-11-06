package vn.paytech.provider.gateway.io;

import javax.validation.constraints.NotBlank;

import javax.validation.constraints.Pattern;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
	
	//@NotBlank(message = "customerId cannot be Blank")
	String customerId;

	//@NotBlank(message = "customerType cannot be Blank")
    //@Pattern(regexp = "^(CARD|NO)$", message = "customerType must be 'CARD' or 'NO'")
	String customerType;

	//@NotBlank(message = "bankCode cannot be Blank")
	String bankCode;
	
	String providerCode;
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
	
	String moreInfo;
	
	public String toJSON() {
		String json = "";
		try {
			Gson gson = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().create();
			json = gson.toJson(this);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return json;
	}
	
	public String toString() {
		return "customerId: " + customerId;
	}
	
	public OrderRequest(String customerId, String providerCode) {
		this.customerId = customerId;
		this.providerCode = providerCode;
	}
}
