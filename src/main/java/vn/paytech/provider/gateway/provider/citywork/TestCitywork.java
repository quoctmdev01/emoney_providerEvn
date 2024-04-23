package vn.paytech.provider.gateway.provider.citywork;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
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
	private static int test11 = 1;
	private static int test12 = 1;
	private static int test13 = 1;
	private static int test14 = 1;
	private static int test15 = 1;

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
		case "1999000054":
		case "1999000055":
		case "1999000056":
		case "1999000057":
		case "1999000058":
		case "1999000059":
		case "1999000062":
		case "1999000063":
		case "1999000064":
		case "1999000065":
		case "1999000066":
		case "T08.001":
		case "KA21.232":
		case "DT44.127":
		case "DP02.705":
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
			
		// truy vấn pendding => thành công
		case "1999000053":
			if (test7==1) 
				response="{\r\n"
						+ "  \"code\": \"2\",\r\n"
						+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
						+ "}";
			
			else 
				response="{\r\n"
						+ "  \"code\": \"4\",\r\n"
						+ "  \"message\": \"Không tìm thấy mã hóa đơn\"\r\n"
						+ "}";
			test7++;
			break;
			
		case "1999000061":
			if (test10==1) 
				response="{\r\n"
						+ "  \"code\": \"2\",\r\n"
						+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
						+ "}";
			
			else 
				response="{\r\n"
						+ "  \"code\": \"5\",\r\n"
						+ "  \"message\": \"Không tìm thấy mã KH\"\r\n"
						+ "}";
			test10++;
			break;
			
		case "1999000060":
			if(test9 == 1) {
				response="{\r\n"
						+ "  \"code\": \"2\",\r\n"
						+ "  \"message\": \"Tài khoản đăng nhập không đúng\"\r\n"
						+ "}";
			}else {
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
			}
			test9++;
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
		case "1999000054":
		case "1999000055":
		case "1999000056":
		case "1999000057":
		case "1999000058":
		case "1999000059":
		case "1999000012":
		case "1999000065":
		case "T08.001":
		case "T08.001":
		case "KA21.232":
		case "DT44.127":
		case "DP02.705":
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
			
		case "1999000010":
		case "1999000011":
		case "1999000028":
			break;
			
		// pendding => thành công
		case "199900005":
			code="{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;

		// pendding => thất bại
		case "199900006":
			code="{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;

		// pendding => pending
		case "199900007":
			code="{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;

		// pendding => thất bại => retry thành công
		case "199900008":	
			if (test8 == 1) {
				code="{\r\n"
						+ "  \"code\": \"1999\",\r\n"
						+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
						+ "}";
				
			}else {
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
			test8++;
			break;
			
		case "199900009":	
			code="{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
					+ "}";
			break;
			
		case "1999000062":
			if (test11 == 1) {
				code="{\r\n"
						+ "  \"code\": \"3\",\r\n"
						+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
						+ "}";
				
			}else {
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
			test11++;
			break;
		case "1999000063":
			if (test12 == 1) {
				code="{\r\n"
						+ "  \"code\": \"3\",\r\n"
						+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
						+ "}";
				
			}else {
				code="{\r\n"
						+ "  \"code\": \"1999\",\r\n"
						+ "  \"message\": \"Mã lỗi khác nè\"\r\n"
						+ "}";
			}
			test12++;
			break;
		case "1999000064":
			code="{\r\n"
					+ "  \"code\": \"3\",\r\n"
					+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
					+ "}";
			//test13++;
			break;
		case "1999000066":
			
			
		default:
			break;
		}

		return code;
	}

	public static String emulatorInquiry(String customerId, String billId, String maGiaoDich, String taiKhoan) {
		String response = "";

		switch (customerId) {
		
		// pendding => thành công
		case "199900005":
			response = "{\r\n"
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
			break;
		// pendding => thất bại
		case "199900006":
			response = "{\r\n"
					+ "  \"code\": \"5\",\r\n"
					+ "  \"message\": \"Hóa đơn chưa thanh toán\"\r\n"
					+ "}";
			break;
			
		// pendding => pending
		case "199900007":
			response = "{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"mã lỗi khác\"\r\n"
					+ "}";
			break;
			
		// pendding => thất bại => retry thành công
		case "199900008":
			response = "{\r\n"
					+ "  \"code\": \"5\",\r\n"
					+ "  \"message\": \"Hóa đơn này chưa được thanh toán bạn không thể hủy!\"\r\n"
					+ "}";
			break;
			
		// pendding => sai user/pass
		case "199900009":
			response = "{\r\n"
					+ "  \"code\": \"1\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"idHoaDon\": \""+billId+"\",\r\n"
					+ "    \"ngayThanhToan\": \"/Date(1547485200000+0700)/\",\r\n"
					+ "    \"ngayThanhToanStr\": \"2019-03-29\",\r\n"
					+ "    \"maGiaoDich\": \""+maGiaoDich+"\",\r\n"
					+ "    \"taiKhoan\": \"quocTMs\"\r\n"
					+ "  }\r\n"
					+ "}";
			break;
			
		default:
			break;
		}
		return response;
	}
	
	public static String emulatorCancel(String customerId, String billId) {
		String code ="";
		switch (customerId) {
		
		
		case "1999000054":
			code = "{\r\n"
					+ "  \"code\": \"3\",\r\n"
					+ "  \"message\": \"Địa chỉ IP không đúng\"\r\n"
					+ "}";
			break;
		case "1999000055":
			code = "{\r\n"
					+ "  \"code\": \"6\",\r\n"
					+ "  \"message\": \"Không được hủy gạch nợ hóa đơn này vì không phải là user đã thanh toán\"\r\n"
					+ "}";
			break;
		case "1999000056":
			code = "{\r\n"
					+ "  \"code\": \"7\",\r\n"
					+ "  \"message\": \"Hóa đơn này đã được kê khai ngân hàng nên không hủy được\"\r\n"
					+ "}";
			break;
		case "1999000057":
			code = "{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Chào b Thơưng nhé\"\r\n"
					+ "}";
			break;
		case "1999000065":
			code = "{\r\n"
					+ "  \"code\": \"8\",\r\n"
					+ "  \"message\": \"Hóa đơn đã quá 24h thanh toán. Bạn không thể hủy bằng dịch vụ này. STUPID!\"\r\n"
					+ "}";
			break;
			
		case "1999000058":
			try {
				Thread.sleep(8 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			code = "{\r\n"
					+ "  \"code\": \"1999\",\r\n"
					+ "  \"message\": \"Chào b Thơưng nhé\"\r\n"
					+ "}";
			break;
		case "1999000059":
		
		default:
			break;
		}

		return code;
	}

}
