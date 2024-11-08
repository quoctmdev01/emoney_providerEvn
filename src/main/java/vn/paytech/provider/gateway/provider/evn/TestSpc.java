package vn.paytech.provider.gateway.provider.evn;

public class TestSpc {
	
	public static String emulatorQuery(String customerId) {
		
		String response ="";
		
		switch (customerId) {
		case "PB10000001":
			response="{\r\n"
					+ "  \"BANK_ID\": \"123456\",\r\n"
					+ "  \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "  \"THONGTIN_KHACHHANG\": {\r\n"
					+ "    \"MA_THANHTOAN\": \""+customerId+"\",\r\n"
					+ "    \"TEN_KHACHHANG\": \"Nguyen Van A\",\r\n"
					+ "    \"DIA_CHI\": \"123 Le Loi, District 1, Ho Chi Minh City\",\r\n"
					+ "    \"MA_DVIQLY\": \"PC_HCMC\"\r\n"
					+ "  },\r\n"
					+ "  \"DANHSACH_HOADON\": [\r\n"
					+ "    {\r\n"
					+ "      \"KY_HIEU\": \"240810TD\",\r\n"
					+ "      \"HOADON_ID\": 1001,\r\n"
					+ "      \"SO_TIEN\": 150000,\r\n"
					+ "      \"THANG\": 11,\r\n"
					+ "      \"NAM\": 2024\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"KY_HIEU\": \"240820VC\",\r\n"
					+ "      \"HOADON_ID\": 1002,\r\n"
					+ "      \"SO_TIEN\": 200000,\r\n"
					+ "      \"THANG\": 12,\r\n"
					+ "      \"NAM\": 2024\r\n"
					+ "    }\r\n"
					+ "  ]\r\n"
					+ "}";
			break;

		default:
			break;
		}
		
		return response;
	}

}
