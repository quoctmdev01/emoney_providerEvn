package vn.paytech.provider.gateway.provider.citywork;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.RestException;

public class TestCitywork {
	private static int test1 = 1;
	private static int test2 = 1;
	private static int test3 = 1;
	private static int test4 = 1;
	private static int test5 = 1;
	private static int test6 = 1;
	private static int test7 = 1;
	private static int test8 = 1;
	private static int test9 = 1;
	private static int test10 = 1;

	public static String emulatorQuery(String customerId) {
		String response ="";
		switch (customerId) {
		case "199900001":
		case "199900002":
		case "199900003":
		case "199900004":
		case "199900005":
		case "199900006":
		case "199900007":
		case "199900008":
		case "199900009":
		case "1999000010":
		case "1999000011":
		case "1999000028":
		response="{\r\n"
				+ "  \"code\": \"1\",\r\n"
				+ "  \"message\": \"Thành công\",\r\n"
				+ "  \"data\": [\r\n"
				+ "    {\r\n"
				+ "      \"idHoaDon\": 123456,\r\n"
				+ "      \"maKhachHang\": \"KH00001\",\r\n"
				+ "      \"soHopDong\": \"HD0001\",\r\n"
				+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
				+ "      \"diaChi\": \"Hà Nội\",\r\n"
				+ "      \"maSoThue\": \"1234565\",\r\n"
				+ "      \"thang\": 7,\r\n"
				+ "      \"nam\": 2017,\r\n"
				+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
				+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
				+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
				+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
				+ "      \"chiSoDau\": 0,\r\n"
				+ "      \"chiSoCuoi\": 20,\r\n"
				+ "      \"chiSoDauCu\": 0,\r\n"
				+ "      \"chiSoCuoiCu\": 0,\r\n"
				+ "      \"truyThu\": 0,\r\n"
				+ "      \"soNuocKhuyenMai\": 0,\r\n"
				+ "      \"tieuThu\": 20,\r\n"
				+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
				+ "      \"thanhTien\": 400000,\r\n"
				+ "      \"mucVAT\": 10,\r\n"
				+ "      \"phiVAT\": 40000,\r\n"
				+ "      \"mucBVMT\": 10,\r\n"
				+ "      \"phiBVMT\": 60000,\r\n"
				+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
				+ "      \"soTienGiamTru\": 100000,\r\n"
				+ "      \"tongTien\": 400000,\r\n"
				+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
				+ "      \"soHoaDon\": \"0000123\",\r\n"
				+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
				+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
				+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
				+ "      \"maToChuc\": \"CN0000\",\r\n"
				+ "      \"maDonVi\": \"02\"\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
		break;
		case "1999000012":
		case "1999000013":
		case "1999000014":
		case "1999000015":
		case "1999000016":
		case "1999000017":
		case "1999000018":
		case "1999000019":
		case "1999000020":
		case "1999000021":
		case "1999000029":
		case "1999000032":
		case "1999000033":
		case "1999000034":
		case "1999000038":
		case "1999000039":
		case "1999000040":
		case "1999000041":
		case "1999000042":
		case "1999000043":
		case "1999000044":
		case "1999000045":
		case "1999000046":
		case "1999000047":
		case "1999000049":
		case "1999000048":
			response="{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": [\r\n"
					+ "    {\r\n"
					+ "      \"idHoaDon\": 123456,\r\n"
					+ "      \"maKhachHang\": \"KH00001\",\r\n"
					+ "      \"soHopDong\": \"HD0001\",\r\n"
					+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
					+ "      \"diaChi\": \"Hà Nội\",\r\n"
					+ "      \"maSoThue\": \"1234565\",\r\n"
					+ "      \"thang\": 7,\r\n"
					+ "      \"nam\": 2017,\r\n"
					+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
					+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
					+ "      \"chiSoDau\": 0,\r\n"
					+ "      \"chiSoCuoi\": 20,\r\n"
					+ "      \"chiSoDauCu\": 0,\r\n"
					+ "      \"chiSoCuoiCu\": 0,\r\n"
					+ "      \"truyThu\": 0,\r\n"
					+ "      \"soNuocKhuyenMai\": 0,\r\n"
					+ "      \"tieuThu\": 20,\r\n"
					+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
					+ "      \"thanhTien\": 400000,\r\n"
					+ "      \"mucVAT\": 10,\r\n"
					+ "      \"phiVAT\": 40000,\r\n"
					+ "      \"mucBVMT\": 10,\r\n"
					+ "      \"phiBVMT\": 60000,\r\n"
					+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
					+ "      \"soTienGiamTru\": 100000,\r\n"
					+ "      \"tongTien\": 400000,\r\n"
					+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
					+ "      \"soHoaDon\": \"0000123\",\r\n"
					+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
					+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
					+ "      \"maToChuc\": \"CN0000\",\r\n"
					+ "      \"maDonVi\": \"02\"\r\n"
					+ "    },\r\n"
					+ "	{\r\n"
					+ "      \"idHoaDon\": 78910,\r\n"
					+ "      \"maKhachHang\": \"KH00001\",\r\n"
					+ "      \"soHopDong\": \"HD0001\",\r\n"
					+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
					+ "      \"diaChi\": \"Hà Nội\",\r\n"
					+ "      \"maSoThue\": \"1234565\",\r\n"
					+ "      \"thang\": 7,\r\n"
					+ "      \"nam\": 2017,\r\n"
					+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
					+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
					+ "      \"chiSoDau\": 0,\r\n"
					+ "      \"chiSoCuoi\": 20,\r\n"
					+ "      \"chiSoDauCu\": 0,\r\n"
					+ "      \"chiSoCuoiCu\": 0,\r\n"
					+ "      \"truyThu\": 0,\r\n"
					+ "      \"soNuocKhuyenMai\": 0,\r\n"
					+ "      \"tieuThu\": 20,\r\n"
					+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
					+ "      \"thanhTien\": 600000,\r\n"
					+ "      \"mucVAT\": 10,\r\n"
					+ "      \"phiVAT\": 40000,\r\n"
					+ "      \"mucBVMT\": 10,\r\n"
					+ "      \"phiBVMT\": 60000,\r\n"
					+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
					+ "      \"soTienGiamTru\": 100000,\r\n"
					+ "      \"tongTien\": 500000,\r\n"
					+ "      \"tongTienBangChu\": \"Năm trăm nghìn đồng.\",\r\n"
					+ "      \"soHoaDon\": \"0000124\",\r\n"
					+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
					+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
					+ "      \"maToChuc\": \"CN0000\",\r\n"
					+ "      \"maDonVi\": \"02\"\r\n"
					+ "    }\r\n"
					+ "  ]\r\n"
					+ "}";
			break;
			
		case "1999000022":
			if (test1 == 1) 
			response="{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": [\r\n"
					+ "    {\r\n"
					+ "      \"idHoaDon\": 123456,\r\n"
					+ "      \"maKhachHang\": \"KH00001\",\r\n"
					+ "      \"soHopDong\": \"HD0001\",\r\n"
					+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
					+ "      \"diaChi\": \"Hà Nội\",\r\n"
					+ "      \"maSoThue\": \"1234565\",\r\n"
					+ "      \"thang\": 7,\r\n"
					+ "      \"nam\": 2017,\r\n"
					+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
					+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
					+ "      \"chiSoDau\": 0,\r\n"
					+ "      \"chiSoCuoi\": 20,\r\n"
					+ "      \"chiSoDauCu\": 0,\r\n"
					+ "      \"chiSoCuoiCu\": 0,\r\n"
					+ "      \"truyThu\": 0,\r\n"
					+ "      \"soNuocKhuyenMai\": 0,\r\n"
					+ "      \"tieuThu\": 20,\r\n"
					+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
					+ "      \"thanhTien\": 400000,\r\n"
					+ "      \"mucVAT\": 10,\r\n"
					+ "      \"phiVAT\": 40000,\r\n"
					+ "      \"mucBVMT\": 10,\r\n"
					+ "      \"phiBVMT\": 60000,\r\n"
					+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
					+ "      \"soTienGiamTru\": 100000,\r\n"
					+ "      \"tongTien\": 400000,\r\n"
					+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
					+ "      \"soHoaDon\": \"0000123\",\r\n"
					+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
					+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
					+ "      \"maToChuc\": \"CN0000\",\r\n"
					+ "      \"maDonVi\": \"02\"\r\n"
					+ "    }\r\n"
					+ "  ]\r\n"
					+ "}";
			else 
				response="{\r\n"
						+ "  \"code\": \"4\",\r\n"
						+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
						+ "}";
			break;
			
			
		case "1999000023":
			if (test2 == 1) 
				response="{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": [\r\n"
						+ "    {\r\n"
						+ "      \"idHoaDon\": 123456,\r\n"
						+ "      \"maKhachHang\": \"KH00001\",\r\n"
						+ "      \"soHopDong\": \"HD0001\",\r\n"
						+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
						+ "      \"diaChi\": \"Hà Nội\",\r\n"
						+ "      \"maSoThue\": \"1234565\",\r\n"
						+ "      \"thang\": 7,\r\n"
						+ "      \"nam\": 2017,\r\n"
						+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
						+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
						+ "      \"chiSoDau\": 0,\r\n"
						+ "      \"chiSoCuoi\": 20,\r\n"
						+ "      \"chiSoDauCu\": 0,\r\n"
						+ "      \"chiSoCuoiCu\": 0,\r\n"
						+ "      \"truyThu\": 0,\r\n"
						+ "      \"soNuocKhuyenMai\": 0,\r\n"
						+ "      \"tieuThu\": 20,\r\n"
						+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
						+ "      \"thanhTien\": 400000,\r\n"
						+ "      \"mucVAT\": 10,\r\n"
						+ "      \"phiVAT\": 40000,\r\n"
						+ "      \"mucBVMT\": 10,\r\n"
						+ "      \"phiBVMT\": 60000,\r\n"
						+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
						+ "      \"soTienGiamTru\": 100000,\r\n"
						+ "      \"tongTien\": 400000,\r\n"
						+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
						+ "      \"soHoaDon\": \"0000123\",\r\n"
						+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
						+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
						+ "      \"maToChuc\": \"CN0000\",\r\n"
						+ "      \"maDonVi\": \"02\"\r\n"
						+ "    }\r\n"
						+ "  ]\r\n"
						+ "}";
				else 
					response="{\r\n"
							+ "  \"code\": \"4\",\r\n"
							+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
							+ "}";
				break;
		case "1999000024":
			if (test3 == 1) 
				response="{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": [\r\n"
						+ "    {\r\n"
						+ "      \"idHoaDon\": 123456,\r\n"
						+ "      \"maKhachHang\": \"KH00001\",\r\n"
						+ "      \"soHopDong\": \"HD0001\",\r\n"
						+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
						+ "      \"diaChi\": \"Hà Nội\",\r\n"
						+ "      \"maSoThue\": \"1234565\",\r\n"
						+ "      \"thang\": 7,\r\n"
						+ "      \"nam\": 2017,\r\n"
						+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
						+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
						+ "      \"chiSoDau\": 0,\r\n"
						+ "      \"chiSoCuoi\": 20,\r\n"
						+ "      \"chiSoDauCu\": 0,\r\n"
						+ "      \"chiSoCuoiCu\": 0,\r\n"
						+ "      \"truyThu\": 0,\r\n"
						+ "      \"soNuocKhuyenMai\": 0,\r\n"
						+ "      \"tieuThu\": 20,\r\n"
						+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
						+ "      \"thanhTien\": 400000,\r\n"
						+ "      \"mucVAT\": 10,\r\n"
						+ "      \"phiVAT\": 40000,\r\n"
						+ "      \"mucBVMT\": 10,\r\n"
						+ "      \"phiBVMT\": 60000,\r\n"
						+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
						+ "      \"soTienGiamTru\": 100000,\r\n"
						+ "      \"tongTien\": 400000,\r\n"
						+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
						+ "      \"soHoaDon\": \"0000123\",\r\n"
						+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
						+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
						+ "      \"maToChuc\": \"CN0000\",\r\n"
						+ "      \"maDonVi\": \"02\"\r\n"
						+ "    }\r\n"
						+ "  ]\r\n"
						+ "}";
				else 
					response="{\r\n"
							+ "  \"code\": \"4\",\r\n"
							+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
							+ "}";
				break;
		case "1999000025":
			if (test4 == 1) 
				response="{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": [\r\n"
						+ "    {\r\n"
						+ "      \"idHoaDon\": 123456,\r\n"
						+ "      \"maKhachHang\": \"KH00001\",\r\n"
						+ "      \"soHopDong\": \"HD0001\",\r\n"
						+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
						+ "      \"diaChi\": \"Hà Nội\",\r\n"
						+ "      \"maSoThue\": \"1234565\",\r\n"
						+ "      \"thang\": 7,\r\n"
						+ "      \"nam\": 2017,\r\n"
						+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
						+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
						+ "      \"chiSoDau\": 0,\r\n"
						+ "      \"chiSoCuoi\": 20,\r\n"
						+ "      \"chiSoDauCu\": 0,\r\n"
						+ "      \"chiSoCuoiCu\": 0,\r\n"
						+ "      \"truyThu\": 0,\r\n"
						+ "      \"soNuocKhuyenMai\": 0,\r\n"
						+ "      \"tieuThu\": 20,\r\n"
						+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
						+ "      \"thanhTien\": 400000,\r\n"
						+ "      \"mucVAT\": 10,\r\n"
						+ "      \"phiVAT\": 40000,\r\n"
						+ "      \"mucBVMT\": 10,\r\n"
						+ "      \"phiBVMT\": 60000,\r\n"
						+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
						+ "      \"soTienGiamTru\": 100000,\r\n"
						+ "      \"tongTien\": 400000,\r\n"
						+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
						+ "      \"soHoaDon\": \"0000123\",\r\n"
						+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
						+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
						+ "      \"maToChuc\": \"CN0000\",\r\n"
						+ "      \"maDonVi\": \"02\"\r\n"
						+ "    }\r\n"
						+ "  ]\r\n"
						+ "}";
				else 
					response="{\r\n"
							+ "  \"code\": \"4\",\r\n"
							+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
							+ "}";
				break;
		case "1999000026":
			if (test5 == 1) 
				response="{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": [\r\n"
						+ "    {\r\n"
						+ "      \"idHoaDon\": 123456,\r\n"
						+ "      \"maKhachHang\": \"KH00001\",\r\n"
						+ "      \"soHopDong\": \"HD0001\",\r\n"
						+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
						+ "      \"diaChi\": \"Hà Nội\",\r\n"
						+ "      \"maSoThue\": \"1234565\",\r\n"
						+ "      \"thang\": 7,\r\n"
						+ "      \"nam\": 2017,\r\n"
						+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
						+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
						+ "      \"chiSoDau\": 0,\r\n"
						+ "      \"chiSoCuoi\": 20,\r\n"
						+ "      \"chiSoDauCu\": 0,\r\n"
						+ "      \"chiSoCuoiCu\": 0,\r\n"
						+ "      \"truyThu\": 0,\r\n"
						+ "      \"soNuocKhuyenMai\": 0,\r\n"
						+ "      \"tieuThu\": 20,\r\n"
						+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
						+ "      \"thanhTien\": 400000,\r\n"
						+ "      \"mucVAT\": 10,\r\n"
						+ "      \"phiVAT\": 40000,\r\n"
						+ "      \"mucBVMT\": 10,\r\n"
						+ "      \"phiBVMT\": 60000,\r\n"
						+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
						+ "      \"soTienGiamTru\": 100000,\r\n"
						+ "      \"tongTien\": 400000,\r\n"
						+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
						+ "      \"soHoaDon\": \"0000123\",\r\n"
						+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
						+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
						+ "      \"maToChuc\": \"CN0000\",\r\n"
						+ "      \"maDonVi\": \"02\"\r\n"
						+ "    }\r\n"
						+ "  ]\r\n"
						+ "}";
				else 
					response="{\r\n"
							+ "  \"code\": \"4\",\r\n"
							+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
							+ "}";
				break;
		case "1999000027":
			if (test6 == 1) 
				response="{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": [\r\n"
						+ "    {\r\n"
						+ "      \"idHoaDon\": 123456,\r\n"
						+ "      \"maKhachHang\": \"KH00001\",\r\n"
						+ "      \"soHopDong\": \"HD0001\",\r\n"
						+ "      \"tenKhachHang\": \"Nguyễn Văn A\",\r\n"
						+ "      \"diaChi\": \"Hà Nội\",\r\n"
						+ "      \"maSoThue\": \"1234565\",\r\n"
						+ "      \"thang\": 7,\r\n"
						+ "      \"nam\": 2017,\r\n"
						+ "      \"ngayDauKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayCuoiKy\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayDauKyStr\": \"2019-02-15\",\r\n"
						+ "      \"ngayCuoiKyStr\": \"2019-03-15\",\r\n"
						+ "      \"chiSoDau\": 0,\r\n"
						+ "      \"chiSoCuoi\": 20,\r\n"
						+ "      \"chiSoDauCu\": 0,\r\n"
						+ "      \"chiSoCuoiCu\": 0,\r\n"
						+ "      \"truyThu\": 0,\r\n"
						+ "      \"soNuocKhuyenMai\": 0,\r\n"
						+ "      \"tieuThu\": 20,\r\n"
						+ "      \"maDoiTuongGia\": \"MaDTGia\",\r\n"
						+ "      \"thanhTien\": 400000,\r\n"
						+ "      \"mucVAT\": 10,\r\n"
						+ "      \"phiVAT\": 40000,\r\n"
						+ "      \"mucBVMT\": 10,\r\n"
						+ "      \"phiBVMT\": 60000,\r\n"
						+ "      \"phiDuyTriDauNoi\": \"\",\r\n"
						+ "      \"soTienGiamTru\": 100000,\r\n"
						+ "      \"tongTien\": 400000,\r\n"
						+ "      \"tongTienBangChu\": \"Bốn trăm nghìn đồng.\",\r\n"
						+ "      \"soHoaDon\": \"0000123\",\r\n"
						+ "      \"seriHoaDon\": \"VP/17E\",\r\n"
						+ "      \"ngayLap\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "      \"ngayLapStr\": \"2019-03-29\",\r\n"
						+ "      \"maToChuc\": \"CN0000\",\r\n"
						+ "      \"maDonVi\": \"02\"\r\n"
						+ "    }\r\n"
						+ "  ]\r\n"
						+ "}";
				else 
					response="{\r\n"
							+ "  \"code\": \"4\",\r\n"
							+ "  \"message\": \"Không tìm thấy hóa đơn nợ\"\r\n"
							+ "}";
				break;
		
		case "1999000030":
			response="{\r\n"
					+ "  \"code\": \"99\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;
		case "1999000031":
			response="{\r\n"
					+ "  \"code\": \"2\",\r\n"
					+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
					+ "}";
			break;
		case "1999000035":
			response="{\r\n"
					+ "  \"code\": \"2\",\r\n"
					+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
					+ "}";
			break;
		case "1999000036":
			response="{\r\n"
					+ "  \"code\": \"3\",\r\n"
					+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
					+ "}";
			break;
			
		case "1999000050":
			response="{\r\n"
					+ "  \"code\": \"4\",\r\n"
					+ "  \"message\": \"Không tìm thấy mã hóa đơn\"\r\n"
					+ "}";
			break;
		case "1999000051":
			response="{\r\n"
					+ "  \"code\": \"5\",\r\n"
					+ "  \"message\": \"Không tìm thấy mã khách hàng\"\r\n"
					+ "}";
			break;
		case "1999000052":
			response="{\r\n"
					+ "  \"code\": \"2\",\r\n"
					+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
					+ "}";
			break;
			
			
		case "199900032":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			break;
		default:
			break;
		}

		return response;
	}
	
	// BillID
	//32022 + customerId
	//42022 + customerId
	//52022 + customerId
	public static String emulatorPay(String customerId, String billId, String maGiaoDich, String taiKhoan) {
		String code ="";
		switch (customerId) {
		case "1999000012":
			if (billId.equals("123456")){
				code = "{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": {\r\n"
						+ "    \"idHoaDon\": \""+billId+"\",\r\n"
						+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
						+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
						+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
						+ "  }\r\n"
						+ "}";
			}
			if (billId.equals("78910")){
				code = "{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": {\r\n"
						+ "    \"idHoaDon\": \""+billId+"\",\r\n"
						+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
						+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
						+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
						+ "  }\r\n"
						+ "}";
			}
			break;
			
		case "1999000022":
				code = "{\r\n"
						+ "  \"code\": \"1\",\r\n"
						+ "  \"message\": \"Thành công\",\r\n"
						+ "  \"data\": {\r\n"
						+ "    \"idHoaDon\": \""+billId+"\",\r\n"
						+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
						+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
						+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
						+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
						+ "  }\r\n"
						+ "}";
				test1++;
			break;
			
		case "1999000023":
			code = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
					+ "  }\r\n"
					+ "}";
			test2++;
		break;
		
		case "1999000024":
			code = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
					+ "  }\r\n"
					+ "}";
			test3++;
		break;
		case "1999000025":
			code = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
					+ "  }\r\n"
					+ "}";
			test4++;
		break;
		case "1999000026":
			code = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
					+ "  }\r\n"
					+ "}";
			test5++;
		break;
		case "1999000027":
			code = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \""+taiKhoan+"\"\r\n"
					+ "  }\r\n"
					+ "}";
			test6++;
		break;
		
		case "199900002":
			code="{\r\n"
					+ "  \"code\": \"3\",\r\n"
					+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
					+ "}";
			break;
			
		case "199900003":
			throw new RestException(CommonCode.SYSTEM_ERROR);
			
		case "199900004":
			code="{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;
			
		case "199900005":
		case "199900006":
		case "199900007":
		case "199900008":
		case "199900009":
		case "1999000010":
		case "1999000011":
		case "1999000028":
			break;
			
		default:
			break;
		}

		return code;
	}

	public static String emulatorInquiry(String customerId) {
		String response = "";

		switch (customerId) {
		case "199900003":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": [\r\n" + 
					"    {\r\n" + 
					"      \"idkh\": \"0000000076\",\r\n" + 
					"       \"sodb\": \""+customerId+"\",\r\n" + 
					"      \"makv\": \"CG\",\r\n" + 
					"      \"tenkh\": \"NGUYEN THI TEST\",\r\n" + 
					"      \"cmnd\": \"\",\r\n" + 
					"      \"sdt\": \"\",\r\n" + 
					"      \"sonha\": null,\r\n" + 
					"      \"diachi\": \"TO 2 AP AN NGHIA, \",\r\n" + 
					"      \"thang\": 5,\r\n" + 
					"      \"nam\": 2022,\r\n" + 
					"      \"chisocu\": 815,\r\n" + 
					"      \"chisomoi\": 844,\r\n" + 
					"      \"kltieuthu\": 29,\r\n" + 
					"      \"tiennuoc\": 194300.0,\r\n" + 
					"      \"tienphi\": 0.0,\r\n" + 
					"      \"tienthue\": 9715.0,\r\n" + 
					"      \"tongtien\": 236075.0,\r\n" + 
					"      \"tiendathu\": 0.0,\r\n" + 
					"      \"tienconno\": 236075.0,\r\n" + 
					"      \"hetno\": true,\r\n" + 
					"      \"bank_id\": null,\r\n" + 
					"      \"transaction_id\": null,\r\n" + 
					"      \"kenh_giao_dich\": null,\r\n" + 
					"      \"manvnhap\": null\r\n" + 
					"    }\r\n" + 
					"  ],\r\n" + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
			
		case "199900004":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
		case "1999000025":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": [\r\n" + 
					"    {\r\n" + 
					"      \"idkh\": \"0000000076\",\r\n" + 
					"       \"sodb\": \""+customerId+"\",\r\n" + 
					"      \"makv\": \"CG\",\r\n" + 
					"      \"tenkh\": \"NGUYEN THI TEST\",\r\n" + 
					"      \"cmnd\": \"\",\r\n" + 
					"      \"sdt\": \"\",\r\n" + 
					"      \"sonha\": null,\r\n" + 
					"      \"diachi\": \"TO 2 AP AN NGHIA, \",\r\n" + 
					"      \"thang\": 4,\r\n" + 
					"      \"nam\": 2022,\r\n" + 
					"      \"chisocu\": 815,\r\n" + 
					"      \"chisomoi\": 844,\r\n" + 
					"      \"kltieuthu\": 29,\r\n" + 
					"      \"tiennuoc\": 194300.0,\r\n" + 
					"      \"tienphi\": 0.0,\r\n" + 
					"      \"tienthue\": 9715.0,\r\n" + 
					"      \"tongtien\": 227934.0,\r\n" + 
					"      \"tiendathu\": 0.0,\r\n" + 
					"      \"tienconno\": 227934.0,\r\n" + 
					"      \"hetno\": true,\r\n" + 
					"      \"bank_id\": null,\r\n" + 
					"      \"transaction_id\": null,\r\n" + 
					"      \"kenh_giao_dich\": null,\r\n" + 
					"      \"manvnhap\": null\r\n" + 
					"    }\r\n" + 
					"  ],\r\n" + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
			
		case "1999000026":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
		case "1999000018":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": [\r\n" + 
					"    {\r\n" + 
					"      \"idkh\": \"0000000076\",\r\n" + 
					"       \"sodb\": \""+customerId+"\",\r\n" + 
					"      \"makv\": \"CG\",\r\n" + 
					"      \"tenkh\": \"NGUYEN THI TEST\",\r\n" + 
					"      \"cmnd\": \"\",\r\n" + 
					"      \"sdt\": \"\",\r\n" + 
					"      \"sonha\": null,\r\n" + 
					"      \"diachi\": \"TO 2 AP AN NGHIA, \",\r\n" + 
					"      \"thang\": 3,\r\n" + 
					"      \"nam\": 2022,\r\n" + 
					"      \"chisocu\": 815,\r\n" + 
					"      \"chisomoi\": 844,\r\n" + 
					"      \"kltieuthu\": 29,\r\n" + 
					"      \"tiennuoc\": 194300.0,\r\n" + 
					"      \"tienphi\": 0.0,\r\n" + 
					"      \"tienthue\": 9715.0,\r\n" + 
					"      \"tongtien\": 236075.0,\r\n" + 
					"      \"tiendathu\": 0.0,\r\n" + 
					"      \"tienconno\": 236075.0,\r\n" + 
					"      \"hetno\": true,\r\n" + 
					"      \"bank_id\": null,\r\n" + 
					"      \"transaction_id\": null,\r\n" + 
					"      \"kenh_giao_dich\": null,\r\n" + 
					"      \"manvnhap\": null\r\n" + 
					"    }\r\n" + 
					"  ],\r\n" + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
			
		case "1999000019":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
			
		case "1999000011":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
		case "1999000035":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
		case "1999000036":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
		case "1999000037":
			response="{\r\n" + 
					"  \"code\": \"200\",\r\n" + 
					"  \"data\": []," + 
					"  \"datadetail\": null,\r\n" + 
					"  \"message\": \"1\",\r\n" + 
					"  \"description\": \"\"\r\n" + 
					"}";
			break;
		default:
			break;
		}
		return response;
	}
	
	public static String emulatorCancel(String customerId, String billId) {
		String code ="";
		switch (customerId) {
		case "1999000050":
			code = "200";
		
			break;
		case "1999000038":
			code = "400";  
		
			break;
		case "1999000039":
			code = "401";
		
			break;
		case "1999000040":
			code = "204";
		
			break;
		case "1999000041":
			code = "403";
		
			break;
		case "1999000042":
			code = "402";
		
			break;
		case "1999000043":
			code = "405";
		
			break;
		case "1999000044":
			code = "406";
		
			break;
		case "1999000045":
			code = "417";
		
			break;
		case "1999000046":
			code = "41777";
			
			break;
		case "1999000047":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			
			break;
		case "1999000048":
			code = ""; // timeout nhà cung cấp
			
			break;
		default:
			break;
		}

		return code;
	}

}
