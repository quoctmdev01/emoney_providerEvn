/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * 
 */
@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterDebtNotificationResponse {
	
	@JsonProperty("MA_KHANG")
	String MA_KHANG;

	@JsonProperty("TRANG_THAI")
	Integer TRANG_THAI;
}
