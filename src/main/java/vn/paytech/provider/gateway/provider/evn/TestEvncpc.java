package vn.paytech.provider.gateway.provider.evn;


public class TestEvncpc {
	
	private static int test1 = 0;
	private static int test2 = 0;
	private static int test3 = 0;
	
	private static int test4 = 0;
	private static int test5 = 0;
	private static int test6 = 0;
	
	public static int emulatorStatusCpc(String url, String customerId, String idHoadon) {
		int response = 200;
		
		if (url.endsWith("bankconfirm")) {
			switch (customerId) {
			case "PC10II0000150":
				if (idHoadon.equals("1288771924")) {
					response = 610;
				}else if(idHoadon.equals("1288771925")) {
					
				}
				
				break;
				
			case "PC10II0000157":
				if (idHoadon.equals("1288771924")) {
					
				}else if(idHoadon.equals("1288771925")) {
					response = 610;
				}
				
				break;
			case "PC10II0000158":
				if (idHoadon.equals("1288771924")) {
					
				}else if(idHoadon.equals("1288771925")) {
					response = 610;
				}
				
				break;
			case "PC10II0000159":
				if (idHoadon.equals("1288771924")) {
					
				}else if(idHoadon.equals("1288771925")) {
					response = 610;
				}
				
				break;
				
			case "PC10II0000165":
				response = 610;
				break;

			default:
				break;
			}
		}
		
		if (url.endsWith("bankcancel")) {
			switch (customerId) {
			case "PC10II0000167":
				response = 610;
				break;
			default:
				break;

			}
		}
		
		return response;
	
	}
	
	public static String emulatorCpc(String url, String customerId, String idHoadon) {
		String response ="";
		
		if(url.endsWith("bankrequest")) {
			response = emulatorQuery(customerId);
		}
		
		if(url.endsWith("bankconfirm")) {
			response = emulatorConfirm(customerId, idHoadon);
		}
		
		if(url.endsWith("bankcheckconfirm")) {
			response = emulatorCheckConfirm(customerId, idHoadon);
		}
		
		if(url.endsWith("bankcancel")) {
			response = emulatorCancel(customerId, idHoadon);
		}
		
		if(url.endsWith("bankrequest_tiendatcoc")) {
			response = emulatorGetTienDatCoc(customerId);
		}
		
		
		return response;
	
	}
	
	
	public static String emulatorQuery(String customerId) {
		
		String response ="";
		switch (customerId) {
		case "PC10II0000112":
			
		case "PC10II0000143":
		case "PC10II0000144":
		case "PC10II0000145":
		case "PC10II0000146":
		case "PC10II0000147":
		case "PC10II0000148":
		case "PC10II0000149":
		case "PC10II0000150":
		case "PC10II0000151":
		case "PC10II0000152":
		case "PC10II0000153":
		case "PC10II0000154":
		case "PC10II0000155":
		case "PC10II0000156":
		case "PC10II0000157":
		case "PC10II0000158":
		case "PC10II0000159":
		case "PC10II0000160":
		case "PC10II0000161":
		case "PC10II0000162":
			
		case "PC10II0000168":
		case "PC10II0000169":
		case "PC10II0000170":
		case "PC10II0000171":
		case "PC10II0000172":
		case "PC10II0000173":
		case "PC10II0000174":
			
		case "PC10II0000176":
		case "PC10II0000177":
		case "PC10II0000178":
		case "PC10II0000179":
		case "PC10II0000180":
		case "PC10II0000181":
		case "PC10II0000182":
			
		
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
					+ "      },\r\n"
					+ "      {\r\n"
					+ "        \"MAHD\": \"23041\",\r\n"
					+ "        \"SOTIEN\": 300000,\r\n"
					+ "        \"SOTIENEnc\": \"wdvHcJrnhVG8DCHF+xZWuQ==\",\r\n"
					+ "        \"MOTA\": \"04/23(1): 159049\",\r\n"
					+ "        \"TUNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"DENNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"GIABIEU\": \"\",\r\n"
					+ "        \"HOADONID\": 1288771925,\r\n"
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
			
			
		case "PC02II0000102":
		case "PC03II0000102":
		case "PP11II0000102":
		case "PC06II0000102":
		case "PC10II0000102":
		case "PC12II0000102":
		case "PQ03II0000102":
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
					+ "      },\r\n"
					+ "      {\r\n"
					+ "        \"MAHD\": \"23041\",\r\n"
					+ "        \"SOTIEN\": 300000,\r\n"
					+ "        \"SOTIENEnc\": \"wdvHcJrnhVG8DCHF+xZWuQ==\",\r\n"
					+ "        \"MOTA\": \"04/23(1): 159049\",\r\n"
					+ "        \"TUNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"DENNGAY\": \"0001-01-01T00:00:00\",\r\n"
					+ "        \"GIABIEU\": \"\",\r\n"
					+ "        \"HOADONID\": 1288771925,\r\n"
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
			
		case "PC01AA0000102":
		case "PC02AA0000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PC02AA\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PC03AA0000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PC03AA\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PP01000000102":
		case "PC05AA0000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PP0100\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PC06000000102":
		case "PC11000000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PC0600\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PC07000000102":
		case "PC10AA00000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PC10AA\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PC08000000102":
		case "PC12AA0000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PC12AA\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PB18000000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PB1800\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		case "PQ12000000102":
			response ="{\r\n"
					+ "  \"data\": {\r\n"
					+ "    \"KhachHang\": {\r\n"
					+ "      \"MAKH\": \""+customerId+"\",\r\n"
					+ "      \"TENKH\": \"Cao Văn Thạch\",\r\n"
					+ "      \"DIACHIKH\": \" Yên Hòa, T.T Cam Đức, huyện Cam Lâm\",\r\n"
					+ "      \"MADL\": \"PQ1200\",\r\n"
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
					+ "    \"TienDichVu\": []\r\n"
					+ "  },\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000100":
		case "PC10II0000113":
		case "PC10II0000114":
		case "PC10II0000115":
		case "PC10II0000116":
		case "PC10II0000117":
		case "PC10II0000118":
		case "PC10II0000119":
		case "PC10II0000120":
		case "PC10II0000121":
		case "PC10II0000122":
		case "PC10II0000123":
		case "PC10II0000124":
		case "PC10II0000125":
		case "PC10II0000126":
		case "PC10II0000127":
		case "PC10II0000128":
		case "PC10II0000129":
		case "PC10II0000130":
		case "PC10II0000131":
		case "PC10II0000132":
		case "PC10II0000133":
		case "PC10II0000134":
		case "PC10II0000135":
			
		case "PC10II0000136":
		case "PC10II0000137":
		case "PC10II0000138":
		case "PC10II0000139":
		case "PC10II0000140":
		case "PC10II0000141":
		case "PC10II0000142":
			
		case "PC10II0000163":
		case "PC10II0000164":
		case "PC10II0000165":
		case "PC10II0000167":
		case "PC10II0000175":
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
			
		case "PC10II0000166":
			
			if (test2 == 0 ) {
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
			}else {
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
						+ "    \"HoaDon\": [],\r\n"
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
			}
			break;
			
		case "PC10II0000101":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 3,\r\n"
					+ "  \"message\": \"faile: Không tìm thấy thông tin khách hàng\"\r\n"
					+ "}";
			break;
			
		case "PB18II0000100":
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
					+ "    \"HoaDon\": [],\r\n"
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
			
		case "PC10II0000103":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 1,\r\n"
					+ "  \"message\": \"faile: bankId không phù hợp\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000104":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 1,\r\n"
					+ "  \"message\": \"faile: Chưa kích hoạt cổng\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000105":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 1,\r\n"
					+ "  \"message\": \"faile: Đơn vị chưa được thực hiện chức năng này\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000106":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": -20,\r\n"
					+ "  \"message\": \"faile: lỗi khác\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000107":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 7,\r\n"
					+ "  \"message\": \"faile: Không kết nối được DB\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000108":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 99,\r\n"
					+ "  \"message\": \"faile: Lỗi khác do nghiệp vụ\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000109":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 21,\r\n"
					+ "  \"message\": \"faile: Lỗi sai tổ chức\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000110":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 20,\r\n"
					+ "  \"message\": \"faile: Lỗi sai key\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000111":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": -1,\r\n"
					+ "  \"message\": \"faile: Lỗi khác do hệ thống\"\r\n"
					+ "}";
			break;
			
		case "PB18010051270":
		case "PP01000131044":
		case "PC01AA0419351":
		case "PQ02000237778":
			
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 5,\r\n"
					+ "  \"message\": \"Hết hạn mức\"\r\n"
					+ "}";
			break;
			
		case "PQ03II0000111":
			if (test6 <= 1)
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
						+ "      },\r\n"
						+ "      {\r\n"
						+ "        \"MAHD\": \"23031\",\r\n"
						+ "        \"SOTIEN\": 300000,\r\n"
						+ "        \"SOTIENEnc\": \"wdvHcJrnhVG8DCHF+xZWuQ==\",\r\n"
						+ "        \"MOTA\": \"04/23(1): 159049\",\r\n"
						+ "        \"TUNGAY\": \"0001-01-01T00:00:00\",\r\n"
						+ "        \"DENNGAY\": \"0001-01-01T00:00:00\",\r\n"
						+ "        \"GIABIEU\": \"\",\r\n"
						+ "        \"HOADONID\": 1288771925,\r\n"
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

			else 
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
						+ "    \"HoaDon\": [],\r\n"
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
			
			test6++;
			break;

		default:
			break;
		}
		
		return response;
		
	}
	
public static String emulatorConfirm(String customerId, String idHoadon) {
		
		String response ="";
		switch (customerId) {
		
		case "PB18II0000102":
		case "PC10II0000132":
		case "PC10II0000133":
		case "PC10II0000134":
		case "PC10II0000135":
		case "PC10II0000136":
		case "PC10II0000137":
		case "PC10II0000138":
		case "PC10II0000139":
		case "PC10II0000140":
		case "PC10II0000141":
		case "PC10II0000142":
		case "PC10II0000167":
		case "PC10II0000100":
			
		case "PC10II0000168":
		case "PC10II0000169":
		case "PC10II0000170":
		case "PC10II0000171":
		case "PC10II0000172":
		case "PC10II0000173":
		case "PC10II0000174":
			
		case "PC10II0000176":
		case "PC10II0000177":
		case "PC10II0000178":
		case "PC10II0000179":
		case "PC10II0000180":
		case "PC10II0000181":
		case "PC10II0000182":
			
		case "PC02II0000102":
		case "PC03II0000102":
		case "PP11II0000102":
		case "PC06II0000102":
		case "PC10II0000102":
		case "PC12II0000102":
		case "PQ03II0000102":
			
		case "PQ12000000102":
		case "PC08000000102":
		case "PC12000000102":
		case "PC07000000102":
		case "PC10000000102":
		case "PC06000000102":
		case "PC11000000102":
		case "PP01000000102":
		case "PC05000000102":
		case "PC03000000102":
		case "PC01000000102":
		case "PC02000000102":
			
		case "PC01AA0000102":
		case "PC02AA0000102":
		case "PC03AA0000102":
		case "PC05AA0000102":
		case "PC10AA00000102":
		case "PC12AA0000102":
			
		case "PB18000000102":
		case "PQ03II0000111":
			
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000113":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 1,\r\n"
					+ "  \"message\": \"faile: sai bankid\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000114":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 3,\r\n"
					+ "  \"message\": \"faile: không tìm thấy thông tin khách hàng\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000115":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 4,\r\n"
					+ "  \"message\": \"faile: không tồn tại hóa đơn\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000116":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 4,\r\n"
					+ "  \"message\": \"faile: Tiền nợ khách tiền ngân hàng\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000117":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 4,\r\n"
					+ "  \"message\": \"faile: Khách hàng đã thanh toán\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000118":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 6,\r\n"
					+ "  \"message\": \"faile: ngày nộp khác ngày hệ thống\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000119":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 7,\r\n"
					+ "  \"message\": \": Không kết nối được database\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000120":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 99,\r\n"
					+ "  \"message\": \": lỗi không xác định\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000121":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 5,\r\n"
					+ "  \"message\": \": quá hạn mức bảo lãnh\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000122":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 20,\r\n"
					+ "  \"message\": \": hóa đơn đã được xóa nợ\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000123":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 99,\r\n"
					+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000124":
			
		case "PC10II0000125":
		case "PC10II0000126":
		case "PC10II0000127":
		case "PC10II0000128":
		case "PC10II0000129":
		case "PC10II0000130":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": -1,\r\n"
					+ "  \"message\": \": Lỗi khác do hệ thống\"\r\n"
					+ "}";
			break;
			
		
		case "PC10II0000143":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000144":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 4,\r\n"
						+ "  \"message\": \"faile: không tồn tại hóa đơn\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000145":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000146":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000147":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000148":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000149":
			
			if (test3 == 0) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}else {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 20,\r\n"
							+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
							+ "}";
			}
			test3++;
			break;
			
		case "PC10II0000150":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000151":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000152":
			
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 5,\r\n"
						+ "  \"message\": \": quá hạn mức bảo lãnh\"\r\n"
						+ "}";
			}
			break;
		case "PC10II0000153":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 4,\r\n"
						+ "  \"message\": \"faile: Khách hàng đã thanh toán\"\r\n"
						+ "}";
			}
			break;
			
			
		case "PC10II0000154":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \"faile: lỗi không xác định\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000155":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \"faile: lỗi không xác định\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000156":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \"faile: lỗi không xác định\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000157":
		case "PC10II0000158":
		case "PC10II0000159":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \": thành công\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000160":
		case "PC10II0000161":
		case "PC10II0000162":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000163":
			if (test1 == 0 ) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 6,\r\n"
						+ "  \"message\": \"faile: ngày nộp khác ngày hệ thống\"\r\n"
						+ "}";
			}else {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}
			test1++;
			break;
			
		case "PC10II0000164":
			
		case "PC10II0000166":
			if (test2 == 0 ) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}
			test2++;
			break;
			

		default:
			break;
		}
		
		return response;
		
	}


	public static String emulatorCheckConfirm(String customerId, String idHoadon) {
		String response ="";
		switch (customerId) {
		case "PC10II0000100":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
			// pend => thành công
		case "PC10II0000125":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
			//pen => thất bại
		case "PC10II0000126":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 20,\r\n"
					+ "  \"message\": \"faile: hết hạn mức\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000127":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 20,\r\n"
					+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000128":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 999,\r\n"
					+ "  \"message\": \": Lỗi không xác định\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000129":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": -1,\r\n"
					+ "  \"message\": \": Lỗi hệ thống\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000130":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 99,\r\n"
					+ "  \"message\": \": Lỗi khác nghiệp vụ\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000148":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000149":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 20,\r\n"
						+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000150":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000151":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 20,\r\n"
						+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"faile\",\r\n"
						+ "  \"statuscode\": 99,\r\n"
						+ "  \"message\": \": Lỗi khác do nghiệp vụ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000155":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000156":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 20,\r\n"
						+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000157":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000158":
			if (idHoadon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: bankrequest\"\r\n"
						+ "}";
			}else if(idHoadon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 20,\r\n"
						+ "  \"message\": \"faile: thất bại hóa đơn đã được gạch nợ\"\r\n"
						+ "}";
			}
			break;
			
			

		default:
			break;
		}
		return response;
	}
	
	public static String emulatorCancel(String customerId, String idHoaDon) {
		String response ="";
		switch (customerId) {
		case "PC10II0000100":
		case "PC10II0000176":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 0,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000131":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 21,\r\n"
					+ "  \"message\": \" Không tồn tại giao dịch\"\r\n"
					+ "}";
			break;
			
		case "PC10II0000132":
			response ="{\r\n"
					+ "  \"status\": \"success\",\r\n"
					+ "  \"statuscode\": 21,\r\n"
					+ "  \"message\": \" Không tồn tại giao dịch\"\r\n"
					+ "}";
			break;
		case "PC10II0000133":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 23,\r\n"
					+ "  \"message\": \" Thời gian hủy vượt quá cho phép\"\r\n"
					+ "}";
		case "PC10II0000134":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 3,\r\n"
					+ "  \"message\": \" không tìm thấy mã KH\"\r\n"
					+ "}";
		case "PC10II0000135":
			response ="{\r\n"
					+ "  \"status\": \"faile\",\r\n"
					+ "  \"statuscode\": 4,\r\n"
					+ "  \"message\": \" Sai số tiền\"\r\n"
					+ "}";
		case "PC10II0000136":
		case "PC10II0000137":
		case "PC10II0000138":
		case "PC10II0000139":
		case "PC10II0000140":
		case "PC10II0000141":
		case "PC10II0000142":
			
			// hủy 2 hóa đơn
		case "PC10II0000168":
			if (idHoaDon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 4,\r\n"
						+ "  \"message\": \"faile: Không tìm thấy hóa đơn\"\r\n"
						+ "}";
			}else if(idHoaDon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 4,\r\n"
						+ "  \"message\": \"faile: Không tìm thấy hóa đơn\"\r\n"
						+ "}";
			}
			break;
		case "PC10II0000169":
			if (idHoaDon.equals("1288771925")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 0,\r\n"
						+ "  \"message\": \"success: Thành công\"\r\n"
						+ "}";
			}else if(idHoaDon.equals("1288771924")) {
				response ="{\r\n"
						+ "  \"status\": \"success\",\r\n"
						+ "  \"statuscode\": 4,\r\n"
						+ "  \"message\": \"faile: Không tìm thấy hóa đơn\"\r\n"
						+ "}";
			}
			break;
			
		case "PC10II0000170":
			if (test4 ==0) {
				if (idHoaDon.equals("1288771925")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 0,\r\n"
							+ "  \"message\": \"success: Thành công\"\r\n"
							+ "}";
				}else if(idHoaDon.equals("1288771924")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 99,\r\n"
							+ "  \"message\": \"faile: Lỗi khác hệ thống\"\r\n"
							+ "}";
					test4++;
				}
			}else {
				if (idHoaDon.equals("1288771925")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 0,\r\n"
							+ "  \"message\": \"success: Thành công\"\r\n"
							+ "}";
				}else if(idHoaDon.equals("1288771924")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 0,\r\n"
							+ "  \"message\": \"success: Thành công\"\r\n"
							+ "}";
				}
			}
			
			break;
			
		case "PC10II0000171":
			if (test5 == 0) {
				if (idHoaDon.equals("1288771925")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 0,\r\n"
							+ "  \"message\": \"success: Thành công\"\r\n"
							+ "}";
				}else if(idHoaDon.equals("1288771924")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 99,\r\n"
							+ "  \"message\": \"faile: Lỗi khác hệ thống\"\r\n"
							+ "}";
					test5++;
				}
			} else {
				if (idHoaDon.equals("1288771925")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 0,\r\n"
							+ "  \"message\": \"success: Thành công\"\r\n"
							+ "}";
				}else if(idHoaDon.equals("1288771924")) {
					response ="{\r\n"
							+ "  \"status\": \"success\",\r\n"
							+ "  \"statuscode\": 23,\r\n"
							+ "  \"message\": \"faile: Quá thời gian hủy\"\r\n"
							+ "}";
				}
			}
			
			break;
			
		case "PC10II0000172":
		case "PC10II0000173":
		case "PC10II0000174":
			
			

		default:
			break;
		}
		return response;
	}
	
	public static String emulatorGetTienDatCoc(String customerId) {
		String response ="";
		switch (customerId) {
		case "PC10":
			response ="{\r\n"
					+ "  \"TIEN_BLANH\": 50000000,\r\n"
					+ "  \"TONG_THU\": 1000000,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;

		default:
			response ="{\r\n"
					+ "  \"TIEN_BLANH\": 50000000,\r\n"
					+ "  \"TONG_THU\": 1000000,\r\n"
					+ "  \"message\": \"success: bankrequest\"\r\n"
					+ "}";
			break;
		}
		return response;
	}

}
