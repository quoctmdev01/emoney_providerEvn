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
public class QueryBillEpay {

	@JsonProperty("Operation")
	private String operation;
	
	@JsonProperty("FinancialCode")
	private String financialCode;
	
	@JsonProperty("ContractNo")
	private String contractNo;
	
	@JsonProperty("IdNo")
	private String idNo;
	
	private String areaCode;
	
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
