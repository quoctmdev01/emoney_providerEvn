package vn.paytech.provider.gateway.provider.epay;

public class TestEpay {

	public static String emulatorFinanceQuery(String customerId) {
		String response ="";
		switch (customerId) {
		case "FE199900001":
		case "FE199900002":
		case "FE199900003":
		case "FE199900004":
		case "FE199900005":
		case "FE199900006":
		case "FE199900007":
		case "FE199900008":
		case "FE199900009":
		case "FE1999000010":
		case "FE1999000011":
		case "FE1999000028":
		response="{\r\n" + 
				"  \"ReturnCode\": 0,\r\n" + 
				"  \"Message\": \"Success\",\r\n" + 
				"  \"CustomerInfo\": {\r\n" + 
				"    \"IdNo\": \"0350960065465\",\r\n" + 
				"    \"CustomerName\": \"Bốc bát họ\"\r\n" + 
				"  },\r\n" + 
				"  \"BillInfo\": {\r\n" + 
				"    \"BillId\": \"EP64EEEB75D7F29\",\r\n" + 
				"    \"ContractNo\": \""+customerId+"\",\r\n" + 
				"    \"CurrentAmountNeedPayment\": 500000,\r\n" + 
				"    \"MinAmount\": 20000,\r\n" + 
				"    \"MaxRange\": \"18000000\",\r\n" + 
				"    \"MinRange\": \"10000\",\r\n" + 
				"    \"CurrentPaymentExpire\": \"2023-09-30\",\r\n" + 
				"    \"TotalAmount\": 18000000,\r\n" + 
				"    \"Fee\": 2000,\r\n" + 
				"    \"OweAmount\": 18000000,\r\n" + 
				"    \"Month\": \"09\",\r\n" + 
				"    \"ExpireDate\": \"2023-12-12\",\r\n" + 
				"    \"PackOfData\": \"\",\r\n" + 
				"    \"CycleDate\": \"01/10/2023\",\r\n" + 
				"    \"Address\": \"Bốc bát họ đê, Bốc cái bát họ\"\r\n" + 
				"  }\r\n" + 
				"}";
		break;
		case "FE1999000012":  // ggiao dịch pendding
			response="{\r\n" + 
					"  \"ReturnCode\": 99,\r\n" + 
					"  \"Message\": \"Giao dịch pendding\"\r\n" + 
					"}";
			break;
		case "FE1999000013":
		case "FE1999000014":
		case "FE1999000015":
		case "FE1999000016":
		case "FE1999000017":
		case "FE1999000018":
		case "FE1999000019":
		case "FE1999000020":
		case "FE1999000021":
		case "FE1999000029":
		case "FE1999000032":
		case "FE1999000033":
		case "FE1999000034":
		case "FE1999000038":
		case "FE1999000039":
		case "FE1999000040":
		case "FE1999000041":
		case "FE1999000042":
		case "FE1999000043":
		case "FE1999000044":
		case "FE1999000045":
		case "FE1999000046":
		case "FE1999000047":
		case "FE1999000049":
		case "FE1999000048":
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
					"      \"hetno\": false,\r\n" + 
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
			
		case "FE1999000022":
		case "FE1999000023":
		case "FE1999000024":
		case "FE1999000025":
		case "FE1999000026":
		case "FE1999000027":
		case "FE1999000030":
		case "FE1999000035":
		case "FE1999000036":
		case "FE1999000037":
		case "FE1999000050":
			response="{\r\n" + 
					"   \"code\": \"200\",\r\n" + 
					"   \"data\": [\r\n" + 
					"     {\r\n" + 
					"       \"idkh\": \"76\",\r\n" + 
					"       \"sodb\": \""+customerId+"\",\r\n" + 
					"       \"makv\": \"CG\",\r\n" + 
					"       \"tenkh\": \"NGUYEN THI TEST\",\r\n" + 
					"       \"cmnd\": \"\",\r\n" + 
					"       \"sdt\": \"\",\r\n" + 
					"       \"sonha\": null,\r\n" + 
					"       \"diachi\": \"TO 2 AP AN NGHIA, \",\r\n" + 
					"       \"thang\": 3,\r\n" + 
					"       \"nam\": 2022,\r\n" + 
					"       \"chisocu\": 815,\r\n" + 
					"       \"chisomoi\": 844,\r\n" + 
					"       \"kltieuthu\": 29,\r\n" + 
					"       \"tiennuoc\": 1943.0,\r\n" + 
					"       \"tienphi\": 0.0,\r\n" + 
					"       \"tienthue\": 9715.0,\r\n" + 
					"       \"tongtien\": 23675.0,\r\n" + 
					"       \"tiendathu\": 0.0,\r\n" + 
					"       \"tienconno\": 23675.0,\r\n" + 
					"       \"hetno\": false,\r\n" + 
					"       \"bank_id\": null,\r\n" + 
					"       \"transaction_id\": null,\r\n" + 
					"       \"kenh_giao_dich\": null,\r\n" + 
					"       \"manvnhap\": null\r\n" + 
					"     },\r\n" + 
					"     {\r\n" + 
					"       \"idkh\": \"76\",\r\n" + 
					"       \"sodb\": \""+customerId+"\",\r\n" + 
					"       \"makv\": \"CG\",\r\n" + 
					"       \"tenkh\": \"NGUYEN THI TEST\",\r\n" + 
					"       \"cmnd\": \"\",\r\n" + 
					"       \"sdt\": \"\",\r\n" + 
					"       \"sonha\": null,\r\n" + 
					"       \"diachi\": \"TO 2 AP AN NGHIA, \",\r\n" + 
					"       \"thang\": 4,\r\n" + 
					"       \"nam\": 2022,\r\n" + 
					"       \"chisocu\": 844,\r\n" + 
					"       \"chisomoi\": 872,\r\n" + 
					"       \"kltieuthu\": 28,\r\n" + 
					"       \"tiennuoc\": 1876.0,\r\n" + 
					"       \"tienphi\": 0.0,\r\n" + 
					"       \"tienthue\": 938.0,\r\n" + 
					"       \"tongtien\": 227934.0,\r\n" + 
					"       \"tiendathu\": 0.0,\r\n" + 
					"       \"tienconno\": 227934.0,\r\n" + 
					"       \"hetno\": false,\r\n" + 
					"       \"bank_id\": null,\r\n" + 
					"       \"transaction_id\": null,\r\n" + 
					"       \"kenh_giao_dich\": null,\r\n" + 
					"       \"manvnhap\": null\r\n" + 
					"     }\r\n" + 
					"   ],\r\n" + 
					"   \"datadetail\": null,\r\n" + 
					"   \"message\": \"2\",\r\n" + 
					"   \"description\": \"\"\r\n" + 
					" }";
			break;
		case "FE199900032":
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
	
	public static String emulatorFinancePay(String customerId, String referenceId) {
		String code ="";
		switch (customerId) {
		case "FE199900001":
				code = "{\r\n" + 
						"  \"ReturnCode\": 0,\r\n" + 
						"  \"Message\": \"Success\",\r\n" + 
						"  \"PaymentInfo\": {\r\n" + 
						"    \"BillId\": \"EP6507F431A1B21\",\r\n" + 
						"    \"ReferenceId\": \""+referenceId+"\",\r\n" + 
						"    \"PaymentDate\": \"2023-09-18 13:59:59\",\r\n" + 
						"    \"PaymentAmount\": 880158,\r\n" + 
						"    \"BehalfCode\": \"EPAY\",\r\n" + 
						"    \"PaymentStatus\": 0\r\n" + 
						"  }\r\n" + 
						"}";
			break;
			
		case "FE199900003":
		case "FE199900004":
		case "FE199900005":
			code = "{\"ReturnCode\":101,\"Message\":\"Giao dịch pending\"}";  // pendding
			break;
		case "FE199900006":
			code = "{\"ReturnCode\":120,\"Message\":\"Mã Operation là bắt buộc\"}"; 
			break;
		case "FE199900007":
			code = "{\"ReturnCode\":121,\"Message\":\"Mã Operation không chính xác\"}";  
			break;
		case "FE199900008":
			code = "{\"ReturnCode\":122,\"Message\":\"Mã đơn vị tài chính không chính xác\"}";  
			break;
		case "FE199900009":
			code = "{\"ReturnCode\":130,\"Message\":\"Mã hợp đồng là bắt buộc\"}";  
			break;
		case "FE1999000010":
			code = "{\"ReturnCode\":140,\"Message\":\"Mã hóa đơn là bắt buộc\"}";  
			break;
		case "FE1999000011":
			code = "{\"ReturnCode\":141,\"Message\":\"Hệ thống không tìm thấy hóa đơn\"}";  
			break;
			
		default:
			break;
		}

		return code;
	}

	public static String emulatorFinanceInquiry(String customerId,String referenceId) {
		String response ="";
		switch (customerId) {
		case "FE199900004":
			response = "{\r\n" + 
					"  \"ReturnCode\": 0,\r\n" + 
					"  \"Message\": \"Success\",\r\n" + 
					"  \"DataPayment\": {\r\n" + 
					"    \"OrgPaymentStatus\": 0,\r\n" + 
					"    \"OrgPaymentMessage\": \"Success\",\r\n" + 
					"    \"ReferenceId\": \""+referenceId+"\",\r\n" + 
					"    \"PaymentDate\": \"2023-09-18 10:58:18\",\r\n" + 
					"    \"PaymentAmount\": 880158,\r\n" + 
					"    \"RequestCancelAmount\": 0,\r\n" + 
					"    \"ApproveCancelAmount\": 0,\r\n" + 
					"    \"ContractNo\": \""+customerId+"\",\r\n" + 
					"    \"UpdateContractNo\": \"\",\r\n" + 
					"    \"PaymentStatus\": 0\r\n" + 
					"  }\r\n" + 
					"}";
		
			break;
			
		case "FE199900005":
			response = "{\r\n" + 
					"  \"ReturnCode\": 101,\r\n" + 
					"  \"Message\": \"Errors in processing from Epay\"\r\n" + 
					"}";
		
			break;
		
		default:
			break;
		}

		return response;
	}
	
	public static String emulatorFinanceCancel(String customerId) {
		String response ="";
		switch (customerId) {
		case "FE199900001":
			response = "{\"ReturnCode\":0,\"Message\":\"Refund thành công\", \"Cancel\": 0}";
		
			break;
		
		default:
			break;
		}

		return response;
	}

}
