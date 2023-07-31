/**
 * 
 */
package vn.paytech.provider.gateway.provider.nongthon;

import vn.paytech.provider.gateway.vo.OrderVO;

/**
 * @author Admin
 *
 */
public class TestNongthon {
	public static String emulatorQuery(String customerId) {
		String response ="";
		switch (customerId) {
		case "199900001":
			response = "{\r\n" + 
					"    \"data\": null,\r\n" + 
					"    \"message\": \"Sai định dạng số Danh Bạ.\",\r\n" + 
					"    \"errorCode\": 10,\r\n" + 
					"    \"status\": 0\r\n" + 
					"}";
			break;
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
		case "1999000060":
		response="{\r\n" + 
				"    \"data\": [\r\n" + 
				"        {\r\n" + 
				"            \"danhBa\": \""+customerId+"\",\r\n" + 
				"            \"tenKH\": \"LAM VAN PHAT\",\r\n" + 
				"            \"so\": \"C8/241 O CU KIEN VANG TO 8 AP 3\",\r\n" + 
				"            \"duong\": \"\",\r\n" + 
				"            \"ky\": 11,\r\n" + 
				"            \"nam\": 2021,\r\n" + 
				"            \"tongCong\": 6831,\r\n" + 
				"            \"ngayThanhToan\": \"0001-01-01T00:00:00\",\r\n" + 
				"            \"trangThaiThanhToan\": 2,\r\n" + 
				"            \"trangThai\": \"Nợ\",\r\n" + 
				"            \"errorCode\": 0,\r\n" + 
				"            \"id\": 2339561\r\n" + 
				"        },\r\n" + 
				"        {\r\n" + 
				"            \"danhBa\": \""+customerId+"\",\r\n" + 
				"            \"tenKH\": \"LAM VAN PHAT\",\r\n" + 
				"            \"so\": \"C8/241 O CU KIEN VANG TO 8 AP 3\",\r\n" + 
				"            \"duong\": \"\",\r\n" + 
				"            \"ky\": 4,\r\n" + 
				"            \"nam\": 2022,\r\n" + 
				"            \"tongCong\": 4010,\r\n" + 
				"            \"ngayThanhToan\": \"0001-01-01T00:00:00\",\r\n" + 
				"            \"trangThaiThanhToan\": 2,\r\n" + 
				"            \"trangThai\": \"Nợ\",\r\n" + 
				"            \"errorCode\": 0,\r\n" + 
				"            \"id\": 2529380\r\n" + 
				"        },\r\n" + 
				"        {\r\n" + 
				"            \"danhBa\": \""+customerId+"\",\r\n" + 
				"            \"tenKH\": \"LAM VAN PHAT\",\r\n" + 
				"            \"so\": \"C8/241 O CU KIEN VANG TO 8 AP 3\",\r\n" + 
				"            \"duong\": \"\",\r\n" + 
				"            \"ky\": 1,\r\n" + 
				"            \"nam\": 2022,\r\n" + 
				"            \"tongCong\": 7590,\r\n" + 
				"            \"ngayThanhToan\": \"0001-01-01T00:00:00\",\r\n" + 
				"            \"trangThaiThanhToan\": 2,\r\n" + 
				"            \"trangThai\": \"Nợ\",\r\n" + 
				"            \"errorCode\": 0,\r\n" + 
				"            \"id\": 2707037\r\n" + 
				"        }\r\n" + 
				"    ],\r\n" + 
				"    \"message\": \"Lấy thông tin thanh toán thành công.\",\r\n" + 
				"    \"errorCode\": 0,\r\n" + 
				"    \"status\": 1\r\n" + 
				"}";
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
			response="{\r\n" + 
					"    \"data\": [\r\n" + 
					"        {\r\n" + 
					"            \"danhBa\": \""+customerId+"\",\r\n" + 
					"            \"tenKH\": \"NGUYEN HUU XUAN\",\r\n" + 
					"            \"so\": \"THUA 507 TBD 180\",\r\n" + 
					"            \"duong\": \"VO VAN VAN\",\r\n" + 
					"            \"ky\": 1,\r\n" + 
					"            \"nam\": 2022,\r\n" + 
					"            \"tongCong\": 5314976,\r\n" + 
					"            \"ngayThanhToan\": \"0001-01-01T00:00:00\",\r\n" + 
					"            \"trangThaiThanhToan\": 2,\r\n" + 
					"            \"trangThai\": \"Nợ\",\r\n" + 
					"            \"errorCode\": 0,\r\n" + 
					"            \"id\": 38771536\r\n" + 
					"        }\r\n" + 
					"    ],\r\n" + 
					"    \"message\": \"Lấy thông tin thanh toán thành công.\",\r\n" + 
					"    \"errorCode\": 0,\r\n" + 
					"    \"status\": 1\r\n" + 
					"}";
			break;
			
		case "1999000022":
		case "1999000023":
		case "1999000024":
		case "1999000025":
		case "1999000026":
		case "1999000027":
		case "1999000030":
		case "1999000035":
		case "1999000036":
		case "1999000037":
		case "1999000050":
			response="";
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
	
	
	public static String emulatorPay(String customerId, String billId) {
		String code = "";
		switch (customerId) {
		
		case "1999000012":
		case "1999000013":
		case "1999000014":
		case "1999000015":
		case "1999000016":
		case "1999000017":
		case "1999000018":
		case "199900002":
			code = "0";
			break;
		
		case "1999000033":
			
		case "1999000057":
		case "1999000058":
		case "1999000059":
		case "1999000060":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			break;
		case "199900003":
			code = "13";
		break;
		
		case "1999000011":
			code = "12";
			break;
		
		case "1999000056":
			code = "1221";
			break;
			
		default:
			break;
		}

		return code;
	}
	
	public static String emulatorInquiry(String customerId, String billId) {
		String code = "";
		switch (customerId) {
		case "199900002":
			code = "0";
			break;
		
		case "1999000033":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			break;
		case "199900003":
			code = "13";
		break;
		
		
		
		default:
			break;
		}

		return code;
	}
	
	public static String emulatorCancel(String customerId, String billId) {
		String code ="";
		switch (customerId) {
		case "1999000012":
			code = "14";
		
			break;
		case "1999000013":
			code = "12";  
		
			break;
		case "1999000014":
			code = "10";
		
			break;
		case "1999000015":
			code = "20400";
		
			break;
		
		case "1999000016":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}

			break;
		case "1999000017":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			
			break;
		default:
			break;
		}

		return code;
	}
	
	public static int emulatorTimeOut(OrderVO order) {
		int timeout = 0;
		try {
			switch (order.getCustomerId()) {
			case "1999000054":
				timeout = 1;
				break;

			case "1999000055":
			//case "1999000056":
				if (order.getStatus() != null) {
					timeout = 1;
				}

				break;
			default:
				break;
			}
		}catch (Exception e) {
			timeout = 0;
		}

		return timeout;
	}
}
