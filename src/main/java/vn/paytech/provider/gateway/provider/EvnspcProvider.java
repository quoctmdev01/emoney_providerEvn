package vn.paytech.provider.gateway.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.rmi.RemoteException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;


@Component
@Scope("prototype")
public class EvnspcProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnspcProvider.class.getName());

	@Value("${evnspc.enable}")
	private boolean enable;
	@Value("${evnspc.url}")
	private String url;
	@Value("${evnspc.bankid}")
	private String bankid;

	OkHttpClient client;
	MediaType mediaType;
	String response;
	
	private static final Level LEVEL = Level.NONE;
	private String GET_CUSTOMER_FEE_INFO_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetCustomerFeeInfo><!--Optional:--><tem:BankID>BANK_ID</tem:BankID><!--Optional:--><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode></tem:GetCustomerFeeInfo></soapenv:Body></soapenv:Envelope>";
	private String PAY_BILL_FEES_BY_CUSTOMER_CODE_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>BANK_ID</tem:BankID><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode><tem:BillCodes><arr:string>BILL_CODE</arr:string></tem:BillCodes><tem:Amount><arr:long>AMOUNT_STR</arr:long></tem:Amount><tem:PayDate>PAY_DATE</tem:PayDate><tem:TransactionCode><arr:string>TRANSACTION_CODE</arr:string></tem:TransactionCode><tem:KyHieuHoaDon>KY_HIEU_HOA_DON</tem:KyHieuHoaDon><tem:DepartCode>DEPART_CODE</tem:DepartCode><tem:DaInHD>DA_IN_HD</tem:DaInHD></tem:PayBillFeesByCustomerCode></soapenv:Body></soapenv:Envelope>";
	private String PAYMENT_GET_INFO_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPaymentInfos><tem:BankID>BANK_ID</tem:BankID><tem:TuNgay>TU_NGAY</tem:TuNgay><tem:DenNgay>DEN_NGAY</tem:DenNgay><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode></tem:GetPaymentInfos></soapenv:Body></soapenv:Envelope>";
	private String CANCEL_BILL_BY_CUSTOMER_CODE = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:CancelBillFeesByCustomerCode><tem:BankID>BANK_ID</tem:BankID><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode><tem:BillCodes><arr:string>BILL_CODE</arr:string></tem:BillCodes><tem:Amount><arr:long>AMOUNT_STR</arr:long></tem:Amount><tem:CancelDate>CANCEL_DATE</tem:CancelDate><tem:TransactionCode><arr:string>TRANSACTION_CODE</arr:string></tem:TransactionCode></tem:CancelBillFeesByCustomerCode></soapenv:Body></soapenv:Envelope>";
	
	@PostConstruct
	public void init() {
		HttpLoggingInterceptor logging = new HttpLoggingInterceptor(
				new okhttp3.logging.HttpLoggingInterceptor.Logger() {

					@Override
					public void log(String message) {
						log.debug(message);
					}

				});

		logging.setLevel(LEVEL);

		client = new OkHttpClient().newBuilder().addInterceptor(logging).build();

		mediaType = MediaType.parse("text/xml");
	}

	// xử lý tra cứu nợ cước cho một mã khách hàng
	@Override
	public void authorize() {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}

		String payload = GET_CUSTOMER_FEE_INFO_PAYLOAD
				.replace("BANK_ID", bankid)
				.replace("CUSTOMER_CODE", order.getCustomerId());
		log.info("authorize request: " + payload);
		
		try {
			switch (order.getCustomerId()) {
			case "PB16000000010":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000010 test</a:Address><a:Bills><a:BillInfo><a:Amount>76125</a:Amount><a:BillCode>210810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>31379</a:Amount><a:BillCode>210910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000010</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 1</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000011":
				response  = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000011 test</a:Address><a:Bills><a:BillInfo><a:Amount>76235</a:Amount><a:BillCode>210810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>2127462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>23423</a:Amount><a:BillCode>210910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>2127462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000011</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 2</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000012":
				response  = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000012 test</a:Address><a:CustomerCode>PB16000000012</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 12</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000013":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ test mã PB16000000013</a:Address><a:Bills><a:BillInfo><a:Amount>98782</a:Amount><a:BillCode>220810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>3027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>12516</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>3027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000013</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 3</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000014":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ test mã PB16000000014</a:Address><a:Bills><a:BillInfo><a:Amount>788723</a:Amount><a:BillCode>220810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>4027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>72566</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>4027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000014</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 4</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000015":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ test mã PB16000000015</a:Address><a:Bills><a:BillInfo><a:Amount>873465</a:Amount><a:BillCode>220810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>5027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>34677</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>5027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000015</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 5</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000016":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ test mã PB16000000016</a:Address><a:Bills><a:BillInfo><a:Amount>276345</a:Amount><a:BillCode>220810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>6027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>23422</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>6027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000016</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 6</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			case "PB16000000017":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ test mã PB16000000017</a:Address><a:Bills><a:BillInfo><a:Amount>283746</a:Amount><a:BillCode>220810TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>7027462819</a:HoaDonID><a:Month>8</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo><a:BillInfo><a:Amount>2366</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>7027462919</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2021</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000017</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 7</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			default:
				response = requestEvnSPC(payload, "GetCustomerFeeInfo");
				break;
			}
			
			log.info("response authorize: " + response);
			
			invoice.setResponseData(response);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
	}

	@Override
	public void approve() throws Exception {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
		try {
			String data = invoice.getData();
			
			JsonNode invoiceDetailNode = mapper.readTree(data);
			
			String billCode = "";
			int indexHasBill = -1;
			String idHoaDon = invoice.getBillId();
			
			for (int i = 0; i < invoiceDetailNode.size(); i++) {
				for (int j = 0; j < invoiceDetailNode.get(i).size(); j++) {
					if (invoiceDetailNode.get(i).get(j).get("type").textValue().equals("BILLID")
							&& invoiceDetailNode.get(i).get(j).get("value").textValue().equals(idHoaDon)) {
						indexHasBill = i;
					}
				}
			}
			
			for (int i = 0; i < invoiceDetailNode.get(indexHasBill).size(); i++) {
				if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("BILLCODE")) {
					billCode = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
				}
			}
			
			String transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			
			String payload = PAY_BILL_FEES_BY_CUSTOMER_CODE_PAYLOAD
					.replace("BANK_ID", bankid)
					.replace("CUSTOMER_CODE", order.getCustomerId())
					.replace("BILL_CODE", billCode)
					.replace("AMOUNT_STR", String.valueOf(invoice.getAmount()))
					.replace("PAY_DATE", DateUtils.toGlobalFormat(new Date()))
					.replace("TRANSACTION_CODE", transactionCode)
					.replace("KY_HIEU_HOA_DON", "")
					.replace("DEPART_CODE", "")
					.replace("DA_IN_HD", "1");
			
				
			log.info("approve request: " + payload);
			
			try {				
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><PayBillFeesByCustomerCodeResponse xmlns=\"http://tempuri.org/\"><PayBillFeesByCustomerCodeResult><xs:schema id=\"NewDataSet\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns=\"\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\"><xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:MainDataTable=\"table\" msdata:UseCurrentLocale=\"true\"><xs:complexType><xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\"><xs:element name=\"table\"><xs:complexType><xs:sequence><xs:element name=\"TransactionCode\" type=\"xs:string\" minOccurs=\"0\"/><xs:element name=\"Status\" type=\"xs:string\" minOccurs=\"0\"/></xs:sequence></xs:complexType></xs:element></xs:choice></xs:complexType></xs:element></xs:schema><diffgr:diffgram xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\"><DocumentElement xmlns=\"\"><table diffgr:id=\"table1\" msdata:rowOrder=\"0\" diffgr:hasChanges=\"inserted\"><TransactionCode>TRANSACTION_CODE</TransactionCode><Status>STATUS_STR</Status></table></DocumentElement></diffgr:diffgram></PayBillFeesByCustomerCodeResult></PayBillFeesByCustomerCodeResponse></s:Body></s:Envelope>";
				
				String statusFake = "";
				switch (order.getCustomerId()) {
				case "PB16000000010":
					statusFake = "0";
					break;
				case "PB16000000011":
					statusFake = "1";
					break;
				case "PB16000000013":
					statusFake = "3";
					break;
				case "PB16000000014":
					statusFake = "4";
					break;
				case "PB16000000015":
					statusFake = "5";
					break;
				case "PB16000000016":
					statusFake = "6";
					break;
				case "PB16000000017":
					statusFake = "7";
					break;
				default:
					response = requestEvnSPC(payload, "PayBillFeesByCustomerCode");
					statusFake = "0";
					break;
				}
				
				response  = response.replace("TRANSACTION_CODE", transactionCode)
									.replace("STATUS_STR", statusFake);
				
				log.info("response approve: " + response);
				invoice.setResponseData(response);
				invoice.setRefId(transactionCode);
				
				Document document = parseXmlFromString(response);
				
				NodeList hiList = document.getElementsByTagName("Status");

				Node child = hiList.item(0);
				String name = child.getNodeName();
				String statusResponse = child.getTextContent();
				
				switch (statusResponse) {
				case "0":
					changeStatus(TransactionStatus.APPROVED);
					break;
				case "1":
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(CommonCode.SYSTEM_ERROR.code, "Xóa nợ không thành công, còn hóa đơn của kỳ/tháng trước đó chưa thanh toán");
				case "3":
				case "7":
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.INVOICE_PAID);
				case "4":
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(CommonCode.SYSTEM_ERROR);
				case "5":
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "Xóa nợ không thành công, không đủ tiền được phép thu / hết hạn mức EVN SPC");
				case "6":
				default:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.MERCHANT_ERROR);
				}
				
				
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				throw e;
			}
			
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw e;
		}
		
		
	}

	@Override
	public void parse() throws DOMException, Exception {
		log.info("parse: " + response);
		
		
		Long totalAmount = 0L;
		
		JSONObject jsonObject = XML.toJSONObject(response);
		
		JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope").getJSONObject("s:Body")
				.getJSONObject("GetCustomerFeeInfoResponse").getJSONObject("GetCustomerFeeInfoResult");
		
		// thông tin trả về từ ws của EVN SPC là trắng, không có thông tin nào của khách hàng
		if(Utils.isEmpty(jsonEnvelope.toString())) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		}
		
		try {
			String address =  jsonEnvelope.getString("a:Address");
			invoice.setPayerAddress(address);
			order.setPayerAddress(address);
//			lstVO.add(new VO("Địa chỉ", address, "DiaChiKH"));
			
			String name = jsonEnvelope.getString("a:Name");
			invoice.setPayerName(name);
			order.setPayerName(name);
//			lstVO.add(new VO("Tên KH", name, "TenKH"));
		} catch (Exception e) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy thông tin mã khách hàng");
		}
		
		
		
//		String danhSo = jsonEnvelope.getString("a:DanhSo");
//		lstVO.add(new VO("Danh số", danhSo, "DanhSo"));
		
//		String soCongTo = jsonEnvelope.getString("a:SoCongTo");
//		lstVO.add(new VO("Số công tơ", soCongTo, "SoCongTo"));
		
//		String soGhiChiSo = jsonEnvelope.getString("a:SoGhiChiSo");
//		lstVO.add(new VO("Số ghi chỉ cố", soGhiChiSo, "SoGhiChiSo"));
		
		try {
			JSONObject lstBills = jsonEnvelope.getJSONObject("a:Bills");
			
			if(lstBills.get("a:BillInfo") instanceof JSONArray) {
				JSONArray lstBillInfos = lstBills.getJSONArray("a:BillInfo");
				for(int i = 0 ; i < lstBillInfos.length(); i++) {
					List<VO> lstVO = new ArrayList<VO>();
					
					JSONObject billInfo = lstBillInfos.getJSONObject(i);
					totalAmount += billInfo.getLong("a:Amount");
					
					lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getLong("a:Amount")), "CURRENCY"));
					
					String billID = String.valueOf(billInfo.getLong("a:HoaDonID"));
					lstVO.add(new VO("ID HĐ", billID, "BILLID"));
					
					String billCode = billInfo.getString("a:BillCode");
					lstVO.add(new VO("Mã HĐ", billCode, "BILLCODE"));
					
					String thang = String.valueOf(billInfo.getInt("a:Month"));
					String nam = String.valueOf(billInfo.getInt("a:Year"));
					lstVO.add(new VO("Tháng", thang, "Thang"));
					lstVO.add(new VO("Năm", nam, "Nam"));
					
//					lstVO.add(new VO("Date", billCode.substring(2, 4) + "/" + billCode.substring(0, 2), "DATE"));
					
					String dot = billCode.substring(4, 5);
					lstVO.add(new VO("Đợt", dot, "DOT"));
					
					lstVO.add(new VO("Kỳ", billCode.substring(2, 4) + "/" + nam, "KYTT"));
					
					String maLoaiHoaDon = billCode.substring(5, 6);
					lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
					
					String maLoaiDichVu = billCode.substring(6, 8);
					lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
					
					invoiceDetail.add(lstVO);
				}
				
			} else if(lstBills.get("a:BillInfo") instanceof JSONObject) {
				List<VO> lstVO = new ArrayList<VO>();
				
				JSONObject billInfo = lstBills.getJSONObject("a:BillInfo");
				totalAmount += billInfo.getLong("a:Amount");
				
				lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getLong("a:Amount")), "CURRENCY"));
				
				String billID = String.valueOf(billInfo.getLong("a:HoaDonID"));
				lstVO.add(new VO("ID HĐ", billID, "BILLID"));
				
				String billCode = billInfo.getString("a:BillCode");
				lstVO.add(new VO("Mã HĐ", billCode, "BILLCODE"));
				
				String thang = String.valueOf(billInfo.getInt("a:Month"));
				String nam = String.valueOf(billInfo.getInt("a:Year"));
				lstVO.add(new VO("Tháng", thang, "Thang"));
				lstVO.add(new VO("Năm", nam, "Nam"));
				
				String ky = billCode.substring(4, 5);
				lstVO.add(new VO("Kỳ", ky, "KYTT"));
				
				String maLoaiHoaDon = billCode.substring(5, 6);
				lstVO.add(new VO("Mã loại HĐ", maLoaiHoaDon, "MaLoaiHD"));
				
				String maLoaiDichVu = billCode.substring(6, 8);
				lstVO.add(new VO("Mã loại DV", maLoaiDichVu, "MaLoaiDV"));
				
				invoiceDetail.add(lstVO);
			}
			
			invoice.setAmount(totalAmount);
			
		} catch (Exception e) {
			log.info(e.getMessage(), e);
			throw new RestException(MerchantCode.INVOICE_PAID, order);
		}
	}
	
	public Document parseXmlFromString(String xmlString)
			throws ParserConfigurationException, SAXException, IOException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		InputStream inputStream = new ByteArrayInputStream(xmlString.getBytes());
		Document document = builder.parse(inputStream);
		return document;
	}

	@Override
	public void cancel() throws IOException, ParseException {
		log.info("Cancel request: " + Utils.getRefundId(invoice.getId()) + " " + invoice.getCustomerId());
		
		String tuNgay = DateUtils.toGlobalFormat(DateUtils.getStartTime(DateUtils.toString(invoice.getUpdateDate(), JConstants.YYYYMMDD)));
		String denNgay = DateUtils.toGlobalFormat(DateUtils.getEndTime(DateUtils.toString(invoice.getUpdateDate(), JConstants.YYYYMMDD)));
		String transactionCode = invoice.getRefId();
		
		String payloadGetPaymentInfo = PAYMENT_GET_INFO_PAYLOAD.replace("BANK_ID", bankid)
																.replace("TU_NGAY", tuNgay)
																.replace("DEN_NGAY", denNgay)
																.replace("TRANSACTION_CODE", transactionCode);
		
		response = requestEvnSPC(payloadGetPaymentInfo, "GetPaymentInfos");
		
		log.info("GetPaymentInfos response: " + response);
				
		// parse response GetPaymentInfos
		JSONObject jsonObject = XML.toJSONObject(response);
				
		JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope").getJSONObject("s:Body")
				.getJSONObject("GetPaymentInfosResponse").getJSONObject("GetPaymentInfosResult")
				;
				
		// thông tin trả về từ ws của EVN SPC là trắng, không có thông tin nào của khách hàng
		if(Utils.isEmpty(jsonEnvelope.toString())) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		
		try {
			JSONObject paymentInfo = jsonEnvelope.getJSONObject("a:PaymentInfo");
			String amount = String.valueOf(paymentInfo.getLong("a:Amount"));
			
//			String hoaDonId = String.valueOf(paymentInfo.getLong("a:HoaDonID"));
			String data = invoice.getData();
			
			JsonNode invoiceDetailNode = mapper.readTree(data);
			
			String billCode = "";
			int indexHasBill = -1;
			String idHoaDon = invoice.getBillId();
			
			for (int i = 0; i < invoiceDetailNode.size(); i++) {
				for (int j = 0; j < invoiceDetailNode.get(i).size(); j++) {
					if (invoiceDetailNode.get(i).get(j).get("type").textValue().equals("BILLID")
							&& invoiceDetailNode.get(i).get(j).get("value").textValue().equals(idHoaDon)) {
						indexHasBill = i;
					}
				}
			}
			
			for (int i = 0; i < invoiceDetailNode.get(indexHasBill).size(); i++) {
				if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("BILLCODE")) {
					billCode = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
				}
			}
			
			
			
			String payloadCancelBillByCustomerCode = CANCEL_BILL_BY_CUSTOMER_CODE.replace("BANK_ID", bankid)
																					.replace("CUSTOMER_CODE", invoice.getCustomerId())
																					.replace("BILL_CODE", billCode)
																					.replace("AMOUNT_STR", amount)
																					.replace("CANCEL_DATE", DateUtils.toGlobalFormat(new Date()))
																					.replace("TRANSACTION_CODE", transactionCode);
			
			log.info("CancelBillFeesByCustomerCode request: " + payloadCancelBillByCustomerCode);
			
			response = requestEvnSPC(payloadCancelBillByCustomerCode, "CancelBillFeesByCustomerCode");
			
			log.info("CancelBillFeesByCustomerCode response: " + response);
			
			// parse response CancelBillFeesByCustomerCode
			JSONObject jsonObjectCancel = XML.toJSONObject(response);
			int jsonEnvelopeCancelStatus = jsonObjectCancel.getJSONObject("s:Envelope").getJSONObject("s:Body")
					.getJSONObject("CancelBillFeesByCustomerCodeResponse").getInt("CancelBillFeesByCustomerCodeResult");
			
			switch (jsonEnvelopeCancelStatus) {
			case 0:
				changeStatus(TransactionStatus.REFUNDED);
				break;
			case 1:
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
			case 2:
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Hủy giao dịch thất bại do gateway truyền sai số tiền");
			case 3:
				throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
			default:
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
			}
		} catch (Exception e) {
			throw e;
		}
		
		
		
//		log.info(response);
	}

	@Override
	public void inquiry() throws RemoteException, JsonProcessingException {
		// TODO Auto-generated method stub
		
	}
	
	private String requestEvnSPC(String payload, String action) throws IOException {
		RequestBody body = RequestBody.create(payload, mediaType);
		Request request = new Request.Builder().url(url).method("POST", body)
				.addHeader("Content-Type", "text/xml")
				.addHeader("SOAPAction", "http://tempuri.org/IPaymentService/" + action)
				.build();

		Response response = client.newCall(request).execute();

		return response.body().string();
	}
}
