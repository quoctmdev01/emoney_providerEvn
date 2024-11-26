/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc;

import java.util.List;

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
public class CustomerInfo {

	@JsonProperty("MA_THANHTOAN")
	String customerCode;

	@JsonProperty("TEN_KHACHHANG")
	String name;

	@JsonProperty("DIA_CHI")
	String address;

	@JsonProperty("MA_DVIQLY")
	String maDviQly;
	
	@JsonProperty("DANHSACH_HOADON")
	List<BillInfo> danhSachHoaDon;

}
