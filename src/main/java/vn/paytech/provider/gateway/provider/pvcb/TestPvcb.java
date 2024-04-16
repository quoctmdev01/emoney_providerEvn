package vn.paytech.provider.gateway.provider.pvcb;

public class TestPvcb {
	
	private static int test1 = 1;
	private static int test2 = 1;
	private static int test3 = 1;

	public static String emulatorPvcbQuery(String customerId) {
		
		String response = "";
		switch (customerId) {
		case "9704000000000018":
		case "9704000000000002":
			
			
			
		case "9704000000000056":
		case "9704000000000057":
		case "9704000000000058":
		case "9704000000000059":
		case "9704000000000060":
		case "9704000000000061":
		case "9704000000000062":
		case "9704000000000063":
		case "9704000000000064":
		case "9704000000000065":
		case "9704000000000066":
		case "9704000000000067":
		case "9704000000000068":
		case "9704000000000069":
		case "9704000000000070":
		case "9704000000000071":
		case "9704000000000072":
		case "9704000000000073":
		case "9704000000000074":
		case "9704000000000075":
		case "9704000000000076":
		case "9704000000000077":
		case "9704000000000078":
		case "9704000000000079":
		case "9704000000000080":
		case "9704000000000081":
		case "9704000000000082":
		case "9704000000000083":
		case "9704000000000084":
		case "9704000000000085":
		case "9704000000000086":
		case "9704000000000087":
		case "9704000000000088":
		case "9704000000000089":
		case "9704000000000090":
		case "9704000000000091":
		case "9704000000000092":
		case "9704000000000093":
		case "9704000000000094":
		case "9704000000000095":
		case "9704000000000096":
		case "9704000000000097":
		case "9704000000000098":
		case "9704000000000099":
		case "9704000000000100":
		case "9704000000000101":
		case "9704000000000106":
		case "9704000000000102":
		case "9704000000000103":
		case "9704000000000104":
		case "9704000000000105":
		case "9704000000000107":
		case "9704000000000108":
		case "9704000000000109":
		case "9704000000000110":
		case "9704000000000111":
		case "9704000000000112":
		case "9704000000000113":
		case "9704000000000114":
		case "9704000000000115":
		case "9704000000000116":
			
			
		case "9704000000000117":
		case "9704000000000118":
		case "9704000000000119":
		case "9704000000000120":
		case "9704000000000121":
		case "9704000000000122":
		case "9704000000000123":
		case "9704000000000124":
		case "9704000000000125":
		case "9704000000000126":
		case "9704000000000127":
		case "9704000000000128":
		case "9704000000000129":
		case "9704000000000130":
		case "9704000000000131":
		case "9704000000000132":
			
		case "9704000000000133":
		case "9704000000000134":
		case "9704000000000135":
		case "9704000000000136":
		case "9704000000000137":
		case "9704000000000153":
		case "9736000000000153":
			
			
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
			
		case "04910000001":
		case "04910000002":
			
			
			response = "{\r\n" + 
					"  \"Data\": {\r\n" + 
					"    \"TransId\": \"682176\",\r\n" + 
					"    \"DateTime\": \"2022-01-11T01:56:32\",\r\n" + 
					"    \"CreditorAccount\": {\r\n" + 
					"      \"SourceNumber\": \""+customerId+"\",\r\n" + 
					"      \"SourceType\": \"ACC\",\r\n" + 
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
		case "9704000000000006":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"402\",\r\n" + 
					"  \"message\": \"Card number/Account not correct\"\r\n" + 
					"}";
			break;
		case "9704000000000003":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"403\",\r\n" + 
					"  \"message\": \"Card/Account status not valid\"\r\n" + 
					"}";
			break;
		case "9704000000000004":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"409\",\r\n" + 
					"  \"message\": \"Credit Card/Account number invalid or missing\"\r\n" + 
					"}";
			break;
		case "9704000000000005":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"404\",\r\n" + 
					"  \"message\": \"Card/Account type not valid\"\r\n" + 
					"}";
			break;
			
		case "9704000000000007":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"413\",\r\n" + 
					"  \"message\": \"Card number/account has expired\"\r\n" + 
					"}";
			break;
		case "9704000000000008":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"414\",\r\n" + 
					"  \"message\": \"Card number is in lost status\"\r\n" + 
					"}";
			break;
		case "9704000000000009":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"406\",\r\n" + 
					"  \"message\": \"Card/Account not activated\"\r\n" + 
					"}";
			break;
		case "9704000000000010":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"407\",\r\n" + 
					"  \"message\": \"Card/Account has been blocked\"\r\n" + 
					"}";
			break;
			
		case "9704000000000011":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"502\",\r\n" + 
					"  \"message\": \"Not eligible to use the service\"\r\n" + 
					"}";
			break;
			
		case "9704000000000012":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"410\",\r\n" + 
					"  \"message\": \"Beneficiary bank is not valid or has not joined the service\"\r\n" + 
					"}";
			break;
		case "9704000000000013":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"411\",\r\n" + 
					"  \"message\": \"Expired beneficiary card\"\r\n" + 
					"}";
			break;
		case "9704000000000014":
			response = "{\r\n" + 
					"  \"type\": \"ESB_ERROR\",\r\n" + 
					"  \"code\": \"412\",\r\n" + 
					"  \"message\": \"Transaction failed because destination card is in lost status\"\r\n" + 
					"}";
			break;
			
		case "9704000000000015":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0001\",\r\n" +
		            "  \"message\": \"data.creditorAccount.sourceNumber must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000016":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0002\",\r\n" +
		            "  \"message\": \"data.creditorAccount.SourceType must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000017":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0003\",\r\n" +
		            "  \"message\": \"Risk.BINId must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000055":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0011\",\r\n" +
		            "  \"message\": \"Risk.BINId must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000019":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0004\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card\"\r\n" +
		            "}";
		    break;
		case "9704000000000020":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0005\",\r\n" +
		            "  \"message\": \"Data.TransId must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000021":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0006\",\r\n" +
		            "  \"message\": \"Data.DateTime must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000022":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0007\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceNumber must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000023":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0008\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceType must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000024":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0017\",\r\n" +
		            "  \"message\": \"Risk must not be null\"\r\n" +
		            "}";
		    break;
		case "9704000000000025":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0021\",\r\n" +
		            "  \"message\": \"Data.TransId can not be a number\"\r\n" +
		            "}";
		    break;
		case "9704000000000026":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0022\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceNumber can not be a number\"\r\n" +
		            "}";
		    break;
		case "9704000000000027":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"101\",\r\n" +
		            "  \"message\": \"No data found\"\r\n" +
		            "}";
		    break;
		case "9704000000000028":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0012\",\r\n" +
		            "  \"message\": \"Data.TransId already exists\"\r\n" +
		            "}";
		    break;
		case "9704000000000029":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0013\",\r\n" +
		            "  \"message\": \"Data.DateTime is not in the correct format\"\r\n" +
		            "}";
		    break;
		case "9704000000000030":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0014\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card\"\r\n" +
		            "}";
		    break;
		case "9704000000000031":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"102\",\r\n" +
		            "  \"message\": \"Transaction ID not found\"\r\n" +
		            "}";
		    break;
		case "9704000000000032":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"503\",\r\n" +
		            "  \"message\": \"Transaction is duplicate\"\r\n" +
		            "}";
		    break;
		case "9704000000000033":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"600\",\r\n" +
		            "  \"message\": \"Client ID invalid\"\r\n" +
		            "}";
		    break;
		case "9704000000000034":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"990\",\r\n" +
		            "  \"message\": \"MAC invalid\"\r\n" +
		            "}";
		    break;
		case "9704000000000035":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"502\",\r\n" +
		            "  \"message\": \"Not eligible to use the service\"\r\n" +
		            "}";
		    break;
		case "9704000000000036":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"400\",\r\n" +
		            "  \"message\": \"Internal Server error\"\r\n" +
		            "}";
		    break;
		case "9704000000000037":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"991\",\r\n" +
		            "  \"message\": \"Unable connect to Napas system\"\r\n" +
		            "}";
		    break;
		case "9704000000000038":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"992\",\r\n" +
		            "  \"message\": \"Unable parse message from napas\"\r\n" +
		            "}";
		    break;
		case "9704000000000039":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"993\",\r\n" +
		            "  \"message\": \"Unable connect to T24 system\"\r\n" +
		            "}";
		    break;
		case "9704000000000040":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"994\",\r\n" +
		            "  \"message\": \"Unable connect to ERS system\"\r\n" +
		            "}";
		    break;
		case "9704000000000041":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"995\",\r\n" +
		            "  \"message\": \"Generate MAC failure\"\r\n" +
		            "}";
		    break;
		case "9704000000000042":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"997\",\r\n" +
		            "  \"message\": \"Unable connect to FE system\"\r\n" +
		            "}";
		    break;
		case "9704000000000043":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"999\",\r\n" +
		            "  \"message\": \"System has an error. Please contact bank for more details\"\r\n" +
		            "}";
		    break;
		case "9704000000000044":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"01\",\r\n" +
		            "  \"message\": \"Wait for confirmation\"\r\n" +
		            "}";
		    break;
		case "9704000000000045":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"04\",\r\n"+
		            " \"message\": \"Transaction pending payment\"\r\n" +
		            "}";
		    break;
		case "9704000000000046":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"028\",\r\n" +
		            "  \"message\": \"JSON request invalid\"\r\n" +
		            "}";
		    break;
		case "9704000000000047":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"68\",\r\n" +
		            "  \"message\": \"Unable get message from Napas system\"\r\n" +
		            "}";
		    break;
		case "9704000000000048":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"027\",\r\n" +
		            "  \"message\": \"Transactions rejected by internal systems\"\r\n" +
		            "}";
		    break;
		case "9704000000000049":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"029\",\r\n" +
		            "  \"message\": \"Transactions rejected by external systems\"\r\n" +
		            "}";
		    break;
		case "9704000000000050":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"103\",\r\n" +
		            "  \"message\": \"Original payment never received\"\r\n" +
		            "}";
		    break;
		case "9704000000000051":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"996\",\r\n" +
		            "  \"message\": \"Time out\"\r\n" +
		            "}";
		    break;
		case "9704000000000052":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"304\",\r\n" +
		            "  \"message\": \"The amount in the account is not enough to make the transaction\"\r\n" +
		            "}";
		    break;
		case "9704000000000053":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"301\",\r\n" +
		            "  \"message\": \"Amount exceeded daily transaction limit\"\r\n" +
		            "}";
		    break;
		case "9704000000000054":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"302\",\r\n" +
		            "  \"message\": \"Transaction amount exceeds the allowed limit\"\r\n" +
		            "}";
		    break;
		    
		    
		case "9704000000000138":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"06\",\r\n" +
		            "  \"message\": \"The transaction has been refunded\"\r\n" +
		            "}";
		    break;
		case "9704000000000139":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"08\",\r\n" +
		            "  \"message\": \"Backend response success\"\r\n" +
		            "}";
		    break;
		case "9704000000000140":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"303\",\r\n" +
		            "  \"message\": \"Transaction amount below allowable\"\r\n" +
		            "}";
		    break;
		case "9704000000000141":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"305\",\r\n" +
		            "  \"message\": \"Invalid transaction amount\"\r\n" +
		            "}";
		    break;
		case "9704000000000142":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"415\",\r\n" +
		            "  \"message\": \"Transaction amount exceeds the allowed limit for the day\"\r\n" +
		            "}";
		    break;
		case "9704000000000143":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"416\",\r\n" +
		            "  \"message\": \"Number of transactions exceeding the allowed limit in a day\"\r\n" +
		            "}";
		    break;
		case "9704000000000144":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"417\",\r\n" +
		            "  \"message\": \"Timeout from beneficiary bank\"\r\n" +
		            "}";
		    break;
		case "9704000000000145":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"418\",\r\n" +
		            "  \"message\": \"No transaction processing status messages from Napas\"\r\n" +
		            "}";
		    break;
		case "9704000000000146":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"501\",\r\n" +
		            "  \"message\": \"This transaction does not support refund\"\r\n" +
		            "}";
		    break;
		case "9704000000000147":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0022\",\r\n" +
		            "  \"message\": \"Data.TransId wrong format\"\r\n" +
		            "}";
		    break;
		case "9704000000000148":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0023\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceNumber can not be a number\"\r\n" +
		            "}";
		    break;
		case "9704000000000149":
		    response = "{\r\n" +
		            "  \"type\": \"ESB_ERROR\",\r\n" +
		            "  \"code\": \"0024\",\r\n" +
		            "  \"message\": \"Data.CreditorAccount.SourceNumber wrong format\"\r\n" +
		            "}";
		    break;
		    
		case "9704000000000150":
		    response = 
		            "{\r\n" +
		            "    \"type\": \"validate\",\r\n" +
		            "    \"code\": \"405\",\r\n" +
		            "    \"message\": \"Name on Card/Account not correct\"\r\n" +
		            "}";
		    break;
		    
		case "9704000000000151":
			 response =
	            "{\r\n" +
	            "    \"type\": \"validate\",\r\n" +
	            "    \"code\": \"1999\",\r\n" +
	            "    \"message\": \"Lỗi mới nè\"\r\n" +
	            "}";
			break;
			
		case "9704000000000152":
		    response =
		            "{\r\n" +
		            "    \"type\": \"validate\",\r\n" +
		            "    \"code\": \"500\",\r\n" +
		            "    \"message\": \"Lỗi hệ thống vui lòng thử lại sau\"\r\n" +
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
		case "04910000001":
		case "04910000002":
		case "9736000000000153":
			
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
				response = 
						" {\r\n" + 
						"    \"type\": \"validate\",\r\n" + 
						"    \"code\": \"304\",\r\n" + 
						"    \"message\": \"The amount in the account is not enough to make the transaction\"\r\n" + 
						"}";
				break;
				
				
			case "9704000000000056":
			    response ="{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"401\",\r\n" +
			            "    \"message\": \"Card number/Account not found\"\r\n" +
			            "  }";
			    break;
			case "9704000000000057":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"402\",\r\n" +
			            "    \"message\": \"Card number/Account not correct\"\r\n" +
			            "}";
			    break;
			case "9704000000000058":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"403\",\r\n" +
			            "    \"message\": \"Card/Account status not valid\"\r\n" +
			            "}";
			    break;
			case "9704000000000059":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"404\",\r\n" +
			            "    \"message\": \"Card/Account type not valid\"\r\n" +
			            "}";
			    break;
			case "9704000000000060":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"409\",\r\n" +
			            "    \"message\": \"Credit Card/Account number invalid or missing\"\r\n" +
			            "}";
			    break;
			case "9704000000000061":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"405\",\r\n" +
			            "    \"message\": \"Name on Card/Account not correct\"\r\n" +
			            "}";
			    break;
			case "9704000000000062":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"413\",\r\n" +
			            "    \"message\": \"Card number/account has expired\"\r\n" +
			            "}";
			    break;
			case "9704000000000063":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"414\",\r\n" +
			            "    \"message\": \"Card number is in lost status\"\r\n" +
			            "}";
			    break;
			case "9704000000000064":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"406\",\r\n" +
			            "    \"message\": \"Card/Account not activated\"\r\n" +
			            "}";
			    break;
			case "9704000000000065":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"407\",\r\n" +
			            "    \"message\": \"Card/Account has been blocked\"\r\n" +
			            "}";
			    break;
			case "9704000000000066":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"502\",\r\n" +
			            "    \"message\": \"Not eligible to use the service\"\r\n" +
			            "}";
			    break;
			case "9704000000000067":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"410\",\r\n" +
			            "    \"message\": \"Beneficiary bank is not valid or has not joined the service\"\r\n" +
			            "}";
			    break;
			case "9704000000000068":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"411\",\r\n" +
			            "    \"message\": \"Expired beneficiary card\"\r\n" +
			            "}";
			    break;
			case "9704000000000069":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"412\",\r\n" +
			            "    \"message\": \"Transaction failed because destination card is in lost status\"\r\n" +
			            "}";
			    break;
			case "9704000000000070":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"305\",\r\n" +
			            "    \"message\": \"Invalid transaction amount\"\r\n" +
			            "}";
			    break;
			case "9704000000000071":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"303\",\r\n" +
			            "    \"message\": \"Transaction amount below allowable\"\r\n" +
			            "}";
			    break;
			case "9704000000000072":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"400\",\r\n" +
			            "    \"message\": \"Internal Server error\"\r\n" +
			            "}";
			    break;
			case "9704000000000073":
			    response = 
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"991\",\r\n" +
			            "    \"message\": \"Unable connect to Napas system\"\r\n" +
			            "}";
			    break;
			case "9704000000000074":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"992\",\r\n" +
			            "    \"message\": \"Unable parse message from napas\"\r\n" +
			            "}";
			    break;
			case "9704000000000075":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"993\",\r\n" +
			            "    \"message\": \"Unable connect to T24 system\"\r\n" +
			            "}";
			    break;
			case "9704000000000076":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"994\",\r\n" +
			            "    \"message\": \"Unable connect to ERS system\"\r\n" +
			            "}";
			    break;
			case "9704000000000077":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"995\",\r\n" +
			            "    \"message\": \"Genarate MAC failure\"\r\n" +
			            "}";
			    break;
			case "9704000000000078":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"997\",\r\n" +
			            "    \"message\": \"Unable connect to FE system\"\r\n" +
			            "}";
			    break;
			case "9704000000000079":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"999\",\r\n" +
			            "    \"message\": \"System has an error. Please contact bank for more details\"\r\n" +
			            "}";
			    break;
			case "9704000000000080":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"01\",\r\n" +
			            "    \"message\": \"Wait for confirmation\"\r\n" +
			            "}";
			    break;
			case "9704000000000081":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"04\",\r\n" +
			            "    \"message\": \"Transaction pending payment\"\r\n" +
			            "}";
			    break;
			case "9704000000000082":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"028\",\r\n" +
			            "    \"message\": \"JSON request invalid\"\r\n" +
			            "}";
			    break;

			case "9704000000000083":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"68\",\r\n" +
			            "    \"message\": \"Unable get message from Napas system\"\r\n" +
			            "}";
			    break;
			case "9704000000000084":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"027\",\r\n" +
			            "    \"message\": \"Transactions rejected by internal systems\"\r\n" +
			            "}";
			    break;
			case "9704000000000085":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"029\",\r\n" +
			            "    \"message\": \"Transactions rejected by external systems\"\r\n" +
			            "}";
			    break;
			case "9704000000000086":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"103\",\r\n" +
			            "    \"message\": \"Original payment never received\"\r\n" +
			            "}";
			    break;
			case "9704000000000087":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"304\",\r\n" +
			            "    \"message\": \"The amount in the account is not enough to make the transaction\"\r\n" +
			            "}";
			    break;
			case "9704000000000088":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"301\",\r\n" +
			            "    \"message\": \"Amount exceeded daily transaction limit\"\r\n" +
			            "}";
			    break;
			case "9704000000000089":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"302\",\r\n" +
			            "    \"message\": \"Transaction amount exceeds the allowed limit\"\r\n" +
			            "}";
			    break;
			case "9704000000000090":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0001\",\r\n" +
			            "    \"message\": \"data.creditorAccount.sourceNumber must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000091":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0002\",\r\n" +
			            "    \"message\": \"data.creditorAccount.SourceType must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000092":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0003\",\r\n" +
			            "    \"message\": \"Risk.BINId must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000093":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0011\",\r\n" +
			            "    \"message\": \"Risk.BINId must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000094":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0004\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card\"\r\n" +
			            "}";
			    break;
			case "9704000000000095":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0005\",\r\n" +
			            "    \"message\": \"Data.TransId must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000096":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0006\",\r\n" +
			            "    \"message\": \"Data.DateTime must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000097":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0007\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceNumber must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000098":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0008\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceType must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000099":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0017\",\r\n" +
			            "    \"message\": \"Risk must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000100":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0021\",\r\n" +
			            "    \"message\": \"Data.TransId can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000101":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0022\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceNumber can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000102":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"101\",\r\n" +
			            "    \"message\": \"No data found\"\r\n" +
			            "}";
			    break;
			case "9704000000000103":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0012\",\r\n" +
			            "    \"message\": \"Data.TransId already exists\"\r\n" +
			            "}";
			    break;
			case "9704000000000104":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0013\",\r\n" +
			            "    \"message\": \"Data.DateTime is not in the correct format\"\r\n" +
			            "}";
			    break;
			case "9704000000000105":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0014\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceType beneficiary account type, ACC: account PAN: card\"\r\n" +
			            "}";
			    break;
			case "9704000000000106":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0016\",\r\n" +
			            "    \"message\": \"Risk.TransDesc needs to be less than 210 characters\"\r\n" +
			            "}";
			    break;
			case "9704000000000107":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0018\",\r\n" +
			            "    \"message\": \"Risk.TransDesc must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000108":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0019\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceName must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000109":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0020\",\r\n" +
			            "    \"message\": \"Risk.TransDesc do not use special characters\"\r\n" +
			            "}";
			    break;
			case "9704000000000110":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0024\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceName can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000111":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0025\",\r\n" +
			            "    \"message\": \"Risk.TransDesc can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000112":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"102\",\r\n" +
			            "    \"message\": \"Transaction ID not found\"\r\n" +
			            "}";
			    break;
			case "9704000000000113":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"503\",\r\n" +
			            "    \"message\": \"Transaction is duplicate\"\r\n" +
			            "}";
			    break;
			case "9704000000000114":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"600\",\r\n" +
			            "    \"message\": \"Client ID invalid\"\r\n" +
			            "}";
			    break;
			case "9704000000000115":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"990\",\r\n" +
			            "    \"message\": \"MAC invalid\"\r\n" +
			            "}";
			    break;
			case "9704000000000116":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"502\",\r\n" +
			            "    \"message\": \"Not eligible to use the service\"\r\n" +
			            "}";
			    break;
			    
			case "9704000000000117":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"06\",\r\n" +
			            "    \"message\": \"The transaction has been refunded\"\r\n" +
			            "}";
			    break;
			case "9704000000000118":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"08\",\r\n" +
			            "    \"message\": \"Backend response success\"\r\n" +
			            "}";
			    break;
			case "9704000000000119":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"415\",\r\n" +
			            "    \"message\": \"Transaction amount exceeds the allowed limit for the day\"\r\n" +
			            "}";
			    break;
			case "9704000000000120":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"416\",\r\n" +
			            "    \"message\": \"Number of transactions exceeding the allowed limit in a day\"\r\n" +
			            "}";
			    break;
			case "9704000000000121":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"417\",\r\n" +
			            "    \"message\": \"Timeout from beneficiary bank\"\r\n" +
			            "}";
			    break;
			case "9704000000000122":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"418\",\r\n" +
			            "    \"message\": \"No transaction processing status messages from Napas\"\r\n" +
			            "}";
			    break;
			case "9704000000000123":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"501\",\r\n" +
			            "    \"message\": \"This transaction does not support refund\"\r\n" +
			            "}";
			    break;
			case "9704000000000124":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"999\",\r\n" +
			            "    \"message\": \"System has an error. Please contact bank for more details\"\r\n" +
			            "}";
			    break;
			case "9704000000000125":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0009\",\r\n" +
			            "    \"message\": \"Data.InstructedAmount.Amount must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000126":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0010\",\r\n" +
			            "    \"message\": \"Data.InstructedAmount.Amount must not be null\"\r\n" +
			            "}";
			    break;
			case "9704000000000127":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0023\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceNumber can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000128":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0015\",\r\n" +
			            "    \"message\": \"Data.InstructedAmount.Amount limit per time\"\r\n" +
			            "}";
			    break;
			case "9704000000000129":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"0026\",\r\n" +
			            "    \"message\": \"Data.CreditorAccount.SourceName can not be a number\"\r\n" +
			            "}";
			    break;
			case "9704000000000130":
			    response =
			            "{\r\n" +
			            "    \"type\": \"validate\",\r\n" +
			            "    \"code\": \"500\",\r\n" +
			            "    \"message\": \"Lỗi hệ thống vui lòng thử lại sau\"\r\n" +
			            "}";
			    break;
			    
			case "9704000000000134":
				 response =
		            "{\r\n" +
		            "    \"type\": \"validate\",\r\n" +
		            "    \"code\": \"1999\",\r\n" +
		            "    \"message\": \"Lỗi mới nè\"\r\n" +
		            "}";
				break;
				
				
			// Retry thành công/pendding
			case "9704000000000135":
				if (test1 > 1){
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
					
				}else {
					response =
				            "{\r\n" +
						            "    \"type\": \"validate\",\r\n" +
						            "    \"code\": \"993\",\r\n" +
						            "    \"message\": \"Unable connect to T24 system\"\r\n" +
						            "}";
				}
			 test1++;
			break;
			
			case "9704000000000136":
				if (test2 > 1){
					response =
				            "{\r\n" +
				            "    \"type\": \"validate\",\r\n" +
				            "    \"code\": \"68\",\r\n" +
				            "    \"message\": \"Unable get message from Napas system\"\r\n" +  // pending
				            "}";
					
				}else {
					response =
				            "{\r\n" +
						            "    \"type\": \"validate\",\r\n" +
						            "    \"code\": \"993\",\r\n" +
						            "    \"message\": \"Unable connect to T24 system\"\r\n" +
						            "}";
				}
			 test2++;
			break;
			
			case "9704000000000137":
				if (test3 > 1){
					response =
				            "{\r\n" +
						            "    \"type\": \"validate\",\r\n" +
						            "    \"code\": \"999\",\r\n" +
						            "    \"message\": \"System has an error. Please contact bank for more details\"\r\n" +  // Thất bại
						            "}";  
					
				}else {
					response =
				            "{\r\n" +
						            "    \"type\": \"validate\",\r\n" +
						            "    \"code\": \"993\",\r\n" +
						            "    \"message\": \"Unable connect to T24 system\"\r\n" +
						            "}";
				}
			 test3++;
			break;
			
			case "9704000000000153":
			    response = "{\r\n" +
			            "  \"type\": \"ESB_ERROR\",\r\n" +
			            "  \"code\": \"996\",\r\n" +
			            "  \"message\": \"Time out\"\r\n" +
			            "}";
			    break;


			
		default:
			break;

		}

		return response;
	}
	

}
