package vn.paytech.provider.gateway.provider.sawaco;

public class TestSawaco {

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
				"       \"nam\": 222,\r\n" + 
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
				"       \"nam\": 222,\r\n" + 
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
				"       \"thang\": 5,\r\n" + 
				"       \"nam\": 222,\r\n" + 
				"       \"chisocu\": 872,\r\n" + 
				"       \"chisomoi\": 97,\r\n" + 
				"       \"kltieuthu\": 35,\r\n" + 
				"       \"tiennuoc\": 2531.0,\r\n" + 
				"       \"tienphi\": 0.0,\r\n" + 
				"       \"tienthue\": 12655.0,\r\n" + 
				"       \"tongtien\": 37517.0,\r\n" + 
				"       \"tiendathu\": 0.0,\r\n" + 
				"       \"tienconno\": 37517.0,\r\n" + 
				"       \"hetno\": false,\r\n" + 
				"       \"bank_id\": null,\r\n" + 
				"       \"transaction_id\": null,\r\n" + 
				"       \"kenh_giao_dich\": null,\r\n" + 
				"       \"manvnhap\": null\r\n" + 
				"     }\r\n" + 
				"   ],\r\n" + 
				"   \"datadetail\": null,\r\n" + 
				"   \"message\": \"3\",\r\n" + 
				"   \"description\": \"\"\r\n" + 
				" }";
		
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
		default:
			break;
		}

		return response;
	}
	
	public static String emulatorPay(String customerId) {
		String code ="";
		switch (customerId) {
		case "199900001":
			
			break;

		case "199900002":

			break;

		case "199900003":

			break;

		case "199900004":

			break;

		case "199900005":

			break;

		case "199900006":

			break;

		case "199900007":

			break;

		case "199900008":

			break;

		case "199900009":

			break;

		case "1999000010":

			break;
		case "1999000011":
			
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

		default:
			break;
		}

		return code;
	}

}
