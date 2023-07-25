/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.google.gson.Gson;

import lombok.Data;

/**
 * @author Admin
 *
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResQueryBillEpay {

	private String operation;
	private String financialCode;
	private String contractNo;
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
