/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.request;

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
public class PayBillRequest {

	@JsonProperty("BANK_ID")
	String bankid;
	
	@JsonProperty("MA_THANHTOAN")
	String maThanhToan;
	
	@JsonProperty("KY_HIEU")
	String kyHieu;
	
	@JsonProperty("SO_TIEN")
	long amount;
	
	@JsonProperty("NGAY_THANHTOAN")
	String ngayThanhToan;
	
	@JsonProperty("MA_GIAODICH")
	String maGiaoDich;
	
//	@JsonProperty("KYHIEU_HOADON")
//	String kyHieuHoaDon;
	
	@JsonProperty("MA_BOPHAN_THANHTOAN")
	String maBoPhanThanhToan;
	
}
