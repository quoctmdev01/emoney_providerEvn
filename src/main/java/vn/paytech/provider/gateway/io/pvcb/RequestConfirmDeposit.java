/**
 * 
 */
package vn.paytech.provider.gateway.io.pvcb;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.Gson;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Admin
 *
 */
@Getter
@Setter
public class RequestConfirmDeposit {

	@JsonProperty("Data")
	private Data data;

	@JsonProperty("Risk")
	private Risk risk;

	@JsonProperty("InstructedAmount")
	private InstructedAmount instructedAmount;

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
