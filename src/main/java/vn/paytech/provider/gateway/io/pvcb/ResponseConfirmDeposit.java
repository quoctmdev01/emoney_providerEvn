package vn.paytech.provider.gateway.io.pvcb;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ResponseConfirmDeposit extends ResponseBase {
	
	@JsonProperty("Data")
	private Data Data;
	
	@JsonProperty("Meta")
	private Meta Meta;
	
	@JsonProperty("data")
	private DataError DataError;
	
	
}
