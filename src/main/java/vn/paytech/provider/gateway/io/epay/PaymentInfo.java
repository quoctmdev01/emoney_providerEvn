/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.Gson;

import lombok.Data;

/**
 * @author Admin
 *
 */
@Data
public class PaymentInfo {
	
	@JsonProperty("BillId")
	private String BillId;
	
	@JsonProperty("ReferenceId")
	private String ReferenceId;
	
	@JsonProperty("PaymentDate")
	private String PaymentDate;
	
	@JsonProperty("PaymentAmount")
	private Long PaymentAmount;
	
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
