/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc;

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
public class BillInfo {
	
	@JsonProperty("KY_HIEU")
	String kyHieu;

	@JsonProperty("HOADON_ID")
	String hoaDonID;

	@JsonProperty("SO_TIEN")
	Long amount;

	@JsonProperty("THANG")
	Integer month;

	@JsonProperty("NAM")
	Integer year;

}
