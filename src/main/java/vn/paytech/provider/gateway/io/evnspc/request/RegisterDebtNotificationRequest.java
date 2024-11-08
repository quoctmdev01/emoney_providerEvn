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
public class RegisterDebtNotificationRequest {
	@JsonProperty("BANK_ID")
	String bankid;
	
	@JsonProperty("MA_KHANG")
	String MA_KHANG;
	
	@JsonProperty("KHOA_BMAT")
	String KHOA_BMAT;
	
	@JsonProperty("IP")
	String IP;
}
