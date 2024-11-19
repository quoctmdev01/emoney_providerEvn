package vn.paytech.provider.gateway.provider.evn;

import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.exception.RestException;

public class TestDataEvnHaNoi {

	public static String emualatorCheck(String customerId) {
		String responseStr = "";

		switch (customerId) {
		case "PD01000000096":
		case "PD01000000097":
		case "PD01000000098":
		case "PD01000000099":
		case "PD010000000100":
		case "PD010000000101":
		case "PD010000000102":
		case "PD010000000103":
		case "PD010000000104":
		case "PD010000000105":
		
			responseStr ="{\r\n"
					+ "  \"code\": \"000\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": [\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311656\",\r\n"
					+ "      \"totalAmount\": \"245721\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311657\",\r\n"
					+ "      \"totalAmount\": \"207131\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1300372566\",\r\n"
					+ "      \"totalAmount\": \"888160\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"2\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1300372567\",\r\n"
					+ "      \"totalAmount\": \"986748\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"2\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1303491853\",\r\n"
					+ "      \"totalAmount\": \"15337080\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"3\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1303491854\",\r\n"
					+ "      \"totalAmount\": \"1292916\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"3\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1306640968\",\r\n"
					+ "      \"totalAmount\": \"6890510\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"4\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1306640969\",\r\n"
					+ "      \"totalAmount\": \"765536\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"4\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1309799907\",\r\n"
					+ "      \"totalAmount\": \"348810\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"5\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1312911133\",\r\n"
					+ "      \"totalAmount\": \"16610110\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"6\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1312911134\",\r\n"
					+ "      \"totalAmount\": \"1400232\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"6\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1316025156\",\r\n"
					+ "      \"totalAmount\": \"22101984\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"01/07/2023 31/07/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"7\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1316025157\",\r\n"
					+ "      \"totalAmount\": \"2455530\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"01/07/2023 31/07/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"7\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1319192316\",\r\n"
					+ "      \"totalAmount\": \"12801240\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"01/08/2023 31/08/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"8\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1319192317\",\r\n"
					+ "      \"totalAmount\": \"1079145\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"01/08/2023 31/08/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"8\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1322409664\",\r\n"
					+ "      \"totalAmount\": \"15157800\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"01/09/2023 30/09/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"9\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1322409665\",\r\n"
					+ "      \"totalAmount\": \"1277803\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"01/09/2023 30/09/2023\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"9\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    }\r\n"
					+ "  ]\r\n"
					+ "}";
			break;
			
		case "PD010000000118":
		case "PD010000000119":
		case "PD010000000120":
			responseStr ="{\r\n"
					+ "  \"code\": \"000\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": [\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311656\",\r\n"
					+ "      \"totalAmount\": \"245721\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    }"
					+ "  ]\r\n"
					+ "}";
			break;
			
		case "PD010000000106":
		case "PD010000000107":
		case "PD010000000108":
		case "PD010000000109":
		case "PD010000000110":
		case "PD010000000112":
		case "PD010000000113":
		case "PD010000000114":
		case "PD010000000115":
		case "PD010000000116":
		case "PD010000000117":
			responseStr ="{\r\n"
					+ "  \"code\": \"000\",\r\n"
					+ "  \"message\": \"Thành công\",\r\n"
					+ "  \"data\": [\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311656\",\r\n"
					+ "      \"totalAmount\": \"245721\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"TD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311657\",\r\n"
					+ "      \"totalAmount\": \"207131\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1297311658\",\r\n"
					+ "      \"totalAmount\": \"888160\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VD\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"1\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"2\"\r\n"
					+ "    },\r\n"
					+ "    {\r\n"
					+ "      \"mgrCode\": \"PD2000\",\r\n"
					+ "      \"custCode\": \""+customerId+"\",\r\n"
					+ "      \"billId\": \"1300372567\",\r\n"
					+ "      \"totalAmount\": \"986748\",\r\n"
					+ "      \"custName\": \"Công ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Sông Nhuệ\",\r\n"
					+ "      \"custAddress\": \"Tầng 4, tầng 5 tòa nhà 21 tầng New House Xa La – khu đô thị Xa La – Phúc La – Hà Đông – Hà Nội\",\r\n"
					+ "      \"custSogcs\": \"PD20914\",\r\n"
					+ "      \"custType\": \"VC\",\r\n"
					+ "      \"custPeriodDate\": \"\",\r\n"
					+ "      \"custBillInfo\": null,\r\n"
					+ "      \"month\": \"2\",\r\n"
					+ "      \"year\": \"2023\",\r\n"
					+ "      \"period\": \"1\"\r\n"
					+ "    }\r\n"
					+ "  ]\r\n"
					+ "}";

		default:
			break;
		}

		return responseStr;
	}	
	
	public static String emualatorPay(String customerId, String billId, String transCode) {
		String responseStr = "";

		switch (customerId) {
		case "PD01000000096":
		case "PD01000000097":
		case "PD01000000098":
		case "PD01000000099":
		case "PD010000000100":
		case "PD010000000101":
		case "PD010000000102":
		case "PD010000000103":
			
		case "PD010000000104":
		case "PD010000000105":
			
		case "PD010000000106":
		case "PD010000000107":
		case "PD010000000108":
		case "PD010000000115":
			
			if (billId.equals("1297311656")) {
				responseStr ="{\"code\":\"000\",\"message\":\"Thành công\",\"data\":[{\"transId\":\""+transCode+"\",\"paymentDate\":\"20230726161828\"}]}";
			}else {
				responseStr ="{\"code\":\"0123123123123\",\"message\":\"pending\"}";
			}
			break;
		
		
		case "PD010000000109":
		case "PD010000000110":
		case "PD010000000112":
			
			if (billId.equals("1297311656") || billId.equals("1297311657")) {
				responseStr ="{\"code\":\"000\",\"message\":\"Thành công\",\"data\":[{\"transId\":\""+transCode+"\",\"paymentDate\":\"20230726161828\"}]}";
			}else {
				responseStr ="{\"code\":\"0123123123123\",\"message\":\"pending\"}";
			}
			break;
			
		
		case "PD010000000113":
		case "PD010000000114":
			
		case "PD010000000118":
		case "PD010000000119":
			responseStr ="{\"code\":\"0123123123123\",\"message\":\"pending\"}";
			break;
			
		case "PD010000000116":
		case "PD010000000117":
		case "PD010000000120":
			if (billId.equals("1297311656")) {
				responseStr ="{\"code\":\"0123123123123\",\"message\":\"pending\"}";
			}
			break;

		default:
			break;
		}

		return responseStr;
	}
	
	public static String emualatorInqiury(String customerId, String billId, String transCode) {
		String responseStr = "";

		switch (customerId) {
		case "PD01000000096":
		case "PD010000000106":
		case "PD010000000109":
			responseStr= "{\"totalRecord\":\"1\",\"totalPage\":\"1\",\"code\":\"000\",\"message\":\"Thành công\",\"data\":[{\"number\":\"1\",\"transId\":\"275216335\",\"billId\":\""+billId+"\",\"custCode\":\""+customerId+"\",\"custAddress\":\"Sau C23B/OT Cụm 2 - Xã Thọ Lộc - Huyện Phúc Thọ - TP.Hà Nội\",\"totalDebt\":\"1008169\",\"status\":\"Đã chấm nợ\",\"transCode\":\""+transCode+"\"}]}";
			
			break;
			
		case "PD01000000097":
		case "PD010000000107":
		case "PD010000000110":
			
			responseStr= "{\"code\":\"017\",\"message\":\"Không có dữ liệu trả về\"}";
			
			break;
			
		case "PD01000000098":
			responseStr= "{\"code\":\"109\",\"message\":\"ngày tìm kiếm chưa được nhập\"}";
			
			break;
		case "PD01000000099":
			responseStr= "{\"code\":\"023\",\"message\":\"Mã ngân hàng chưa được nhập\"}";
			break;
			
		case "PD010000000100":
			
			responseStr= "{\"code\":\"110\",\"message\":\"Trang phải lớn hơn 0\"}";
			break;
			
		case "PD010000000101":
			responseStr= "{\"code\":\"111\",\"message\":\"Chưa nhập số trang\"}";
			break;
			
		case "PD010000000102":
			responseStr= "{\"code\":\"050\",\"message\":\"Chưa nhập số trang\"}";
			break;
			
		case "PD010000000103":
			responseStr= "{\"code\":\"004\",\"message\":\"Chữ ký không hợp lệ\"}";
			break;
			
		case "PD010000000104":
			
			responseStr= "{\"code\":\"007\",\"message\":\"chưa nhập accAcountId\"}";
			break;
			
		case "PD010000000105":
			responseStr= "{\"code\":\"114\",\"message\":\"accCountId chưa khớp mã\"}";
			break;
			
		case "PD010000000118":
			
			responseStr= "{\"code\":\"007\",\"message\":\"chưa nhập accAcountId\"}";
			break;
			
		case "PD010000000119":
			
			responseStr= "{\"code\":\"114\",\"message\":\"accCountId chưa khớp mã\"}";
			break;
			
		case "PD010000000108":
		
		case "PD010000000112":
			
			
		case "PD010000000113":
		case "PD010000000114":
		
		case "PD010000000117":
			responseStr ="{\"code\":\"0123123123123\",\"message\":\"pending\"}";
			break;
			
		case "PD010000000115":
		case "PD010000000120":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code,"Kết nối timeout");
			
		case "PD010000000116":
			responseStr= "{\"code\":\"017\",\"message\":\"Không có dữ liệu trả về\"}";
			break;

		default:
			break;
		}

		return responseStr;
	}
	

}
