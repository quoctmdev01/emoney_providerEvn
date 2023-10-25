package vn.paytech.provider.gateway.io;

import javax.validation.constraints.NotBlank;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PayrollRequest {

	@NotBlank(message = "customerId cannot be Blank")
	String accountNumber;

	@NotBlank(message = "acountType cannot be Blank")
	String acountType;

	@NotBlank(message = "bankCode cannot be Blank")
	String bankCode;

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
