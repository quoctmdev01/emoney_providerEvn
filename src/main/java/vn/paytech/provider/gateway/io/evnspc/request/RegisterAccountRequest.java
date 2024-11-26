package vn.paytech.provider.gateway.io.evnspc.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterAccountRequest {

	@JsonProperty("Username")
	String userName;

	@JsonProperty("Password")
	String password;
	
	@JsonProperty("Email")
	String email;
	
	@JsonProperty("Organization")
	String organization;

}
