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
public class DataPayment {
	@JsonProperty("OrgPaymentStatus")
	private int OrgPaymentStatus;
	
	@JsonProperty("OrgPaymentMessage")
	private String OrgPaymentMessage;
	
	@JsonProperty("ReferenceId")
	private String ReferenceId;
	
	@JsonProperty("PaymentDate")
	private String PaymentDate;
	
	@JsonProperty("PaymentAmount")
	private Float PaymentAmount;
	
	@JsonProperty("RequestCancelAmount")
	private Float RequestCancelAmount;
	
	@JsonProperty("ContractNo")
	private String ContractNo;
	
	@JsonProperty("UpdateContractNo")
	private String UpdateContractNo;
	
	@JsonProperty("PaymentStatus")
	private int PaymentStatus;
	
	@JsonProperty("FeedBackNote")
	private String FeedBackNote;
	
	@JsonProperty("ApproveCancelAmount")
	private String ApproveCancelAmount;
	
	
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
