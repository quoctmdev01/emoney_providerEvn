/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc;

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
public class CustomerInfo {

	@JsonProperty("MA_THANHTOAN")
	String customerCode;

	@JsonProperty("TEN_KHACHHANG")
	String name;

	@JsonProperty("DIA_CHI")
	String address;

	@JsonProperty("MA_DVIQLY")
	String maDviQly;

}
