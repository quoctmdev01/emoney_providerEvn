/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import vn.paytech.provider.gateway.io.evnspc.BillInfo;
import vn.paytech.provider.gateway.io.evnspc.CustomerInfo;

/**
 * 
 */

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GetBillResponse {

	@JsonProperty("THONGTIN_KHACHHANG")
	CustomerInfo thongTinKhachHang;

	@JsonProperty("DANHSACH_HOADON")
	List<BillInfo> danhSachHoaDon;

}
