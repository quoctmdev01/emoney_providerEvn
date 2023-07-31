/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonInclude;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BillInfo {

	@JsonProperty("BillId")
	private String BillId;

	@JsonProperty("ContractNo")
	private String ContractNo;

	@JsonProperty("CurrentAmountNeedPayment")
	private Long CurrentAmountNeedPayment;

	@JsonProperty("MinAmount")
	private Long MinAmount;

	@JsonProperty("MaxRange")
	private Long MaxRange;

	@JsonProperty("MinRange")
	private Long MinRange;

	@JsonProperty("CurrentPaymentExpire")
	private String CurrentPaymentExpire;

	@JsonProperty("TotalAmount")
	private Long TotalAmount;

	@JsonProperty("Fee")
	private Long Fee;

	@JsonProperty("OweAmount")
	private Long OweAmount;

	@JsonProperty("Month")
	private String Month;

	@JsonProperty("ExpireDate")
	private String ExpireDate;

	@JsonProperty("CycleDate")
	private String CycleDate;

	@JsonProperty("Address")
	private String Address;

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
