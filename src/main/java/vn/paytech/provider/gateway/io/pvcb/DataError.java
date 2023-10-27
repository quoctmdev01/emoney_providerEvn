package vn.paytech.provider.gateway.io.pvcb;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataError {
	
	@JsonProperty("type")
	private String type;

	@JsonProperty("code")
	private String code;

	@JsonProperty("message")
	private String message;

}
