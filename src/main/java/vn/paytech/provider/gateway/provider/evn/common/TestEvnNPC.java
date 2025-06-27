package vn.paytech.provider.gateway.provider.evn.common;

import vn.paytech.provider.gateway.utils.EvnbacUtils;

public class TestEvnNPC {

	public static String emulatorQuery(String customerId, String paymentCycle) {
		String stringResponse = "";
		try {
			switch (customerId) {
			case "PA0900000001":
			case "PA0900000003":
			case "PA0900000004":
			case "PA1902000004":
				
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PA1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PA1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				
			case "PH1902000004":
				
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PH1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PH1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				
			case "PN1902000004":

				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PN1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PHN1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";

			case "PM1902000004":

				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PM1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PM1902", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";

				
			case "PA0900000002":
				if (paymentCycle!=null && paymentCycle.equalsIgnoreCase("03/2025")) {
					return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
							+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
							+ "<MESSAGE>\r\n"
							+ "    <DATA>\r\n"
							+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
							+ "        <F39>001</F39>\r\n"
							+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
							+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
							+ "    </DATA>\r\n"
							+ "</MESSAGE> \r\n"
							+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				}

				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				
			case "PA0900000005":
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>10000</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				
			case "PA0900000006":
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>1</F70>\r\n"
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>3</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>"+EvnbacUtils.EncryptBank(customerId, "jPXpvDZISs7B8tte1qPu2hWd")+"</F02>\r\n" // customerId
						+ "        <F04>347649</F04>\r\n" // amount
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F23>Dương Văn Thiết</F23>\r\n"
						+ "        <F29> Thôn Ngọc Cụ, xã Toàn Thắng, huyện Hiệp Hòa, tỉnh Bắc Giang</F29>\r\n"
						+ "        <F35>Tiền điện</F35>\r\n"
						+ "        <F36>TD</F36>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("234234", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>000</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PAY123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F70>0</F70>\r\n" // mã dichgj vụ
						+ "        <F78>1</F78>\r\n"
						+ "        <F79>4</F79>\r\n" // thang
						+ "        <F80>2025</F80>\r\n" // nam
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";

			case "PA0900000103":
			case "PH0900000103":
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F37>"+EvnbacUtils.EncryptBank("123123", "jPXpvDZISs7B8tte1qPu2hWd")+"</F37>\r\n" // BILLID
						+ "        <F39>031</F39>\r\n"
						+ "        <F47>"+EvnbacUtils.EncryptBank("PA0900", "jPXpvDZISs7B8tte1qPu2hWd")+"</F47>\r\n" // MaDL
						+ "        <F127>8A4962503857D8C4EA110B7CBC34E646DC8E9E8253715B92B273FC83028F7273</F127>\r\n" // 
						+ "    </DATA>\r\n"
						+ "</MESSAGE> \r\n"
						+ "]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";

			default:
				break;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return stringResponse;

	}
	
	
	public static String emulatorPay(String customerId, String billId) {
		String stringResponse = "";
		try {
			switch (customerId) {
			case "PA0900000001":
			case "PA0900000005":
			case "PA1902000004":
			case "PH1902000004":
			case "PN1902000004":
			case "PM1902000004":
				
				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:TransConfirmResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:TransConfirmReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>257FD3A07767E975730A64DC295AA383</F02>\r\n"
						+ "        <F04>440851</F04>\r\n"
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F12>14/04/2025 21:20:49</F12>\r\n"
						+ "        <F15>14-04-2025 21:20:49</F15>\r\n"
						+ "        <F22>211201</F22>\r\n"
						+ "        <F32>970461</F32>\r\n"
						+ "        <F37>91F9E1E6B6A72143CCDFFF77E8F49512</F37>\r\n"
						+ "        <F39>000</F39>\r\n"
						+ "        <F49>9EB4BE1DC2FAA788</F49>\r\n"
						+ "        <F70>1</F70>\r\n"
						+ "        <F127>9F7E1078D79AF6B1D7BA4D076EE83823B085A54EA836F7F4B273FC83028F7273</F127>\r\n"
						+ "    </DATA>\r\n"
						+ "</MESSAGE>\r\n"
						+ "]]></ns2:TransConfirmReturn></ns2:TransConfirmResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				
			case "PA0900000003":

				return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
						+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:TransConfirmResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:TransConfirmReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
						+ "<MESSAGE>\r\n"
						+ "    <DATA>\r\n"
						+ "        <F02>257FD3A07767E975730A64DC295AA383</F02>\r\n"
						+ "        <F04>440851</F04>\r\n"
						+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
						+ "        <F12>14/04/2025 21:20:49</F12>\r\n"
						+ "        <F15>14-04-2025 21:20:49</F15>\r\n"
						+ "        <F22>211201</F22>\r\n"
						+ "        <F32>970461</F32>\r\n"
						+ "        <F37>91F9E1E6B6A72143CCDFFF77E8F49512</F37>\r\n"
						+ "        <F39>999</F39>\r\n"
						+ "        <F40>lỗi cụ rồi</F40>\r\n"
						+ "        <F49>9EB4BE1DC2FAA788</F49>\r\n"
						+ "        <F70>1</F70>\r\n"
						+ "        <F127>9F7E1078D79AF6B1D7BA4D076EE83823B085A54EA836F7F4B273FC83028F7273</F127>\r\n"
						+ "    </DATA>\r\n"
						+ "</MESSAGE>\r\n"
						+ "]]></ns2:TransConfirmReturn></ns2:TransConfirmResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";

			case "PA0900000004":

				return stringResponse = "";
				
			case "PA0900000006":
				
					return stringResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
							+ "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:TransConfirmResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:TransConfirmReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n"
							+ "<MESSAGE>\r\n"
							+ "    <DATA>\r\n"
							+ "        <F02>257FD3A07767E975730A64DC295AA383</F02>\r\n"
							+ "        <F04>440851</F04>\r\n"
							+ "        <F11>"+EvnbacUtils.EncryptBank("000001", "jPXpvDZISs7B8tte1qPu2hWd")+"</F11>\r\n" // AuditNumber
							+ "        <F12>14/04/2025 21:20:49</F12>\r\n"
							+ "        <F15>14-04-2025 21:20:49</F15>\r\n"
							+ "        <F22>211201</F22>\r\n"
							+ "        <F32>970461</F32>\r\n"
							+ "        <F37>91F9E1E6B6A72143CCDFFF77E8F49512</F37>\r\n"
							+ "        <F39>000</F39>\r\n"
							+ "        <F40>Thành công</F40>\r\n"
							+ "        <F49>9EB4BE1DC2FAA788</F49>\r\n"
							+ "        <F70>1</F70>\r\n"
							+ "        <F127>9F7E1078D79AF6B1D7BA4D076EE83823B085A54EA836F7F4B273FC83028F7273</F127>\r\n"
							+ "    </DATA>\r\n"
							+ "</MESSAGE>\r\n"
							+ "]]></ns2:TransConfirmReturn></ns2:TransConfirmResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
				

				

			default:
				break;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return stringResponse;

	}
	
	public static void main(String[] args) throws Exception {
    	String input = "hallo";
		System.out.println("input: " + input);
		
		String inputEncrypt = EvnbacUtils.EncryptBank(input, "jPXpvDZISs7B8tte1qPu2hWd");
		System.out.println("inputEncrypt: " + inputEncrypt);
		
		String outPut = EvnbacUtils.DecryptBank(inputEncrypt, "jPXpvDZISs7B8tte1qPu2hWd");
		System.out.println("outPut: " + outPut);
	}

}
