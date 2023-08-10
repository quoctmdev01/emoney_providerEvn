package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.Gson;

public class CancelBillEpay {
	
	@JsonProperty("Operation")
	private String operation;
	
	@JsonProperty("FinancialCode")
	private String financialCode;
	
	@JsonProperty("ReferenceId")
	private String referenceId;
	
	@JsonProperty("Reason")
	private String reason;
	
	@JsonProperty("Note")
	private String note;
	
	@JsonProperty("CancelPaymentAmount")
	private String cancelPaymentAmount;
	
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
