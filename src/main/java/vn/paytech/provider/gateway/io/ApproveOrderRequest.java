package vn.paytech.provider.gateway.io;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApproveOrderRequest {

	@NotBlank(message = "id cannot be Blank")
	private String id;

	private String billId;

	private boolean repay;

	//@Min(value = 1, message = "amount must be greater than 0")
	private long amount = 0;

	//@Pattern(regexp = "^[a-zA-Z0-9 ]{1,500}$", message = "transDesc must be alphanumeric, not exceed 500 characters, and contain no special characters")
	//@NotBlank(message = "transDesc cannot be Blank")
	private String transDesc;
	
	//@NotBlank(message = "transId cannot be Blank")
	//@Pattern(regexp = "^[a-zA-Z0-9]{6,12}$", message = "transId must be alphanumeric and contain 6 to 12 characters")
	private String transId;

	public String toString() {
		return "id: " + id + ", repay" + (repay ? "true" : "false");
	}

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
}
