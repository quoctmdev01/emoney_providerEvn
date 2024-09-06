/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.request;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import com.fasterxml.jackson.annotation.JsonProperty;



/**
 * 
 */
@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GetBillRequest {
	
	@JsonProperty("BANK_ID")
	String bankid;
	
	@JsonProperty("MA_THANHTOAN")
	String maThanhToan;
}
