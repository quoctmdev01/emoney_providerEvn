package vn.paytech.provider.gateway.provider.evn;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.RestException;

public class TestSpc {
	private static int test1 =0;
	private static int test2 =0;
	private static int test3 =0;
	
	private static int test4 =0;
	private static int test5 =0;
	
	private static int test6 =0;
	private static int test7 =0;
	private static int test8 =0;
	private static int test9 =0;
	private static int test10 =0;
	private static int test11 =0;
	private static int test12 =0;
	private static int test13 =0;
	private static int test14 =0;
	private static int test15 =0;
	private static int test16 =0;
	private static int test17 =0;
	private static int test18 =0;
	private static int test19 =0;
	private static int test20 =0;
	private static int test21 =0;
	private static int test22 =0;
	private static int test23 =0;
	private static int test24 =0;
	private static int test25 =0;
	private static int test26 =0;
	private static int test27 =0;
	
	private static int test28 =0;
	private static int test29 =0;
	private static int test30 =0;

	
	public static String emulatorQuery(String customerId) {
		try {
			Thread.sleep(2000); 
		} catch (InterruptedException e) {
		}
		
		String response ="";
		
		switch (customerId) {
		case "PB10000001":
		case "PB10000002":
		case "PB10000003":
		case "PB10000004":
		case "PB10000005":
		case "PB10000006":
		case "PB10000007":
		case "PB10000008":
		case "PB10000009":
		case "PB100000010":
		case "PB100000012":
		case "PB100000013":
		case "PB100000014":
		case "PB100000015":
		case "PB100000016":
			
		case "PB100000044":
		case "PB100000045":
		case "PB100000046":
		case "PB100000047":
		case "PB100000048":
		case "PB100000049":
		case "PB100000050":
		case "PB100000051":
			
		case "PB100000081":
		case "PB100000082":
		case "PB100000083":
			
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0101\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810TD\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810VC\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168810,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANGTHAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB100000017":
		case "PB100000018":
		case "PB100000019":
		case "PB100000020":
		case "PB100000021":
		case "PB100000022":
		case "PB100000023":
		case "PB100000024":
		case "PB100000025":
		case "PB100000026":
		case "PB100000027":
		case "PB100000028":
		case "PB100000029":
		case "PB100000030":
		case "PB100000031":
		case "PB100000032":
		case "PB100000033":
		case "PB100000034":
			
		
			
		case "PB100000084":
		case "PB100000085":
		case "PB100000086":
		case "PB100000087":
		case "PB100000088":
		case "PB100000089":
		case "PB100000090":
			
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0101\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810TD\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810VC\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168810,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240710TD\",\r\n"
					+ "                \"THANG\": 7,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168811,\r\n"
					+ "                \"SO_TIEN\": 3000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANGTHAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB100000035":
		case "PB100000036":
		case "PB100000037":
		case "PB100000038":
		case "PB100000039":
		case "PB100000040":
		case "PB100000041":
		case "PB100000042":
		case "PB100000043":
		case "PB100000079":
		case "PB100000080":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0101\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810TD\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANGTHAI\": 0\r\n"
					+ "}";
			break;
			
			
		case "PB100000076":
		case "PB100000077":
			response = "{\"THONGTIN_KHACHHANG\":\"Không tìm thấy thông tin khách hàng, hoặc đối tác chưa ký hợp đồng thanh toán với điện lực\",\"TRANGTHAI\":1}";
			break;
			
		case "PB100000078":
			response = "{\"THONGTIN_KHACHHANG\":\"Không tìm thấy thông tin khách hàng, hoặc đối tác chưa ký hợp đồng thanh toán với điện lực\",\"TRANGTHAI\":123123}";
			break;
			
		case "PB01000000055":
		case "PB02000000055":
		case "PB19000000055":
		case "PB08050059152":
			response = "{\"TRANG_THAI\":2}";
			break;
			
		case "PB0500000083":
			
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
//					+ "            {\r\n"
//					+ "                \"KY_HIEU\": \"250310TD\",\r\n"
//					+ "                \"THANG\": 3,\r\n"
//					+ "                \"NAM\": 2025,\r\n"
//					+ "                \"HOADON_ID\": 25168699,\r\n"
//					+ "                \"SO_TIEN\": 38018,\r\n"
//					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
//					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"211110CD\",\r\n"
					+ "                \"THANG\": 11,\r\n"
					+ "                \"NAM\": 2021,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB100000052":
		case "PB100000053":
		case "PB100000054":
		case "PB100000055":
		case "PB100000056":
		case "PB100000057":
		case "PB100000058":
		case "PB100000059":
		case "PB100000060":
		case "PB100000061":
		case "PB100000062":
		case "PB100000063":
		case "PB100000064":
		case "PB100000065":
		case "PB100000066":
		case "PB100000067":
		case "PB100000068":
		case "PB100000069":
		case "PB100000070":
		case "PB100000071":
		case "PB100000072":
		case "PB100000073":
		case "PB100000074":
		case "PB100000075":
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			
			break;
			
		case "PB0500000111":
			if (test19 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":2}";
			}
			test19++;
			break;
			
		case "PB0500000112":
			if (test20 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 300000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":99}";
			}
			test20++;
			break;
			
		case "PB0500000113":
			if (test21 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 750000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 1450000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test21++;
			break;
			
		case "PB05000001120":
			if (test24 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 750000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test24++;
			break;
			
		case "PB05000001121":
			if (test25 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 750000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test25++;
			break;
			
		case "PB0500000122":
			if (test26 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":99}";
			}
			test26++;
			break;
			
		case "PB0500000123":
			if (test27 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":99}";
			}
			test27++;
			break;
			
		case "PB0500000124":
			if (test28 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test28++;
			break;
			
		case "PB0500000125":
			if (test29 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":2}";
			}
			test29++;
			break;
			
		case "PB0500000126":
			if (test30 < 2) {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"250510TD\",\r\n"
						+ "                \"THANG\": 5,\r\n"
						+ "                \"NAM\": 2025,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 500000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response = "{\"TRANG_THAI\":99}";
			}
			test30++;
			break;
			
		case "PB0500000127":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3000000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
		
		break;
		
		case "PB0500000128":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 5000000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
		
		break;
		
		case "PB0500000129":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 5100000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
		
		break;
			
		case "PB0500000114":
		case "PB0500000115":
		case "PB0500000116":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 300000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000117":
		case "PB0500000118":
		case "PB0500000119":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 750000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000120":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 500000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000121":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 300000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000084":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250310TD\",\r\n"
					+ "                \"THANG\": 3,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250410CL\",\r\n"
					+ "                \"THANG\": 4,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000085":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250310TD\",\r\n"
					+ "                \"THANG\": 3,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250410CL\",\r\n"
					+ "                \"THANG\": 4,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250610TD\",\r\n"
					+ "                \"THANG\": 6,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 4105661,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250710TD\",\r\n"
					+ "                \"THANG\": 7,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 4105622,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000086":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250310TD\",\r\n"
					+ "                \"THANG\": 3,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250610TD\",\r\n"
					+ "                \"THANG\": 6,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 4105661,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250710TD\",\r\n"
					+ "                \"THANG\": 7,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 4105622,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250410CL\",\r\n"
					+ "                \"THANG\": 4,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510DC\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000087":
		case "PB0500000090":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240710TD\",\r\n"
					+ "                \"THANG\": 7,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 10000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810TD\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 4105661,\r\n"
					+ "                \"SO_TIEN\": 12000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"241110TD\",\r\n"
					+ "                \"THANG\": 11,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 4105622,\r\n"
					+ "                \"SO_TIEN\": 11000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810DC\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 13000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240910VC\",\r\n"
					+ "                \"THANG\": 9,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 4000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"241010DD\",\r\n"
					+ "                \"THANG\": 10,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 41056001,\r\n"
					+ "                \"SO_TIEN\": 5000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000089":
			if (test17 % 2 !=0) {
				response = "{\"THONGTIN_KHACHHANG\":\"Không tìm thấy thông tin khách hàng, hoặc đối tác chưa ký hợp đồng thanh toán với điện lực\",\"TRANGTHAI\":123123}";
			}else {
				response="{\r\n"
						+ "    \"THONGTIN_KHACHHANG\": {\r\n"
						+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
						+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
						+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
						+ "        \"DANHSACH_HOADON\": [\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"240710TD\",\r\n"
						+ "                \"THANG\": 7,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 25168699,\r\n"
						+ "                \"SO_TIEN\": 10000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            },\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"240810TD\",\r\n"
						+ "                \"THANG\": 8,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 4105661,\r\n"
						+ "                \"SO_TIEN\": 12000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            },\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"241110TD\",\r\n"
						+ "                \"THANG\": 11,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 4105622,\r\n"
						+ "                \"SO_TIEN\": 11000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            },\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"240810DC\",\r\n"
						+ "                \"THANG\": 8,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 1532738271,\r\n"
						+ "                \"SO_TIEN\": 13000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            },\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"240910VC\",\r\n"
						+ "                \"THANG\": 9,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 410566,\r\n"
						+ "                \"SO_TIEN\": 4000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            },\r\n"
						+ "            {\r\n"
						+ "                \"KY_HIEU\": \"241010DD\",\r\n"
						+ "                \"THANG\": 10,\r\n"
						+ "                \"NAM\": 2024,\r\n"
						+ "                \"HOADON_ID\": 41056001,\r\n"
						+ "                \"SO_TIEN\": 5000,\r\n"
						+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
						+ "            }\r\n"
						+ "        ]\r\n"
						+ "    },\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test17++;
			break;
			
		case "PB0500000088":
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250310TD\",\r\n"
					+ "                \"THANG\": 3,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 25168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250410TD\",\r\n"
					+ "                \"THANG\": 4,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510CL\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 410566,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500010090":
			
			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 1500000000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500010091":

			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 200000000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;

		case "PB0500010092":

			response="{\r\n"
					+ "    \"THONGTIN_KHACHHANG\": {\r\n"
					+ "        \"MA_DVIQLY\": \"PB0500\",\r\n"
					+ "        \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "        \"TEN_KHACHHANG\": \"Công ty TNHH Đầu Tư Đại Nam\",\r\n"
					+ "        \"DIA_CHI\": \" 49B/7/3-T476, Kp.Phú Xuân, P.Tân Phú, TP.Đồng Xoài, tỉnh Bình Phước\",\r\n"
					+ "        \"DANHSACH_HOADON\": [\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"250510TD\",\r\n"
					+ "                \"THANG\": 5,\r\n"
					+ "                \"NAM\": 2025,\r\n"
					+ "                \"HOADON_ID\": 1532738271,\r\n"
					+ "                \"SO_TIEN\": 300000000,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
		
		default:
			break;
		}
		
		return response;
	}
	
	
	public static String emulatorPay(String customerId, String maGiaodich, String billId) {
		
		
		String response ="";
		
		switch (customerId) {
		case "PB10000001":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 4\r\n"
						+ "}";
			}
			
			break;
			
			
		case "PB10000002":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": -1\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 4\r\n"
						+ "}";
			}
			
			break;
			
		case "PB10000003":
		case "PB100000017":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANGTHAI\": -1\r\n"
					+ "}";
			break;
			
		case "PB10000004":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANGTHAI\": -1\r\n"
					+ "}";
			break;
			
		case "PB10000005":
		case "PB10000009":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			
			
		case "PB10000006":
		case "PB10000007":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANGTHAI\": -1\r\n"
					+ "}";
			break;
			
		case "PB100000080":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANGTHAI\": 1123123\r\n"
					+ "}";
			break;
			
		
		
		case "PB100000010":
		case "PB10000008":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}
			
			break;
			
		case "PB100000018":
		case "PB100000033":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 4\r\n"
						+ "}";
			}
			
			break;
			
		case "PB100000019":
			
		case "PB100000035":
		case "PB100000036":
		case "PB100000037":
		case "PB100000038":
		case "PB100000039":
		case "PB100000040":
		case "PB100000041":
		case "PB100000042":
		case "PB100000043":
			
		case "PB100000044":
		case "PB100000045":
		case "PB100000046":
		case "PB100000047":
		case "PB100000048":
		case "PB100000049":
		case "PB100000050":
		case "PB100000051":
			
		case "PB100000052":
		case "PB100000053":
		case "PB100000054":
		case "PB100000055":
		case "PB100000056":
		case "PB100000057":
		case "PB100000058":
		case "PB100000059":
		case "PB100000060":
		case "PB100000061":
		case "PB100000062":
		case "PB100000063":
		case "PB100000064":
		case "PB100000065":
		case "PB100000066":
		case "PB100000067":
		case "PB100000068":
		case "PB100000069":
		case "PB100000070":
		case "PB100000071":
		case "PB100000072":
		case "PB100000073":
		case "PB100000074":
		case "PB100000075":
			
		case "PB100000079":
			
		case "PB100000084":
		case "PB100000085":
		case "PB100000086":
		case "PB100000087":
		case "PB100000088":
		case "PB100000089":
		case "PB100000090":
		case "PB0500000083":
		case "PB0500000084":
		case "PB0500000085":
		case "PB0500000086":
		case "PB0500000087":
		case "PB0500000088":
		case "PB0500000089":
			
		case "PB0500010090":
		case "PB0500010091":
		case "PB0500010092":
		case "PB0500000114":
		case "PB0500000115":
			
		case "PB0500000129":
		case "PB0500000127":
		case "PB0500000128":
		
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANG_THAI\": 0\r\n"
					+ "}";
			break;
			
		case "PB0500000116":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANG_THAI\": 3\r\n"
					+ "}";
			break;
			
		case "PB0500000117":
			
			if (test22 > 1) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 7\r\n"
						+ "}";
			}

			test22++;
			break;
			
		case "PB0500000118":
			if (test23 > 1) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 3\r\n"
						+ "}";
			}

			test23++;
			break;
			
		case "PB0500000119":
		case "PB0500000121":
		case "PB0500000120":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANG_THAI\": 999\r\n"
					+ "}";
			break;
			
		case "PB100000020":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 4\r\n"
						+ "}";
			}
			
			break;

		case "PB100000021":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": -1\r\n"
						+ "}";
			}
			
			break;
			
		case "PB100000022":
		case "PB100000023":
		case "PB100000024":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}
			
			break;
			
		case "PB100000025":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 4\r\n"
						+ "}";
			}
			
			break;
			
		case "PB100000026":
		case "PB100000027":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": -1\r\n"
						+ "}";
			}
			break;
			
		case "PB100000028":
		case "PB100000029":
		case "PB100000030":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": -1\r\n"
						+ "}";
			}
			break;
			
		case "PB100000031":
		case "PB100000032":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}
			break;
			
		case "PB100000034":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else if(billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			break;
			
			
			
		case "PB100000012":
		case "PB100000013":
		case "PB100000014":
		case "PB100000015":
		case "PB100000016":
			
			
		case "PB100000081":
		case "PB100000082":
		case "PB100000083":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}
			break;
			
		case "PB0500000090":
			if (test18 ==0) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 4\r\n"
						+ "}";
				
			}else{
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANG_THAI\": 0\r\n"
						+ "}";
			}
			test18++;
			break;
			
			

		default:
			break;
		}
		
		return response;
	}
	
	public static String emulatorInquiry(String customerId, String maGiaodich, String billId) {
		
		String response ="";
		
		switch (customerId) {
		
		case "PB10000003":
		case "PB10000006":
		case "PB10000008":
		case "PB100000026":
		case "PB100000028":
		case "PB100000029":
		case "PB100000032":
				response ="{\r\n"
						+ "    \"DANHSACH_GIAODICH\": [\r\n"
						+ "        {\r\n"
						+ "            \"MA_DVIQLY\": \"PB0601\",\r\n"
						+ "            \"BANK_ID\": \"970482\",\r\n"
						+ "            \"MA_GDICH\": \""+maGiaodich+"\",\r\n"
						+ "            \"MA_HUY_GDICH\": \"DUOCLV_HUY_191010TD\",\r\n"
						+ "            \"NGAY_GDICH\": \"23/11/2024 13:35:38\",\r\n"
						+ "            \"NGAY_HUY_GDICH\": \"22/09/2024 21:37:00\",\r\n"
						+ "            \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "            \"TEN_KHANG\": \"Công ty Cổ phần Viễn thông Di động Toàn Cầu\",\r\n"
						+ "            \"DCHI_KHANG\": \"Số 280B Lạc Long Quân, phường Bưởi, quận Tây Hồ, thành phố Hà Nội, Việt Nam.\",\r\n"
						+ "            \"ID_HDON\": "+billId+",\r\n"
						+ "            \"KY\": 1,\r\n"
						+ "            \"THANG\": 11,\r\n"
						+ "            \"NAM\": 2019,\r\n"
						+ "            \"LOAI_HDON\": \"DC\",\r\n"
						+ "            \"SO_TIEN\": 107800\r\n"
						+ "        }\r\n"
						+ "    ],\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			
			break;
			
		case "PB100000023":
			if (billId.endsWith("25168811")) {
				response ="{\r\n"
						+ "    \"DANHSACH_GIAODICH\": [\r\n"
						+ "        {\r\n"
						+ "            \"MA_DVIQLY\": \"PB0601\",\r\n"
						+ "            \"BANK_ID\": \"970482\",\r\n"
						+ "            \"MA_GDICH\": \""+maGiaodich+"\",\r\n"
						+ "            \"MA_HUY_GDICH\": \"DUOCLV_HUY_191010TD\",\r\n"
						+ "            \"NGAY_GDICH\": \"23/11/2024 13:35:38\",\r\n"
						+ "            \"NGAY_HUY_GDICH\": \"22/09/2024 21:37:00\",\r\n"
						+ "            \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
						+ "            \"TEN_KHANG\": \"Công ty Cổ phần Viễn thông Di động Toàn Cầu\",\r\n"
						+ "            \"DCHI_KHANG\": \"Số 280B Lạc Long Quân, phường Bưởi, quận Tây Hồ, thành phố Hà Nội, Việt Nam.\",\r\n"
						+ "            \"ID_HDON\": "+billId+",\r\n"
						+ "            \"KY\": 1,\r\n"
						+ "            \"THANG\": 11,\r\n"
						+ "            \"NAM\": 2019,\r\n"
						+ "            \"LOAI_HDON\": \"DC\",\r\n"
						+ "            \"SO_TIEN\": 107800\r\n"
						+ "        }\r\n"
						+ "    ],\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			break;
			
			
			
			
			
			
			
			
			
		case "PB10000007":
		
		case "PB10000009":
		case "PB100000010":
		case "PB100000012":
		case "PB100000013":
		case "PB100000014":
		case "PB100000015":
		case "PB100000016":
			
			
		case "PB100000081":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			
		case "PB100000082":
			response ="{\r\n"
					+ "    \"DANHSACH_GIAODICH\": [\r\n"
					+ "        {\r\n"
					+ "            \"MA_DVIQLY\": \"PB0601\",\r\n"
					+ "            \"BANK_ID\": \"970482\",\r\n"
					+ "            \"MA_GDICH\": \""+maGiaodich+"\",\r\n"
					+ "            \"MA_HUY_GDICH\": \"DUOCLV_HUY_191010TD\",\r\n"
					+ "            \"NGAY_GDICH\": \"23/11/2024 13:35:38\",\r\n"
					+ "            \"NGAY_HUY_GDICH\": \"22/09/2024 21:37:00\",\r\n"
					+ "            \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "            \"TEN_KHANG\": \"Công ty Cổ phần Viễn thông Di động Toàn Cầu\",\r\n"
					+ "            \"DCHI_KHANG\": \"Số 280B Lạc Long Quân, phường Bưởi, quận Tây Hồ, thành phố Hà Nội, Việt Nam.\",\r\n"
					+ "            \"ID_HDON\": "+billId+",\r\n"
					+ "            \"KY\": 1,\r\n"
					+ "            \"THANG\": 11,\r\n"
					+ "            \"NAM\": 2019,\r\n"
					+ "            \"LOAI_HDON\": \"DC\",\r\n"
					+ "            \"SO_TIEN\": 107800\r\n"
					+ "        }\r\n"
					+ "    ],\r\n"
					+ "    \"TRANGTHAI\": 0\r\n"
					+ "}";
		
		break;
		case "PB100000083":
	
				response="{\r\n"
						+ "    \"DANHSACH_GIAODICH\": [],\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			
			break;
			

		default:
			break;
		}
		
		return response;
	}
	
	
	public static String emulatorCancel(String customerId, String billId, String transactionCodeCancel) {
		String response ="";
		switch (customerId) {
		case "PB100000035":
			response="{\r\n"
					+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;

			
		case "PB100000036":
			response="{\r\n"
					+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;

		case "PB100000037":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			
		case "PB100000038":
			if (test1 ==0) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			test1++;
			break;
			
			
		case "PB100000039":
			if (test2 ==0) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 7\r\n"
						+ "}";
			}
			test2++;
			break;
			
		case "PB100000040":
			if (test3 ==0) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 123123\r\n"
						+ "}";
			}
			test3++;
			break;
			
		case "PB100000044":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 123123\r\n"
						+ "}";
			}
			break;
			
		case "PB100000045":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 7\r\n"
						+ "}";
			}
			break;
			
			
			
		case "PB100000046":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				if (test4 == 0) {
					test4++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 0\r\n"
							+ "}";
				}
				
			}
			break;
			
		case "PB100000047":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				if (test5 == 0) {
					test5++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 123123\r\n"
							+ "}";
				}
			}
			break;
			
		case "PB100000048":
			response="{\r\n"
					+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;
			
		case "PB100000049":
			response="{\r\n"
					+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
					+ "    \"TRANGTHAI\": 123123\r\n"
					+ "}";
			break;
			
		case "PB100000050":
			if (billId.endsWith("25168699")) {
				if (test16 == 0) {
					test16++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 0\r\n"
							+ "}";
				}
			}
			break;
			
		case "PB100000051":
			if (billId.endsWith("25168699")) {
				if (test6 == 0) {
					test6++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 7\r\n"
							+ "}";
				}
			}
			break;
			
			
		case "PB100000052":
			if (billId.endsWith("25168811")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 7\r\n"
						+ "}";
			}
		break;
			
		case "PB100000053":
			if (billId.endsWith("25168699")) {
				if (test7 == 0) {
					test7++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 0\r\n"
							+ "}";
				}
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 3\r\n"
						+ "}";
			}
			break;
			
		case "PB100000054":
			if (billId.endsWith("25168699")) {
				if (test8 == 0) {
					test8++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 3\r\n"
							+ "}";
				}
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 3\r\n"
						+ "}";
			}
			break;
			
		case "PB100000055":
			if (billId.endsWith("25168699")) {
				if (test9 == 0) {
					test9++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 123123\r\n"
							+ "}";
				}
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 3\r\n"
						+ "}";
			}
			break;
			
		case "PB100000056":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 3\r\n"
						+ "}";
			}
			break;
			
		case "PB100000057":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				if (test10 == 0) {
					test10++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 0\r\n"
							+ "}";
				}
			}
			
			else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			break;
			
		case "PB100000058":
			
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				if (test11 == 0) {
					test11++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 3\r\n"
							+ "}";
				}
			}
			
			else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			break;
			
		case "PB100000059":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				if (test12 == 0) {
					test12++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 123123\r\n"
							+ "}";
				}
				
			}
			
			else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			break;
		case "PB100000060":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 3\r\n"
						+ "}";
			}
			break;
			
		case "PB100000061":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			else {
				if (test13 == 0) {
					test13++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 3\r\n"
							+ "}";
				}
			}
			break;
			
		case "PB100000062":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			else {
				if (test14 == 0) {
					test14++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 123123\r\n"
							+ "}";
				}
				
			}
			break;
		case "PB100000063":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			else {
				if (test15 == 0) {
					test15++;
					throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
				}else {
					response="{\r\n"
							+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
							+ "    \"TRANGTHAI\": 0\r\n"
							+ "}";
				}
			}
			break;
		case "PB100000064":
			if (billId.endsWith("25168699")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			else if (billId.endsWith("25168810")) {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			
			else {
				response="{\r\n"
						+ "    \"MA_HUY_GD\": \""+transactionCodeCancel+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}
			break;
			
		case "PB100000065":
		case "PB100000066":
		case "PB100000067":
		case "PB100000068":
		case "PB100000069":
		case "PB100000070":
		case "PB100000071":
		case "PB100000072":
		case "PB100000073":
		case "PB100000074":
		case "PB100000075":
			
			break;
			
			
			
			
		case "PB100000041":
		case "PB100000042":
		case "PB100000043":
			
		default:
			break;
		}
		
		return response;
		
	}
	
	public static String emulatorRegister(String customerId) {
		String response ="";
		switch (customerId) {
		case "PB100000035":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;
		}
		return response;
	}
	
	public static String emulatorUnsubribe(String customerId) {
		String response ="";
		switch (customerId) {
		case "PB100000036":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;
			
		case "PB100000084":
		case "PB100000085":
		case "PB100000087":
		case "PB100000088":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": -1\r\n"
					+ "}";
			break;
			
		
		case "PB100000086":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": 7\r\n"
					+ "}";
			break;
		
		
		case "PB100000089":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": 2\r\n"
					+ "}";
			break;
		case "PB100000090":
			response="{\r\n"
					+ "    \"MA_KHANG\": \""+customerId+"\",\r\n"
					+ "    \"TRANGTHAI\": 2\r\n"
					+ "}";
			break;
			
			
			
		}
		return response;
	}
	

}
