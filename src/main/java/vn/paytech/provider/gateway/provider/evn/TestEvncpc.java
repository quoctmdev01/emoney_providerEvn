package vn.paytech.provider.gateway.provider.evn;

public class TestEvncpc {
	
	public static String emulatorCpc(String url, String customerId) {
		String response ="";
		
		if(url.endsWith("bankrequest")) {
			response = emulatorQuery(customerId);
		}
		
		return response;
	
	}
	
	
	public static String emulatorQuery(String customerId) {
		
		String response ="";
		switch (customerId) {
		case "PC10II0000100":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PQ1100\",\r\n"
					+ "      \"MASOTHUEKH\": \"-\",\r\n"
					+ "      \"PHIEN\": \"_\",\r\n"
					+ "      \"SOGHICSCMIS\": \"-\",\r\n"
					+ "      \"DANHSO\": \"_\",\r\n"
					+ "      \"SOCONGTO\": \"-\",\r\n"
					+ "      \"NGANHNGHE\": \" \",\r\n"
					+ "      \"DIENTHOAI\": \".\"\r\n"
					+ "    },\r\n"
					+ "    \"HoaDon\": [\r\n"
					+ "      {\r\n"
					+ "        \"MAHD\": \"23031\",\r\n"
					+ "        \"SOTIEN\": 200000,\r\n"
					+ "        \"SOTIENEnc\": \"wdvHcJrnhVG8DCHF+xZWuQ==\",\r\n"
					+ "        \"MOTA\": \"03/23(1): 159049\",\r\n"
					+ "        \"TUNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"DENNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"GIABIEU\": \"\",\r\n"
					+ "        \"HOADONID\": 1288771924,\r\n"
					+ "        \"SOHO\": 0\r\n"
					+ "      }\r\n"
					+ "    ],\r\n"
					+ "    \"TienDichVu\": [\r\n"
					+ "      {\r\n"
					+ "        \"MADL\": \"PQ1100\",\r\n"
					+ "        \"HOADONID\": 2065924,\r\n"
					+ "        \"LOAI_HDON\": \"DC\",\r\n"
					+ "        \"TEN_LOAI_HDON\": \"Phi dong cat dien\",\r\n"
					+ "        \"NGAY_PSINH\": \"2021-11-26T00:00:00\",\r\n"
					+ "        \"SO_TIEN\": 10000,\r\n"
					+ "        \"SOTIENEnc\": \"AdZ2vniptWU2GPN7m1uupw==\"\r\n"
					+ "      }\r\n"
					+ "    ]\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;

		default:
			break;
		}
		
		return response;
		
	}

}
