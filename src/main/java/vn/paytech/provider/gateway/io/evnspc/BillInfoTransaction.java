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
public class BillInfoTransaction {
	@JsonProperty("BANK_ID")
	String bankId; // Mã đối tác

	@JsonProperty("MA_DVIQLY")
	String maDviQly; // Mã đơn vị

	@JsonProperty("MA_GDICH")
	String maGdich; // Mã giao dịch

	@JsonProperty("MA_HUY_GDICH")
	String maHuyGdich; // Mã huỷ giao dịch (nếu có)

	@JsonProperty("NGAY_GDICH")
	String ngayGdich; // Ngày giao dịch, định dạng dd/MM/yyyy HH:mm:ss

	@JsonProperty("NGAY_HUY_GDICH")
	String ngayHuyGdich; // Ngày huỷ giao dịch (nếu có), định dạng dd/MM/yyyy HH:mm:ss

	@JsonProperty("MA_THANHTOAN")
	String maThanhToan; // Mã thanh toán

	@JsonProperty("TEN_KHANG")
	String tenKhang; // Tên khách hàng

	@JsonProperty("DCHI_KHANG")
	String diaChiKhang; // Địa chỉ khách hàng

	@JsonProperty("ID_HDON")
	Long idHdon; // ID hoá đơn

	@JsonProperty("KY")
	Integer ky; // Kỳ hoá đơn

	@JsonProperty("THANG")
	Integer thang; // Tháng

	@JsonProperty("NAM")
	Integer nam; // Năm

	@JsonProperty("LOAI_HDON")
	String loaiHdon; // Loại hoá đơn

	@JsonProperty("SO_TIEN")
	Long soTien; // Số tiền
}
