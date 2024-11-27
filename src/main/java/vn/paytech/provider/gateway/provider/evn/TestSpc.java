package vn.paytech.provider.gateway.provider.evn;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.RestException;

public class TestSpc {
	
	public static String emulatorQuery(String customerId) {
		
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
					+ "                \"HOADON_ID\": 1425168699,\r\n"
					+ "                \"SO_TIEN\": 38018,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            },\r\n"
					+ "            {\r\n"
					+ "                \"KY_HIEU\": \"240810VC\",\r\n"
					+ "                \"THANG\": 8,\r\n"
					+ "                \"NAM\": 2024,\r\n"
					+ "                \"HOADON_ID\": 1425168810,\r\n"
					+ "                \"SO_TIEN\": 3205,\r\n"
					+ "                \"NGAY_PHANH\": \"02/09/2024 00:00:00\"\r\n"
					+ "            }\r\n"
					+ "        ]\r\n"
					+ "    },\r\n"
					+ "    \"TRANGTHAI\": 0\r\n"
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
			if (billId.endsWith("1425168699")) {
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
			if (billId.endsWith("1425168699")) {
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
		case "PB10000008":
		case "PB10000009":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			
			
		case "PB10000006":
		case "PB10000007":
			response="{\r\n"
					+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
					+ "    \"TRANGTHAI\": -1\r\n"
					+ "}";
			break;
			
		
		
		case "PB100000010":
			if (billId.endsWith("1425168699")) {
				response="{\r\n"
						+ "    \"MA_GIAODICH\": \""+maGiaodich+"\",\r\n"
						+ "    \"TRANGTHAI\": 0\r\n"
						+ "}";
			}else {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			}
			
			break;
			
		case "PB100000012":
		case "PB100000013":
		case "PB100000014":
		case "PB100000015":
		case "PB100000016":
			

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
			if (billId.endsWith("1425168699")) {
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
			

		default:
			break;
		}
		
		return response;
	}

}
