/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.Gson;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Admin
 *
 */

@Data
@NoArgsConstructor
public class PaymentBillEpay {
	@JsonProperty("Operation")
	private String Operation;
	
	@JsonProperty("FinancialCode")
	private String FinancialCode;
	
	@JsonProperty("ReferenceId")
	private String ReferenceId;
	
	@JsonProperty("BillId")
	private String BillId;
	
	@JsonProperty("CurrentPaymentAmount")
	private long CurrentPaymentAmount;
	
	@JsonProperty("PostCode")
	private String PostCode;
	
	@JsonProperty("PhoneNumber")
	private String PhoneNumber;
	
	@JsonProperty("PaymentAddress")
	private String PaymentAddress;
	
	@JsonProperty("PaymentPurpose")
	private String PaymentPurpose;
	
	@JsonProperty("ContractNo")
	private String ContractNo;
	
	
	public String toJSON() {
		String json = "";
		try {
			Gson gson = new Gson();
			json = gson.toJson(this);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return json;
	}
}
