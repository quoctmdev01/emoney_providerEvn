/**
 * 
 */
package vn.paytech.provider.gateway.io.citywork;

import lombok.Data;

/**
 * @author Admin
 *
 */
@Data
public class BillInfo {
	String idHoaDon;
	String maKhachHang;
	String soHopDong;
	String tenKhachHang;
	String diaChi;
	String maSoThue;
	int thang;
	int nam;
	String ngayDauKy;
	String ngayCuoiKy;
	String ngayDauKyStr;
	String ngayCuoiKyStr;
	
	int  chiSoDau;
	int  chiSoCuoi;
	
	int chiSoDauCu;
	int chiSoCuoiCu;
	
	int truyThu;
	int soNuocKhuyenMai;
	int tieuThu;
	
	String maDoiTuongGia;
	
	Long thanhTien;
	Long mucVAT;
	Long phiVAT;
	Long mucBVMT;
	Long phiBVMT;
	Long phiDuyTriDauNoi;
	Long soTienGiamTru;
	Long tongTien;
	
	String tongTienBangChu;
	String soHoaDon;
	String seriHoaDon;
	String ngayLap;
	String ngayLapStr;
	String maToChuc;
	String maDonVi;
}
