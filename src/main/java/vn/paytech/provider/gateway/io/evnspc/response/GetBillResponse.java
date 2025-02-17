/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;


import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import vn.paytech.provider.gateway.io.evnspc.CustomerInfo;

/**
 * 
 */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GetBillResponse {

	@JsonProperty("THONGTIN_KHACHHANG")
	CustomerInfo thongTinKhachHang;
	
	@JsonProperty("TRANG_THAI")
	Integer TRANGTHAI = 999;

}
