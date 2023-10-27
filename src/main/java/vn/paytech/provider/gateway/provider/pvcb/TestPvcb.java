package vn.paytech.provider.gateway.provider.pvcb;

public class TestPvcb {

	public static String emulatorPvcbQuery(String customerId) {
		
		String response = "";
		switch (customerId) {
		case "9704000000000018":
		case "9704000000000002":
			
			response = "{\r\n" + 
					"  \"Data\": {\r\n" + 
					"    \"TransId\": \"682176\",\r\n" + 
					"    \"DateTime\": \"2022-01-11T01:56:32\",\r\n" + 
					"    \"CreditorAccount\": {\r\n" + 
					"      \"SourceNumber\": \""+customerId+"\",\r\n" + 
					"      \"SourceType\": \"PAN\",\r\n" + 
					"      \"SourceName\": \"NGUYEN VAN TEST\"\r\n" + 
					"    }\r\n" + 
					"  },\r\n" + 
					"  \"Meta\": {\r\n" + 
					"    \"RefNum\": \"313213498231\",\r\n" + 
					"    \"AuId\": \"193243\"\r\n" + 
					"  }\r\n" + 
					"}";
			break;
		
		case "9704000000000001":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"401\",\r\n" + 
					"  \"message\": \"Card number/Account not found\"\r\n" + 
					"}";
			break;
		default:
			break;

		}

		return response;
	}
	
	public static String emulatorPvcbDeposit(String customerId, long amount, String type, String refId) {
		
		String response = "";
		switch (customerId) {
		case "9704000000000018":
			
			response = "{\r\n" + 
					"  \"Data\": {\r\n" + 
					"    \"InstructedAmount\": {\r\n" + 
					"      \"Amount\": "+amount+",\r\n" + 
					"      \"Currency\": \"VND\"\r\n" + 
					"    },\r\n" + 
					"    \"TransId\": \""+refId+"\",\r\n" + 
					"    \"DateTime\": \"2023-05-11T01:56:32\",\r\n" + 
					"    \"DebitorAccount\": {},\r\n" + 
					"    \"CreditorAccount\": {\r\n" + 
					"      \"SourceNumber\": \""+customerId+"\",\r\n" + 
					"      \"SourceType\": \""+type+"\",\r\n" + 
					"      \"SourceName\": null\r\n" + 
					"    }\r\n" + 
					"  },\r\n" + 
					"  \"Meta\": {\r\n" + 
					"    \"RefNum\": \"49656677292497\",\r\n" + 
					"    \"FtId\": \"FT212698R8HB\",\r\n" + 
					"    \"SystemTrace\": \"314847\"\r\n" + 
					"  }\r\n" + 
					"}";
			break;
		
			case "9704000000000002":
				response = "{\r\n" + 
						"  \"code\": \"400\",\r\n" + 
						"  \"data\": {\r\n" + 
						"    \"type\": \"validate\",\r\n" + 
						"    \"code\": \"304\",\r\n" + 
						"    \"message\": \"The amount in the account is not enough to make the transaction\"\r\n" + 
						"  }\r\n" + 
						"}";
				break;
			
		default:
			break;

		}

		return response;
	}
	

}
