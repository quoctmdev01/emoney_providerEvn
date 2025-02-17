/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * 
 */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RevertBillResponse {
	
	@JsonProperty("MA_HUY_GD")
	String maGiaoDich;
	
	@JsonProperty("TRANG_THAI")
	Integer status = 999;

}
