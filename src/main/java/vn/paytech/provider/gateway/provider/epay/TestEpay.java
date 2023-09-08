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
				"    \"ContractNo\": \"FE0000001\",\r\n" + 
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
	public static String emulatorFinancePay(String customerId, String billId) {
		String code ="";
		switch (customerId) {
		case "FE199900001":
				code = "0";
			break;
		case "199900002":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "200";
			}
			if (billId.equals("52022"+customerId)){
				code = "417";
			}
			break;

		case "199900003":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "200";
			}
			if (billId.equals("52022"+customerId)){
				code = "417";
			}

			break;

		case "199900004":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "200";
			}
			if (billId.equals("52022"+customerId)){
				code = "417";
			}
			break;

		case "199900005":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "201";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;

		case "199900006":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "417";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}

			break;

		case "199900007":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "400";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;

		case "199900008":
			if (billId.equals("32022"+customerId)){
				code = "201";
			}
			if (billId.equals("42022"+customerId)){
				code = "";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;

		case "199900009":
			if (billId.equals("32022"+customerId)){
				code = "417";
			}
			if (billId.equals("42022"+customerId)){
				code = "";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;

		case "1999000010":
			if (billId.equals("32022"+customerId)){
				code = "417";
			}
			if (billId.equals("42022"+customerId)){
				code = "";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;
		case "1999000011":
			if (billId.equals("32022"+customerId)){
				code = "417";
			}
			if (billId.equals("42022"+customerId)){
				code = "";
			}
			if (billId.equals("52022"+customerId)){
				code = "";
			}
			break;
			
		case "1999000050":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "200";
			}
			break;
			
		case "1999000012":
			code = "200";

			break;
		case "1999000013":
			code = "201";
			break;
		case "1999000014":
			code = "402";
			break;
		case "1999000015":
			code = "400";
			break;
		case "1999000016":
			code = "417";    // pending
			break;
		case "1999000017":
			code = "44441";  // loi khac
			break;
		case "1999000018":
			code = "417";    // pending
			break;
		case "1999000019":
			code = "417";    // pending
			break;
		case "1999000020":
			code = "204";    // khong ton tai
			break;
		case "1999000021":

			break;
		case "1999000022":
			code = "200";
			break;
		case "1999000023":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "201";
			}
			break;
		case "1999000024":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "417";
			}
			break;
		case "1999000025":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "417";
			}
			break;
		case "1999000026":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "417";
			}
			break;
		case "1999000027":

			break;
		case "1999000028":
			code = "200";

			break;
		case "1999000029":
			code = "200";

			break;
		case "1999000030":
			code = "200";

			break;
		case "1999000033":
			try {
				Thread.sleep(5 * 60 * 1000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			break;
		case "1999000035":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "200";
			}
			break;
		case "1999000036":
			if (billId.equals("32022"+customerId)){
				code = "200";
			}
			if (billId.equals("42022"+customerId)){
				code = "201";
			}
			break;
		case "1999000037":
			if (billId.equals("32022"+customerId)){
				code = "201";
			}
			if (billId.equals("42022"+customerId)){
				code = "";
			}
			break;
			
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
			code = "200";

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
