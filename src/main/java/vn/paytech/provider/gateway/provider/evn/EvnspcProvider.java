package vn.paytech.provider.gateway.provider.evn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.rmi.RemoteException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.axis.AxisFault;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.BillInfo;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.PaymentInfo;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.tempuri.BasicHttpBinding_IPaymentServiceStub;
import org.tempuri.GetBillByBankResponseGetBillByBankResult;
import org.tempuri.GetHanMucTienThuResponseGetHanMucTienThuResult;
import org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;

import okhttp3.ConnectionPool;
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
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeDataResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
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

	private BasicHttpBinding_IPaymentServiceStub evnspcService = null;

	OkHttpClient client;
	MediaType mediaType;
	String response;
	String lineSeparator = "\n";

	String transactionCode;
	
	private static int test = 0;

	private static final Level LEVEL = Level.NONE;
	private String GET_CUSTOMER_FEE_INFO_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetCustomerFeeInfo><!--Optional:--><tem:BankID>BANK_ID</tem:BankID><!--Optional:--><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode></tem:GetCustomerFeeInfo></soapenv:Body></soapenv:Envelope>";
	private String PAY_BILL_FEES_BY_CUSTOMER_CODE_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>BANK_ID</tem:BankID><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode><tem:BillCodes><arr:string>BILL_CODE</arr:string></tem:BillCodes><tem:Amount><arr:long>AMOUNT_STR</arr:long></tem:Amount><tem:PayDate>PAY_DATE</tem:PayDate><tem:TransactionCode><arr:string>TRANSACTION_CODE</arr:string></tem:TransactionCode><tem:KyHieuHoaDon>KY_HIEU_HOA_DON</tem:KyHieuHoaDon><tem:DepartCode>DEPART_CODE</tem:DepartCode><tem:DaInHD>DA_IN_HD</tem:DaInHD></tem:PayBillFeesByCustomerCode></soapenv:Body></soapenv:Envelope>";
	private String PAYMENT_GET_INFO_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPaymentInfos><tem:BankID>BANK_ID</tem:BankID><tem:TuNgay>TU_NGAY</tem:TuNgay><tem:DenNgay>DEN_NGAY</tem:DenNgay><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode></tem:GetPaymentInfos></soapenv:Body></soapenv:Envelope>";
	private String CANCEL_BILL_BY_CUSTOMER_CODE = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:CancelBillFeesByCustomerCode><tem:BankID>BANK_ID</tem:BankID><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode><tem:BillCodes><arr:string>BILL_CODE</arr:string></tem:BillCodes><tem:Amount><arr:long>AMOUNT_STR</arr:long></tem:Amount><tem:CancelDate>CANCEL_DATE</tem:CancelDate><tem:TransactionCode><arr:string>TRANSACTION_CODE</arr:string></tem:TransactionCode></tem:CancelBillFeesByCustomerCode></soapenv:Body></soapenv:Envelope>";
	private String GET_PHIEU_THU_TIEN_DIEN = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienDien><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienDien></soapenv:Body></soapenv:Envelope>";
	private String GET_PHIEU_THU_TIEN_CSPK = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienCSPK><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienCSPK></soapenv:Body></soapenv:Envelope>";
	private String GET_PHIEU_THU_TIEN_DV = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienDichVu><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:LoaiHDon>LOAI_HOADON</tem:LoaiHDon><tem:LoaiPSinh>LOAI_PS</tem:LoaiPSinh><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienDichVu></soapenv:Body></soapenv:Envelope>";
	private String CHECK_BILL = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:CheckBill><tem:CustomerCode>CUSTOMER_CODE</tem:CustomerCode><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:BankID>BANK_ID</tem:BankID></tem:CheckBill></soapenv:Body></soapenv:Envelope>";

	@PostConstruct
	public void init() throws MalformedURLException, AxisFault {
		HttpLoggingInterceptor logging = new HttpLoggingInterceptor(
				new okhttp3.logging.HttpLoggingInterceptor.Logger() {

					@Override
					public void log(String message) {
						log.debug(message);
					}

				});

		logging.setLevel(LEVEL);

		client = new OkHttpClient().newBuilder().connectionPool(new ConnectionPool(30, 5, TimeUnit.MINUTES))
				.callTimeout(60, TimeUnit.SECONDS).connectTimeout(60, TimeUnit.SECONDS)
				.readTimeout(60, TimeUnit.SECONDS).addInterceptor(logging).build();

		mediaType = MediaType.parse("text/xml");

		lineSeparator = System.getProperty("line.separator");

		// try soap by webservice client
		if (evnspcService == null) {
			URL oUrl = new URL(url);
			evnspcService = new BasicHttpBinding_IPaymentServiceStub(oUrl, null);
			evnspcService.setTimeout(60000);
		}
	}

	// xử lý tra cứu nợ cước cho một mã khách hàng
	@Override
	public void authorize() throws Exception {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		String idHoaDon = invoice.getBillId();
		if (Utils.isEmpty(transactionCode) && Utils.isNotEmpty(idHoaDon)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			invoice.setRefId(transactionCode);
			log.info("transactionCode: " + transactionCode);
		}

		// check nợ
		log.info("request getCustomerFeeInfo -> bankid: " + bankid + ", customerCode: " + order.getCustomerId());
		CustomerInfo customerInfo = new CustomerInfo();
		if (Utils.isProduct(env)) {
			customerInfo = evnspcService.getCustomerFeeInfo(bankid, order.getCustomerId());
		} else {
			Calendar tempNgay = Calendar.getInstance();

			switch (order.getCustomerId()) {
			
			// case timeout ngay
			case "PB16000000018":
				customerInfo.setName("Test KH 1");
				customerInfo.setAddress("Address test KH 1");

				BillInfo bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);

				BillInfo[] billsTemp = new BillInfo[] { bill1 };
				customerInfo.setBills(billsTemp);
				break;
				
			/*
			 * case 2 hóa đơn
			 * 
			 */
			// case 2 hóa đơn thành công
			case "PB16000001111":
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				BillInfo bill2 = new BillInfo(200000L, "230115VC", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);

				 billsTemp = new BillInfo[] { bill1,bill2 };
				customerInfo.setBills(billsTemp);
				break;	
			// case nhiều hóa đơn thành công 1, pending 1
			case "PB16000000020":
				customerInfo.setName("Test KH 3");
				customerInfo.setAddress("Address test KH 3");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(110000L, "230110TD", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;
			// case nhiều hóa đơn thành công 1, failed 1
			case "PB16000000021":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(110000L, "230110TD", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;
				
				
				
				
				
			// case nhiều hóa đơn thành công 1, timeout 1
			case "PB16000000024":
			case "PB16000000022":
			case "PB16000000023":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(110000L, "230110TD", tempNgay, 456789, 2, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;

			case "PB16000000099":
				// nhieu ky
//				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";

				// 2 ky
//				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000009 test</a:Address><a:Bills><a:BillInfo><a:Amount>378465</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462627</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>76236</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462374</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000009</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 0</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";

				// 1 ky nhieu hoa don
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(110000L, "230210TD", tempNgay, 456789, 2, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;
				
			
			
			
			
				
			case "PB16000000011":
			case "PB16000000012":
			
			
			
			case "PB16000000017":
			case "PB16000000224":
			case "PB16000000225":
			
			
				
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				BillInfo bill3 = new BillInfo(111111L, "230120TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(110000L, "230210TD", tempNgay, 456789, 2, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill3, bill2 };
				customerInfo.setBills(billsTemp);
				
				break;
			case "PB16000000226":
			case "PB16000000227":
			case "PB16000000221":
			case "PB16000000222":
			case "PB16000000220":
			case "PB16000000228":
			
			case "PB16000000006":
			case "PB16000000007":
			case "PB16000000008":
			case "PB16000000009":
			case "PB16000000223":
			case "PB16000000013":
			case "PB16000000014":
			case "PB16000000015":
			case "PB16000000016":
			case "PB16000000019":
			case "PB16000000244":
			case "PB16000000245":
			case "PB16000000246":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(100000L, "230120TD", tempNgay, 456456, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(100000L, "230210TD", tempNgay, 789789, 2, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2, bill3 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000000010":
			case "PB16000001114":
			case "PB16000001115":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(100000L, "230120TD", tempNgay, 456456, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(100000L, "230210TD", tempNgay, 789789, 2, 1, tempNgay, "1", 2023);
				BillInfo bill4 = new BillInfo(100000L, "230310TD", tempNgay, 123456, 3, 1, tempNgay, "1", 2023);
				BillInfo bill5 = new BillInfo(100000L, "230410TD", tempNgay, 456789, 4, 1, tempNgay, "1", 2023);
				BillInfo bill6 = new BillInfo(100000L, "230510TD", tempNgay, 123789, 5, 1, tempNgay, "1", 2023);
				BillInfo bill7 = new BillInfo(100000L, "230610TD", tempNgay, 111111, 6, 1, tempNgay, "1", 2023);
				BillInfo bill8 = new BillInfo(100000L, "230710TD", tempNgay, 222222, 7, 1, tempNgay, "1", 2023);
				BillInfo bill9 = new BillInfo(100000L, "230810TD", tempNgay, 333333, 8, 1, tempNgay, "1", 2023);
				BillInfo bill10 = new BillInfo(100000L, "230910TD", tempNgay, 333333, 9, 1, tempNgay, "1", 2023);
				BillInfo bill11 = new BillInfo(100000L, "231010TD", tempNgay, 444444, 10, 1, tempNgay, "1", 2023);
				BillInfo bill12 = new BillInfo(100000L, "231110TD", tempNgay, 555555, 11, 1, tempNgay, "1", 2023);
				BillInfo bill13 = new BillInfo(100000L, "231210TD", tempNgay, 666666, 12, 1, tempNgay, "1", 2023);
				BillInfo bill14 = new BillInfo(100000L, "240110TD", tempNgay, 777777, 1, 1, tempNgay, "1", 2024);
				BillInfo bill15 = new BillInfo(100000L, "240210TD", tempNgay, 888888, 2, 1, tempNgay, "1", 2024);
				
				billsTemp = new BillInfo[] { bill1, bill2, bill3, bill4, bill5, bill6, bill7, bill8, bill9, bill10, bill11, bill12, bill13, bill14, bill15 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000000229":
			case "PB16000000230":
			case "PB16000000231":
			case "PB16000000232":
			case "PB16000000233":
			case "PB16000000234":
			case "PB16000000240":
			case "PB16000000241":
			case "PB16000000242":
			
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(100000L, "230120TD", tempNgay, 456456, 1, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;
			case "PB16000000235":
			case "PB16000000236":
			case "PB16000000237":
			case "PB16000000238":
			case "PB16000000239":
			case "PB16000000243":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1 };
				customerInfo.setBills(billsTemp);
				break;
				/*
				 * case 2 kỳ
				 * 
				 */
			case "PB16000001112":
			case "PB16000001113":
				customerInfo.setName("Test KH 3");
				customerInfo.setAddress("Address test KH 3");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123456, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(140000L, "230210TD", tempNgay, 456789, 2, 1, tempNgay, "2", 2023);

				billsTemp = new BillInfo[] { bill1, bill2 };
				customerInfo.setBills(billsTemp);
				break;
			case "PB16000000247":
				customerInfo.setName("Test KH 3");
				customerInfo.setAddress("Address test KH 3");

				billsTemp = new BillInfo[] {  };
				customerInfo.setBills(billsTemp);
				break;
			case "PB16000000248":
				customerInfo =null;
				break;
				
				// case 2 hóa đơn thành công
			case "PB16000001101":
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(200000L, "230115VC", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);

				billsTemp = new BillInfo[] { bill1,bill2 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000001102":
			case "PB16000001103":
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(200000L, "230115VC", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(200000L, "230215TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

				billsTemp = new BillInfo[] { bill1,bill2,bill3 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000001104":
			case "PB16000001105":
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill2 = new BillInfo(200000L, "230115VC", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(200000L, "230215TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

				billsTemp = new BillInfo[] {bill2,bill3 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000001106":
			case "PB16000001107":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(100000L, "230120CD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);
				bill3 = new BillInfo(100000L, "230110DC", tempNgay, 789789, 2, 1, tempNgay, "2", 2023);
				bill4 = new BillInfo(100000L, "230210VC", tempNgay, 123456, 3, 1, tempNgay, "3", 2023);
				
				billsTemp = new BillInfo[] {bill1,bill2,bill3,bill4 };
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000001108":
			case "PB16000001109":
				customerInfo.setName("Test KH " + order.getCustomerId());
				customerInfo.setAddress("Address test KH " + order.getCustomerId());

				bill1 = new BillInfo(100000L, "230710TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(100000L, "230820CD", tempNgay, 456456, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(100000L, "230810DC", tempNgay, 789789, 2, 1, tempNgay, "1", 2023);
				 bill4 = new BillInfo(100000L, "230910VC", tempNgay, 123456, 3, 1, tempNgay, "1", 2023);
				 bill5 = new BillInfo(100000L, "231010DD", tempNgay, 456789, 4, 1, tempNgay, "1", 2023);
				 bill6 = new BillInfo(100000L, "231110TD", tempNgay, 909090, 4, 1, tempNgay, "1", 2023);

				
				
				billsTemp = new BillInfo[] { bill1, bill2, bill3, bill4, bill5, bill6};
				customerInfo.setBills(billsTemp);
				break;
				
			case "PB16000001110":
				if (test % 2 == 0 && order.getPaymentCycle() != null && order.getPaymentCycle().equals("01/2023")) {
					customerInfo.setName("Test KH 1111");
					customerInfo.setAddress("Address test KH 1111");

					
				} else {
					customerInfo.setName("Test KH 1111");
					customerInfo.setAddress("Address test KH 1111");

					bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
					bill2 = new BillInfo(200000L, "230115VC", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
					bill3 = new BillInfo(200000L, "230215TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

					billsTemp = new BillInfo[] { bill1,bill2,bill3 };
					customerInfo.setBills(billsTemp);
					
				}
				test++;
				break;
				
			case "PB16000001011":
				if (order.getPaymentCycle() != null && order.getPaymentCycle().equals("02/2023")) {
					customerInfo.setName("Test KH 1111");
					customerInfo.setAddress("Address test KH 1111");

					bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
					

					billsTemp = new BillInfo[] { bill1 };
					customerInfo.setBills(billsTemp);

					
				} else {
					customerInfo.setName("Test KH 1111");
					customerInfo.setAddress("Address test KH 1111");

					bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
					bill2 = new BillInfo(200000L, "230215TD", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
					bill3 = new BillInfo(200000L, "230315TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

					billsTemp = new BillInfo[] { bill1,bill2,bill3 };
					customerInfo.setBills(billsTemp);
					
				}
				
			case "PB16000001013":
				
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(200000L, "230215TD", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(200000L, "230315TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

				billsTemp = new BillInfo[] { bill1,bill2,bill3 };
				customerInfo.setBills(billsTemp);



				break;
				
			case "PB16000001012":
				
				customerInfo.setName("Test KH 1111");
				customerInfo.setAddress("Address test KH 1111");

				bill1 = new BillInfo(100000L, "230110TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
				bill2 = new BillInfo(200000L, "230215TD", tempNgay, 456789, 1, 1, tempNgay, "1", 2023);
				bill3 = new BillInfo(200000L, "230315TD", tempNgay, 456456, 1, 1, tempNgay, "2", 2023);

				billsTemp = new BillInfo[] { bill1,bill2,bill3 };
				customerInfo.setBills(billsTemp);



				break;
				
			default:
				customerInfo = evnspcService.getCustomerFeeInfo(bankid, order.getCustomerId());
				break;
			}
		}

		String customerInfoStr = mapper.writeValueAsString(customerInfo);
		invoice.setResponseAuthorize(customerInfoStr);
		log.info("getCustomerFeeInfo response -> " + customerInfoStr);

		if (customerInfo == null) {
			log.info("customerInfo response null -> Không tìm thấy thông tin mã khách hàng");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		}

		String address = customerInfo.getAddress();
		invoice.setPayerAddress(address);
		order.setPayerAddress(address);

		String name = customerInfo.getName();
		invoice.setPayerName(name);
		order.setPayerName(name);

		BillInfo[] billList = customerInfo.getBills();

		// thêm 1 hóa đơn nữa vào để test nếu trong cùng 1 kỳ có trả về nhiều hóa đơn
//		if (Utils.isNotProduct(env)) {
//			BillInfo[] newBillListDev = new BillInfo[billList.length + 1];
//			for (int i = 0; i < billList.length; i++) {
//				newBillListDev[i] = billList[i];
//			}
//
//			Calendar tempNgay = Calendar.getInstance();
//			BillInfo newBill = new BillInfo(123123L, "230210TD", tempNgay, 123123, 1, 1, tempNgay, "1", 2023);
//			newBillListDev[billList.length] = newBill;
//
//			billList = newBillListDev;
//		}

		log.info("billList: " + mapper.writeValueAsString(billList));

		if (billList.length < 1) {
			throw new RestException(MerchantCode.INVOICE_PAID, order);
		}

		Long totalAmount = 0L;

		// hóa đơn xa nhất là hóa đơn đầu tiên trong danh sách
		BillInfo billInfoXaNhat = billList[0];

		// lấy toàn bộ hóa đơn cùng tháng và năm với hóa đơn xa nhất
		for (BillInfo billInfo : billList) {
//			billInfo.getAmount();
//			billInfo.getBillCode();
//			billInfo.getHoaDonID();
//			billInfo.getMonth();
//			billInfo.getYear();
//			billInfo.getTuNgay();
//			billInfo.getDenNgay();

			List<VO> lstVO = new ArrayList<VO>();
			
			if(order.isKyXaNhat()) {
				if (billInfo.getMonth().equals(billInfoXaNhat.getMonth())
						&& billInfo.getYear().equals(billInfoXaNhat.getYear())
				) {
					if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(billInfo.getHoaDonID()))) {
						totalAmount += billInfo.getAmount();
						lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
		
						lstVO.add(new VO("ID HĐ", String.valueOf(billInfo.getHoaDonID()), "BILLID"));
		
						lstVO.add(new VO("Mã HĐ", billInfo.getBillCode(), "BILLCODE"));
		
						lstVO.add(new VO("Tháng", String.valueOf(billInfo.getMonth()), "Thang"));
						lstVO.add(new VO("Năm", String.valueOf(billInfo.getYear()), "Nam"));
		
						String dot = billInfo.getBillCode().substring(4, 5);
						lstVO.add(new VO("Đợt", dot, "DOT"));
		
						lstVO.add(new VO("Kỳ", billInfo.getBillCode().substring(2, 4) + "/" + billInfo.getYear(), "KYTT"));
		
						String maLoaiHoaDon = billInfo.getBillCode().substring(5, 6);
						lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
		
						String maLoaiDichVu = billInfo.getBillCode().substring(6, 8);
						lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
		
						invoiceDetail.add(lstVO);
					}
				}
			} else {
				if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(billInfo.getHoaDonID()))) {
					totalAmount += billInfo.getAmount();
					lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
	
					lstVO.add(new VO("ID HĐ", String.valueOf(billInfo.getHoaDonID()), "BILLID"));
	
					lstVO.add(new VO("Mã HĐ", billInfo.getBillCode(), "BILLCODE"));
	
					lstVO.add(new VO("Tháng", String.valueOf(billInfo.getMonth()), "Thang"));
					lstVO.add(new VO("Năm", String.valueOf(billInfo.getYear()), "Nam"));
	
					String dot = billInfo.getBillCode().substring(4, 5);
					lstVO.add(new VO("Đợt", dot, "DOT"));
	
					lstVO.add(new VO("Kỳ", billInfo.getBillCode().substring(2, 4) + "/" + billInfo.getYear(), "KYTT"));
	
					String maLoaiHoaDon = billInfo.getBillCode().substring(5, 6);
					lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
	
					String maLoaiDichVu = billInfo.getBillCode().substring(6, 8);
					lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
	
					invoiceDetail.add(lstVO);
				}
			}

//			if (billInfo.getMonth().equals(billInfoXaNhat.getMonth())
//					&& billInfo.getYear().equals(billInfoXaNhat.getYear())
//					&& order.isKyXaNhat()
//			) {
//				if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(billInfo.getHoaDonID()))) {
//					totalAmount += billInfo.getAmount();
//					lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
//	
//					lstVO.add(new VO("ID HĐ", String.valueOf(billInfo.getHoaDonID()), "BILLID"));
//	
//					lstVO.add(new VO("Mã HĐ", billInfo.getBillCode(), "BILLCODE"));
//	
//					lstVO.add(new VO("Tháng", String.valueOf(billInfo.getMonth()), "Thang"));
//					lstVO.add(new VO("Năm", String.valueOf(billInfo.getYear()), "Nam"));
//	
//					String dot = billInfo.getBillCode().substring(4, 5);
//					lstVO.add(new VO("Đợt", dot, "DOT"));
//	
//					lstVO.add(new VO("Kỳ", billInfo.getBillCode().substring(2, 4) + "/" + billInfo.getYear(), "KYTT"));
//	
//					String maLoaiHoaDon = billInfo.getBillCode().substring(5, 6);
//					lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
//	
//					String maLoaiDichVu = billInfo.getBillCode().substring(6, 8);
//					lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
//	
//					invoiceDetail.add(lstVO);
//				}
//			}
		}

		log.info("invoice list response for client: " + mapper.writeValueAsString(invoiceDetail));

		invoice.setAmount(totalAmount);
		
		// check hạn mức
		if(Utils.isNotEmpty(invoice.getId()) && Utils.isProduct(env) && invoiceDetail.size() > 1)
			checkHanMuc();
	}

	private void checkHanMuc() throws Exception {
		try {
			GetHanMucTienThuResponseGetHanMucTienThuResult hanmucResult = evnspcService.getHanMucTienThu(bankid, "ALL");
			log.info(mapper.writeValueAsString(hanmucResult));

			NodeList nodeList1 = hanmucResult.get_any()[1].getChildNodes();

			Node node1 = nodeList1.item(0);

			NodeList nodeList2 = node1.getChildNodes();

			NodeList node3 = nodeList2.item(0).getChildNodes();

			Long tienBaoLanh = 0L;
			Long tienDuocThu = 0L;
			for (int i = 0; i < node3.getLength(); i++) {
				String nodeName = node3.item(i).getNodeName();
				log.info(node3.item(i).getNodeName());
				NodeList node4 = node3.item(i).getChildNodes();

				String nodeValue = node4.item(0).getNodeValue();
				log.info(nodeValue);
				if (nodeName.equals("TIEN_BAOLANH")) {
					tienBaoLanh = Long.parseLong(nodeValue);
				}
				if (nodeName.equals("TIEN_DUOCTHU")) {
					tienDuocThu = Long.parseLong(nodeValue);
				}
			}
			int percent = (int) (tienDuocThu * 100.0 / tienBaoLanh + 0.5);
			if (percent <= 1) {
				throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code,
						"Không đủ tiền được phép thu / hết hạn mức EVN SPC");
			}
		} catch (Exception e) {
			if (Utils.isNotEmpty(invoice.getBillId())) {
				if (Utils.isEmpty(String.valueOf(invoice.getAmount()))) {
					invoice.setAmount(0L);
				}

				changeStatus(TransactionStatus.FAILED);
			}

			log.error(e.getMessage(), e);
			throw e;
		}
	}

	@Override
	public void approve() throws Exception {
		log.info("start approve invoice customer_id: " + invoice.getCustomerId());

		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}

		String data = invoice.getData();

		JsonNode invoiceDetailNode = mapper.readTree(data);

		String billCode = "";
		int indexHasBill = -1;
		String idHoaDon = invoice.getBillId();

		String maLoaiDichVu = "";
		String tenLoaiDichVu = "";
		String loaiPS = "";

		Long amount = 0L;

		log.info("order.getBillData size: " + order.getBillData().size());
		log.info("invoiceDetail size: " + invoiceDetail.size());

//		if(invoiceDetail.size() != order.getBillData().size()) {
//			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Số lượng hóa đơn không khớp với lần tra cứu trước");
//		}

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

			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("MaLoaiHD")) {
				maLoaiDichVu = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
				switch (maLoaiDichVu) {
				case "TD":
					tenLoaiDichVu = "Tiền Điện";
					break;
				case "VC":
					tenLoaiDichVu = "Tiền Vô Công";
					break;
				case "CD":
					tenLoaiDichVu = "Tiền Cấp Điện";
					break;
				case "DC":
					tenLoaiDichVu = "Tiền Đóng Cắt";
					break;
				case "DD":
					tenLoaiDichVu = "Tiền Di Dời";
					break;
				case "TC":
					tenLoaiDichVu = "Tiền Tăng Công Suất";
				default:
					break;
				}
			}

			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("CURRENCY")) {
				amount = Long.parseLong(invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue());
			}

			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("LoaiPS")) {
				loaiPS = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
			}
		}

		transactionCode = invoice.getRefId();
		if (Utils.isEmpty(transactionCode)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
		}

		invoice.setRefId(transactionCode);
		invoice.setRequestIdApprove(transactionCode);

		String kyHieuHoaDon = "";
		String departCode = order.getChannel().toUpperCase();
		String daInHD = "1";

		// trước khi request sang EVN SPC: billCode rỗng => order FAILED, invoice FAILED
		if (Utils.isEmpty(billCode)) {
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"billCode null -> chưa thể request sang EVN SPC -> vui lòng liên hệ AnhLV");
		}

		// trước khi request sang EVN SPC: amount không hợp lệ => order FAILED, invoice
		// FAILED
		if (invoice.getAmount() <= 0) {
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"amount không hợp lệ -> chưa thể request sang EVN SPC -> vui lòng liên hệ AnhLV");
		}

		// trước khi request sang EVN SPC: transactionCode không hợp lệ => order FAILED,
		// invoice FAILED
		if (Utils.isEmpty(transactionCode)) {
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"transactionCode null -> chưa thể request sang EVN SPC -> vui lòng liên hệ AnhLV");
		}


		String[] billCodes = new String[] { billCode };
		long[] amounts = new long[] { invoice.getAmount() };

		Calendar payDate = Calendar.getInstance();
//		payDate.set(Calendar.HOUR, 23);
//		payDate.set(Calendar.MINUTE, 59);
//		payDate.set(Calendar.SECOND, 0);
		payDate.add(Calendar.HOUR_OF_DAY, 7);
//		payDate.setTimeZone(TimeZone.getTimeZone("UTC"));
		
		String[] transactionCodes = new String[] { transactionCode };

		// log lại transactionCode request sang evnspc
		log.info("transactionCode: " + transactionCode);

		String payload = String.format("%s, %s, %s, %s, %s, %s, %s, %s, %s", bankid, invoice.getCustomerId(),
				mapper.writeValueAsString(billCodes), mapper.writeValueAsString(amounts), payDate.getTime().toString(),
				mapper.writeValueAsString(transactionCodes), kyHieuHoaDon, departCode, daInHD);

		// log lại toàn bộ thông số truyền vào service evnspc
		log.info("payload: " + payload);

		String Status = "";
		String TransactionCodeRes = "";
		
		PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult checkBillResponse = null;
		try {
			if(Utils.isNotProduct(env)) {
				TransactionCodeRes = transactionCode;
				checkBillResponse = new PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult();
				
				// fake for test here
				switch (order.getCustomerId()) {
				case "PB16000000018":
				case "PB16000001111":
				case "PB16000001112":
				case "PB16000001113":
				case "PB16000001114":
				case "PB16000001115":
				case "PB16000000010":
				case "PB16000001102":
				case "PB16000001104":
				case "PB16000001106":
				case "PB16000001108":
					Status = "0";
					break;
				case "PB16000000006":
				case "PB16000001105":
					Status = "0";
					if (invoice.getBillId().equals("456456")) {
						Status = "1";
					}
					break;
				case "PB16000000007":
				case "PB16000001107":
					Status = "0";
					if (invoice.getBillId().equals("789789")) {
						Status = "1";
					}
					break;
					
				case "PB16000001101":
				case "PB16000001103":
					Status = "0";
					if (invoice.getBillId().equals("456789")) {
						Status = "1";
					}
					break;
					
				case "PB16000000008":
					Status = "0";
					if (invoice.getBillId().equals("789789")) {
						Status = "6";
					}
					break;
				case "PB16000000009":
				case "PB16000001109":
					Status = "0";
					if (invoice.getBillId().equals("123456")) {
						throw new RestException("099", "Timeout NCC");
					}
					break;
				case "PB16000000013":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "1";
					}
					break;
				case "PB16000000014":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000015":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000016":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000019":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000017":
					Status = "0";
					if (invoice.getBillId().equals("123456")) {
						Status = "6";
					}
					break;
				case "PB16000000221":
					Status = "0";
					if (invoice.getBillId().equals("456456")) {
						Status = "1";
					}
					break;
				case "PB16000000220":
					Status = "0";
					if (invoice.getBillId().equals("789789")) {
						Status = "6";
					}
					break;
				case "PB16000000223":
					Status = "0";
					if (invoice.getBillId().equals("789789")) {
						Status = "6";
					}
					break;
				case "PB16000000226":
					Status = "0";
					if (invoice.getBillId().equals("456456")) {
						Status = "6";
					}
					break;
				case "PB16000000227":
					Status = "0";
					if (invoice.getBillId().equals("456456")) {
						throw new RestException("099", "Timeout NCC");
					}
					break;
				case "PB16000000222":
					Status = "0";
					if (invoice.getBillId().equals("789789")) {
						Status = "6";
					}
					break;
				case "PB16000000228":
					Status = "0";
					if (invoice.getBillId().equals("123123")) {
						Status = "1";
					}
					break;
				case "PB16000000229":
					Status = "0";
					break;
				case "PB16000000230":
					Status = "0";
					if(invoice.getBillId().equals("456456")) {
						Status = "1";
					}
					break;
				case "PB16000000231":
					Status = "0";
					if(invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000240":
					Status = "0";
					if(invoice.getBillId().equals("123123")) {
						Status = "6";
					}
					break;
				case "PB16000000241":
				case "PB16000000242":
					Status = "0";
					if(invoice.getBillId().equals("123123")) {
						throw new RestException("099", "Timeout NCC");
					}
					break;
				case "PB16000000232":
				case "PB16000000233":
					Status = "0";
					if(invoice.getBillId().equals("456456")) {
						throw new RestException("099", "Timeout NCC");
					}
					break;
				case "PB16000000235":
					Status = "0";
					break;
				case "PB16000000236":
					Status = "1";
					break;
				case "PB16000000237":
				case "PB16000000238":
					Status = "6";
					break;
				case "PB16000000239":
				case "PB16000000243":
				case "PB16000001013":
					throw new RestException("099", "Timeout NCC");
				case "PB16000000244":
					Status="0";
					if(invoice.getBillId().equals("123123")) {
						Status = "5";
					}
					break;
				case "PB16000000245":
					Status="0";
					if(invoice.getBillId().equals("456456")) {
						Status = "5";
					}
					break;
				case "PB16000000246":
					Status="0";
					if(invoice.getBillId().equals("789789")) {
						Status = "5";
					}
					break;
				default:
					checkBillResponse = evnspcService
					.payBillFeesByCustomerCode(bankid, invoice.getCustomerId(), billCodes, amounts, payDate,
							transactionCodes, kyHieuHoaDon, departCode, daInHD);
				
					// nếu response về từ evnspc null -> cập nhật pending
					if (checkBillResponse == null) {
						changeStatus(TransactionStatus.PENDING);
						throw new RestException("099",
								"Nhà cung cấp phản hồi không hợp lệ -> Response from payBillFeesByCustomerCode null");
					}
	
					NodeList nodeList1 = checkBillResponse.get_any()[1].getChildNodes();
	
					Node node1 = nodeList1.item(0);
	
					NodeList nodeList2 = node1.getChildNodes();
	
					NodeList node3 = nodeList2.item(0).getChildNodes();
	
					for (int i = 0; i < node3.getLength(); i++) {
						String nodeName = node3.item(i).getNodeName();
						log.info(node3.item(i).getNodeName());
						NodeList node4 = node3.item(i).getChildNodes();
	
						String nodeValue = node4.item(0).getNodeValue();
						log.info(nodeValue);
						if (nodeName.equals("Status")) {
							Status = String.valueOf(nodeValue);
						}
						if (nodeName.equals("TransactionCode")) {
							TransactionCodeRes = nodeValue;
						}
					}
					break;
				}
				
			} else {
			
				checkBillResponse = evnspcService
					.payBillFeesByCustomerCode(bankid, invoice.getCustomerId(), billCodes, amounts, payDate,
							transactionCodes, kyHieuHoaDon, departCode, daInHD);
				
				// nếu response về từ evnspc null -> cập nhật pending
				if (checkBillResponse == null) {
					changeStatus(TransactionStatus.PENDING);
					throw new RestException("099",
							"Nhà cung cấp phản hồi không hợp lệ -> Response from payBillFeesByCustomerCode null");
				}

				NodeList nodeList1 = checkBillResponse.get_any()[1].getChildNodes();

				Node node1 = nodeList1.item(0);

				NodeList nodeList2 = node1.getChildNodes();

				NodeList node3 = nodeList2.item(0).getChildNodes();

				for (int i = 0; i < node3.getLength(); i++) {
					String nodeName = node3.item(i).getNodeName();
					log.info(node3.item(i).getNodeName());
					NodeList node4 = node3.item(i).getChildNodes();

					String nodeValue = node4.item(0).getNodeValue();
					log.info(nodeValue);
					if (nodeName.equals("Status")) {
						Status = String.valueOf(nodeValue);
					}
					if (nodeName.equals("TransactionCode")) {
						TransactionCodeRes = nodeValue;
					}
				}
			}
			
			if (Utils.isEmpty(Status) || Utils.isEmpty(TransactionCodeRes)) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException("099",
						"Nhà cung cấp phản hồi không hợp lệ -> Status hoặc TransactionCode rỗng");
			}

			if (!TransactionCodeRes.equals(transactionCode)) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException("099", "Nhà cung cấp phản hồi không hợp lệ -> TransactionCode không khớp");
			}
			
		} catch (Exception e) {
			changeStatus(TransactionStatus.PENDING);
			log.error(e.getMessage(), e);
			throw e;
		}

		if(Utils.isNotProduct(env)) {
			switch (order.getCustomerId()) {
			case "PB16000001111":
			case "PB16000000010":
				Status = "0";
				break;
			case "PB16000000006":
				Status = "0";
				if (invoice.getBillId().equals("456456")) {
					Status = "1";
				}
				break;
			case "PB16000000007":
				Status = "0";
				if (invoice.getBillId().equals("789789")) {
					Status = "1";
				}
				break;
			case "PB16000000008":
				Status = "0";
				if (invoice.getBillId().equals("789789")) {
					Status = "6";
				}
				break;
			case "PB16000000009":
				Status = "0";
				if (invoice.getBillId().equals("456789")) {
					Status = "6";
				}
				break;
			case "PB16000000013":
				Status = "0";
				if (invoice.getBillId().equals("123123")) {
					Status = "1";
				}
				break;
			case "PB16000000014":
				Status = "0";
				if (invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000015":
				Status = "0";
				if (invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000016":
				Status = "0";
				if (invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000019":
				Status = "0";
				if (invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000017":
				Status = "0";
				if (invoice.getBillId().equals("123456")) {
					Status = "6";
				}
				break;
			case "PB16000000221":
				Status = "0";
				if (invoice.getBillId().equals("456456")) {
					Status = "1";
				}
				break;
			case "PB16000000220":
				Status = "0";
				if (invoice.getBillId().equals("789789")) {
					Status = "6";
				}
				break;
			case "PB16000000224":
			case "PB16000000225":
				Status = "0";
				if (invoice.getBillId().equals("123456")) {
					Status = "6";
				}
				break;
			case "PB16000000226":
				Status = "0";
				if (invoice.getBillId().equals("456456")) {
					Status = "6";
				}
				break;
			case "PB16000000227":
				Status = "0";
				if (invoice.getBillId().equals("456456")) {
					Status = "6";
				}
				break;
			case "PB16000000222":
				Status = "0";
				if (invoice.getBillId().equals("789789")) {
					Status = "6";
				}
				break;
			case "PB16000000223":
				Status = "0";
				if (invoice.getBillId().equals("789789")) {
					Status = "6";
				}
				break;
			case "PB16000000229":
				Status = "0";
				break;
			case "PB16000000230":
				Status = "0";
				if(invoice.getBillId().equals("456456")) {
					Status = "1";
				}
				break;
			case "PB16000000231":
				Status = "0";
				if(invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000240":
				Status = "0";
				if(invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000241":
			case "PB16000000242":
				Status = "0";
				if(invoice.getBillId().equals("123123")) {
					Status = "6";
				}
				break;
			case "PB16000000232":
			case "PB16000000233":
				Status = "0";
				if(invoice.getBillId().equals("456456")) {
					Status = "6";
				}
				break;
			case "PB16000000235":
				Status = "0";
				break;
			case "PB16000000236":
				Status = "1";
				break;
			case "PB16000000237":
			case "PB16000000238":
				Status = "6";
				break;
			case "PB16000000244":
				Status="0";
				if(invoice.getBillId().equals("123123")) {
					Status = "5";
				}
				break;
			case "PB16000000245":
				Status="0";
				if(invoice.getBillId().equals("456456")) {
					Status = "5";
				}
				break;
			case "PB16000000246":
				Status="0";
				if(invoice.getBillId().equals("789789")) {
					Status = "5";
				}
				break;
			}
			
		}

		switch (Status) {
		case "0":
			if (Utils.isProduct(env))
				getPhieuThu(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);

			changeStatus(TransactionStatus.APPROVED);
			break;
		case "1":
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Xóa nợ không thành công, còn hóa đơn của kỳ/tháng trước đó chưa thanh toán");
		case "3":
		case "7":
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.INVOICE_PAID);
		case "4":
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Xóa nợ không thành công, số tiền thu không đúng với số tiền trên hóa đơn");
		case "5":
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code,
					"Xóa nợ không thành công, không đủ tiền được phép thu / hết hạn mức EVN SPC");
		case "6":
		default:
			changeStatus(TransactionStatus.PENDING);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}

	private void getPhieuThu(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount)
			throws IOException {
		switch (maLoaiDichVu) {
		case "TD":
			getPhieuThuTienDien(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
			break;
		case "VC":
			getPhieuThuTienCSPK(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
			break;
		default:
			getPhieuThuTienDichVu(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
			break;
		}
	}

	private void getPhieuThuTienDien(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS,
			Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_DIEN.replace("BANK_ID", bankid).replace("TRANSACTION_CODE", transactionCode)
				.replace("HOADON_ID", idHoaDon).replace("SO_TIEN", String.valueOf(amount));

		log.info("request GetPhieuThuTienDien: " + payload);

		String responseGetPhieuThuTienDien = requestEvnSPC(payload, "GetPhieuThuTienDien");

		// parse to-do
		log.info("response GetPhieuThuTienDien: " + responseGetPhieuThuTienDien);

		try {
			JSONObject jsonObject = XML.toJSONObject(responseGetPhieuThuTienDien);

			JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope").getJSONObject("s:Body")
					.getJSONObject("GetPhieuThuTienDienResponse").getJSONObject("GetPhieuThuTienDienResult")
					.getJSONObject("diffgr:diffgram").getJSONObject("NewDataSet");

			JSONObject table = jsonEnvelope.getJSONObject("Table");

			log.info("Start Generate GetPhieuThuTienDien for invoice id: " + invoice.getId());

			String generateStr = lineSeparator + "==================================" + lineSeparator + "Request: "
					+ lineSeparator + "BankID: " + bankid + lineSeparator + "TransactionCode: " + transactionCode
					+ lineSeparator + "LoaiHDon: " + maLoaiDichVu + lineSeparator + "LoaiPSinh: " + loaiPS
					+ lineSeparator + "HoaDonID: " + idHoaDon + lineSeparator + "SoTien: " + Utils.vnd(amount)
					+ lineSeparator + "==================================" + lineSeparator + "Response: "
					+ lineSeparator + "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator + "TEN_DL: "
					+ table.getString("TEN_DL") + lineSeparator + "MA_KHANG: " + table.getString("MA_KHANG")
					+ lineSeparator + "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator + "DCHI_KHANG: "
					+ table.getString("DCHI_KHANG") + lineSeparator + "KY: " + table.getInt("KY") + lineSeparator
					+ "THANG: " + table.getInt("THANG") + lineSeparator + "NAM: " + table.getInt("NAM") + lineSeparator
					+ "TYLE_THUE: " + table.getLong("TYLE_THUE") + lineSeparator + "KIHIEU_SERY: "
					+ table.getString("KIHIEU_SERY") + lineSeparator + "SO_SERY: " + table.get("SO_SERY").toString()
					+ lineSeparator + "SO_CTO: " + table.getLong("SO_CTO") + lineSeparator + "SO_HO: "
					+ table.getInt("SO_HO") + lineSeparator + "SO_TIEN: " + table.getLong("SO_TIEN") + lineSeparator
					+ "TIEN_GTGT: " + table.getLong("TIEN_GTGT") + lineSeparator + "==================================";

			log.info("End Generate GetPhieuThuTienDien. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
		}

	}

	private void getPhieuThuTienCSPK(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS,
			Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_CSPK.replace("BANK_ID", bankid).replace("TRANSACTION_CODE", transactionCode)
				.replace("HOADON_ID", idHoaDon).replace("SO_TIEN", String.valueOf(amount));

		log.info("request GetPhieuThuTienCSPK: " + payload);

		String responseGetPhieuThuTienCSPK = requestEvnSPC(payload, "GetPhieuThuTienCSPK");

		// parse to-do
		log.info("response GetPhieuThuTienCSPK: " + responseGetPhieuThuTienCSPK);

		try {
			JSONObject jsonObject = XML.toJSONObject(responseGetPhieuThuTienCSPK);

			JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope").getJSONObject("s:Body")
					.getJSONObject("GetPhieuThuTienCSPKResponse").getJSONObject("GetPhieuThuTienCSPKResult")
					.getJSONObject("diffgr:diffgram").getJSONObject("NewDataSet");

			JSONObject table = jsonEnvelope.getJSONObject("Table");

			log.info("Start Generate GetPhieuThuTienCSPK for invoice id: " + invoice.getId());

			String generateStr = lineSeparator + "==================================" + lineSeparator + "Request: "
					+ lineSeparator + "BankID: " + bankid + lineSeparator + "TransactionCode: " + transactionCode
					+ lineSeparator + "HoaDonID: " + idHoaDon + lineSeparator + "SoTien: " + Utils.vnd(amount)
					+ lineSeparator + "==================================" + lineSeparator + "Response: "
					+ lineSeparator + "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator + "TEN_DL: "
					+ table.getString("TEN_DL") + lineSeparator + "MA_KHANG: " + table.getString("MA_KHANG")
					+ lineSeparator + "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator + "DCHI_KHANG: "
					+ table.getString("DCHI_KHANG") + lineSeparator + "TYLE_THUE: " + table.getLong("TYLE_THUE")
					+ lineSeparator + "KIHIEU_SERY: " + table.getString("KIHIEU_SERY") + lineSeparator + "SO_SERY: "
					+ table.get("SO_SERY").toString() + lineSeparator + "KY: " + table.getInt("KY") + lineSeparator
					+ "THANG: " + table.getInt("THANG") + lineSeparator + "NAM: " + table.getInt("NAM") + lineSeparator
					+ "SO_CTO: " + table.getLong("SO_CTO") + lineSeparator + "SO_HO: " + table.getInt("SO_HO")
					+ lineSeparator + "TIEN_VC: " + table.getLong("TIEN_VC") + lineSeparator + "THUE_VC: "
					+ table.getLong("THUE_VC") + lineSeparator + "SLUONG_VC: " + table.getLong("SLUONG_VC")
					+ lineSeparator + "COSFI: " + String.valueOf(table.get("COSFI")) + lineSeparator + "KCOSFI: "
					+ String.valueOf(table.get("KCOSFI")) + lineSeparator + "SLUONG_HC: " + table.getLong("SLUONG_HC")
					+ lineSeparator + "TIEN_HC: " + table.getLong("TIEN_HC") + lineSeparator
					+ "==================================";

			log.info("End Generate GetPhieuThuTienCSPK. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
		}
	}

	private void getPhieuThuTienDichVu(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS,
			Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_DV.replace("BANK_ID", bankid).replace("TRANSACTION_CODE", transactionCode)
				.replace("LOAI_HOADON", maLoaiDichVu).replace("LOAI_PS", loaiPS).replace("HOADON_ID", idHoaDon)
				.replace("SO_TIEN", String.valueOf(amount));

		log.info("request GetPhieuThuTienDichVu: " + payload);

		String responseGetPhieuThuTienDichVu = requestEvnSPC(payload, "GetPhieuThuTienDichVu");

		// parse to-do
		log.info("response GetPhieuThuTienDichVu: " + responseGetPhieuThuTienDichVu);

		try {
			JSONObject jsonObject = XML.toJSONObject(responseGetPhieuThuTienDichVu);

			JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope").getJSONObject("s:Body")
					.getJSONObject("GetPhieuThuTienDichVuResponse").getJSONObject("GetPhieuThuTienDichVuResult")
					.getJSONObject("diffgr:diffgram").getJSONObject("NewDataSet");

			JSONObject table = jsonEnvelope.getJSONObject("Table");

			log.info("Start Generate PhieuThuTienDV for invoice id: " + invoice.getId());

			String thang = "";
			try {
				thang = table.getString("THANG");
			} catch (Exception e) {
				thang = String.valueOf(table.getInt("THANG"));
			}

			String generateStr = lineSeparator + "==================================" + lineSeparator + "Request: "
					+ lineSeparator + "BankID: " + bankid + lineSeparator + "TransactionCode: " + transactionCode
					+ lineSeparator + "LoaiHDon: " + maLoaiDichVu + lineSeparator + "LoaiPSinh: " + loaiPS
					+ lineSeparator + "HoaDonID: " + idHoaDon + lineSeparator + "SoTien: " + Utils.vnd(amount)
					+ lineSeparator + "==================================" + lineSeparator + "Response: "
					+ lineSeparator + "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator + "TEN_DL: "
					+ table.getString("TEN_DL") + lineSeparator + "THANG: " + thang + lineSeparator + "NAM: "
					+ table.getInt("NAM") + lineSeparator + "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator
					+ "DIA_CHI: " + table.getString("DIA_CHI") + lineSeparator + "MA_KHANG: "
					+ table.getString("MA_KHANG") + lineSeparator + "ID_HDON: " + table.getLong("ID_HDON")
					+ lineSeparator + "TEN_LOAI_CPHI: " + table.getString("TEN_LOAI_CPHI") + lineSeparator
					+ "NGAY_PHANH: " + table.getString("NGAY_PHANH") + lineSeparator + "SO_TIEN: "
					+ table.getLong("SO_TIEN") + lineSeparator + "TYLE_THUE: " + table.getLong("TYLE_THUE")
					+ lineSeparator + "TIEN_THUE: " + table.getLong("TIEN_THUE") + lineSeparator + "TONG_TIEN: "
					+ table.getLong("TONG_TIEN") + lineSeparator + "==================================";

			log.info("End Generate PhieuThuTienDV. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
		}
	}

	@Override
	public void parse() throws DOMException, Exception {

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
	public void cancel() throws IOException {
		log.info("Cancel request: " + Utils.getRefundId(invoice.getId()) + " " + invoice.getCustomerId());

		String tuNgay = null;
		String denNgay = null;
		try {
			tuNgay = DateUtils.toGlobalFormat(
					DateUtils.getStartTime(DateUtils.toString(invoice.getUpdateDate(), JConstants.YYYYMMDD)));
			
			denNgay = DateUtils
					.toGlobalFormat(DateUtils.getEndTime(DateUtils.toString(invoice.getUpdateDate(), JConstants.YYYYMMDD)));
		} catch (ParseException e1) {
			log.error(e1.getMessage(), e1);
		}
		
		tuNgay = DateUtils.formatDate(DateUtils.getStartDay(invoice.getUpdateDate()), JConstants.YYYYMMDDHHmmssXXX);
		denNgay = DateUtils.formatDate(DateUtils.getEndDay(invoice.getUpdateDate()), JConstants.YYYYMMDDHHmmssXXX);
		
		String transactionCode = invoice.getRefId();
		
//		PaymentInfo[] paymentInfos = evnspcService.getPaymentInfos(bankid, tuNgay, denNgay, transactionCode);

		String payloadGetPaymentInfo = PAYMENT_GET_INFO_PAYLOAD.replace("BANK_ID", bankid).replace("TU_NGAY", tuNgay)
				.replace("DEN_NGAY", denNgay).replace("TRANSACTION_CODE", transactionCode);
		
		log.info("PAYMENT_GET_INFO_PAYLOAD: " + payloadGetPaymentInfo);
		
		response = requestEvnSPC(payloadGetPaymentInfo, "GetPaymentInfos");

		log.info("PAYMENT_GET_INFO_PAYLOAD response: " + response);

		JSONObject jsonPaymentInfosResult = null;
//		if(Utils.isProduct(env)) {
			// parse response GetPaymentInfos
			JSONObject jsonObject = XML.toJSONObject(response);
	
			JSONObject jsonEnvelope = jsonObject.getJSONObject("s:Envelope");
			
			if (Utils.isEmpty(jsonEnvelope.toString())) {
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			}
			
			JSONObject jsonBody = jsonEnvelope.getJSONObject("s:Body");
			
			if (Utils.isEmpty(jsonBody.toString())) {
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			}
			
			JSONObject jsonPaymentInfosResponse = jsonBody.getJSONObject("GetPaymentInfosResponse");
			
			if (Utils.isEmpty(jsonPaymentInfosResponse.toString())) {
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			}
			
			jsonPaymentInfosResult = jsonPaymentInfosResponse.getJSONObject("GetPaymentInfosResult");
	
			// thông tin trả về từ ws của EVN SPC là trắng, không có thông tin nào của khách
			// hàng
			if (Utils.isEmpty(jsonPaymentInfosResult.toString())) {
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			}
//		}

		if(jsonPaymentInfosResult == null && Utils.isProduct(env)) {
			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
		}
		
		try {
			int jsonEnvelopeCancelStatus = 999;
//			if(Utils.isProduct(env)) {
				JSONObject paymentInfo = jsonPaymentInfosResult.getJSONObject("a:PaymentInfo");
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
	
				String cancelDate = DateUtils.toGlobalFormat(new Date());
	
				String payloadCancelBillByCustomerCode = CANCEL_BILL_BY_CUSTOMER_CODE.replace("BANK_ID", bankid)
						.replace("CUSTOMER_CODE", invoice.getCustomerId()).replace("BILL_CODE", billCode)
						.replace("AMOUNT_STR", amount).replace("CANCEL_DATE", cancelDate)
						.replace("TRANSACTION_CODE", transactionCode);
	
				log.info("CancelBillFeesByCustomerCode request: " + payloadCancelBillByCustomerCode);
	
				response = requestEvnSPC(payloadCancelBillByCustomerCode, "CancelBillFeesByCustomerCode");
				
	//			String[] billCodes = new String[] {billCode};
	//			long[] amounts = new long[] {Long.parseLong(amount)};
	//			evnspcService.cancelBillFeesByCustomerCode(bankid, invoice.getCustomerId(), billCodes, amounts, cancelDate, transactionCode);
	
				log.info("CancelBillFeesByCustomerCode response: " + response);
	
				// parse response CancelBillFeesByCustomerCode
				JSONObject jsonObjectCancel = XML.toJSONObject(response);
				jsonObjectCancel = jsonObjectCancel.getJSONObject("s:Envelope");
				
				if(jsonObjectCancel == null) {
					throw new RestException(CommonCode.SYSTEM_ERROR.code,
							"Hủy giao dịch thất bại do EVN response không hợp lệ. Không có s:Envelope");
				}
				
				jsonObjectCancel = jsonObjectCancel.getJSONObject("s:Body");
				
				if(jsonObjectCancel == null) {
					throw new RestException(CommonCode.SYSTEM_ERROR.code,
							"Hủy giao dịch thất bại do EVN response không hợp lệ. Không có s:Body");
				}
				
				jsonObjectCancel = jsonObjectCancel.getJSONObject("CancelBillFeesByCustomerCodeResponse");
				
				if(jsonObjectCancel == null) {
					throw new RestException(CommonCode.SYSTEM_ERROR.code,
							"Hủy giao dịch thất bại do EVN response không hợp lệ. Không có CancelBillFeesByCustomerCodeResponse");
				}
				
				jsonEnvelopeCancelStatus = jsonObjectCancel.getInt("CancelBillFeesByCustomerCodeResult");

				log.info("Start generate CancelBillFeesByCustomerCodeResponse for invoice id: " + invoice.getId());

				String generateCancelBillFeesByCustomerCodeResponse = lineSeparator + "=================================="
						+ lineSeparator + "Request: " + lineSeparator + "BankID: " + bankid + lineSeparator
						+ "CustomerCode: " + invoice.getCustomerId() + lineSeparator + "Billcodes: " + billCode
						+ lineSeparator + "Amount: " + invoice.getAmount() + lineSeparator + "TransactionCode: "
						+ transactionCode + lineSeparator + "CancelDate: " + cancelDate + lineSeparator
						+ "==================================" + lineSeparator + "Response: " + lineSeparator
						+ "CancelBillFeesByCustomerCode: " + jsonEnvelopeCancelStatus + lineSeparator
						+ "==================================";

				log.info("End generate CancelBillFeesByCustomerCodeResponse. Result: "
						+ generateCancelBillFeesByCustomerCodeResponse);
//			}
			
			int affectedRow = 0;
			
			if(Utils.isNotProduct(env)) {
				switch (invoice.getCustomerId()) {
				case "PB16000001111":
					throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
				case "PB16000001112":
					jsonEnvelopeCancelStatus = 909;
					throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + jsonEnvelopeCancelStatus + ") ");
				case "PB16000001113":
					jsonEnvelopeCancelStatus = 3;
					break;
				case "PB16000001114":
					jsonEnvelopeCancelStatus = 0;
					if(invoice.getBillId().equals("123123")) {
						throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
					}
					break;
				case "PB16000001115":
					throw new RestException(CommonCode.SYSTEM_ERROR);
				case "PB16000000010":
					jsonEnvelopeCancelStatus = 0;
					break;
					
				default:
					break;
				}
			}
			
			switch (jsonEnvelopeCancelStatus) {
			case 0:
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case 1:
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
			case 2:
				throw new RestException(CommonCode.SYSTEM_ERROR.code,
						"Hủy giao dịch thất bại do gateway truyền sai số tiền");
			case 3:
				throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
			default:
//				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: " + jsonEnvelopeCancelStatus);
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + jsonEnvelopeCancelStatus + ") ");
			}
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public void inquiry() throws IOException {
		
		
		
//		String idHoaDon = invoice.getBillId();
//		
//		String payload = CHECK_BILL
//				.replace("HOADON_ID", invoice.getBillId())
//				.replace("BANK_ID", bankid)
//				.replace("CUSTOMER_CODE", invoice.getCustomerId());
//		log.info("authorize request: " + payload);
//		
//		response = requestEvnSPC(payload, "CheckBill");
//		
//		JSONObject jsonObjectInquiry = XML.toJSONObject(response);
//		JSONObject jsonEnvelope = jsonObjectInquiry.getJSONObject("s:Envelope").getJSONObject("s:Body")
//				.getJSONObject("CheckBillResponse").getJSONObject("CheckBillResult");
//		
//		// thông tin trả về từ ws của EVN SPC là trắng, không có thông tin nào của khách hàng
//		if(Utils.isEmpty(jsonEnvelope.toString())) {
//			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
//		}

		if (Utils.isEmpty(invoice.getRefId())) {
			throw new RestException(MerchantCode.INVOICE_NOTFOUND);
		}

		// test inquiry
		Calendar tuNgay = Calendar.getInstance();
		tuNgay.setTime(invoice.getCreateDate());
		tuNgay.set(Calendar.HOUR, 0);
		tuNgay.set(Calendar.MINUTE, 0);
		tuNgay.set(Calendar.SECOND, 1);

		Calendar denNgay = Calendar.getInstance();
		denNgay.setTime(invoice.getUpdateDate() != null ? invoice.getUpdateDate() : invoice.getCreateDate());
		denNgay.set(Calendar.HOUR, 23);
		denNgay.set(Calendar.MINUTE, 59);
		denNgay.set(Calendar.SECOND, 59);

		// IN13566868711208703648 - failed
		// IN10693529611208759279 - success
		PaymentInfo[] listPayment = new PaymentInfo[] {};
		if(Utils.isProduct(env)) {
			listPayment = evnspcService.getPaymentInfos(bankid, tuNgay, denNgay, invoice.getRefId());
		}
		
		if(Utils.isNotProduct(env)) {
			switch (invoice.getCustomerId()) {
			
			case "PB16000000020":
			case "PB16000000022":
			case "PB16000000224":
				listPayment = new PaymentInfo[] {};
				break;
			
			case "PB16000000023":
				listPayment = null;
				break;
			case "PB16000000021":
				PaymentInfo temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(123456);
				listPayment = new PaymentInfo[] {temp2};
				break;
			case "PB16000000014":
				listPayment = new PaymentInfo[] {};
				break;
			case "PB16000000017":
				PaymentInfo temp1 = new PaymentInfo();
				temp1.setCustomerCode(invoice.getCustomerId());
				temp1.setAddress(invoice.getPayerAddress());
				temp1.setName(invoice.getPayerName());
				temp1.setHoaDonID(123456);
				
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(456789);
				listPayment = new PaymentInfo[] {temp1, temp2};
				break;
				
				
			case "PB16000000226":
				temp1 = new PaymentInfo();
				temp1.setCustomerCode(invoice.getCustomerId());
				temp1.setAddress(invoice.getPayerAddress());
				temp1.setName(invoice.getPayerName());
				temp1.setHoaDonID(456456);
				listPayment = new PaymentInfo[] {temp1};

//				temp2 = new PaymentInfo();
//				temp2.setCustomerCode(invoice.getCustomerId());
//				temp2.setAddress(invoice.getPayerAddress());
//				temp2.setName(invoice.getPayerName());
//				temp2.setHoaDonID(456456);
//				listPayment = new PaymentInfo[] {temp1,temp2};
				break;
			case "PB16000000227":
				temp1 = new PaymentInfo();
				temp1.setCustomerCode(invoice.getCustomerId());
				temp1.setAddress(invoice.getPayerAddress());
				temp1.setName(invoice.getPayerName());
				temp1.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp1};
				
				break;
			case "PB16000000221":
				temp1 = new PaymentInfo();
				temp1.setCustomerCode(invoice.getCustomerId());
				temp1.setAddress(invoice.getPayerAddress());
				temp1.setName(invoice.getPayerName());
				temp1.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp1};
			case "PB16000000222":
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(789789);
				listPayment = new PaymentInfo[] {temp2};
				break;
			case "PB16000000220":
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(456456);
				listPayment = new PaymentInfo[] {temp2};
				break;
			case "PB16000000007":
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(456456);
				listPayment = new PaymentInfo[] { temp2};
				break;
			case "PB16000000008":
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(456456);
				listPayment = new PaymentInfo[] { temp2};
				break;
			case "PB16000000009":
				PaymentInfo temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(789789);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000223":
				listPayment = new PaymentInfo[] {};
				break;
			case "PB16000000015":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000016":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000019":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000230":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000231":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000240":
				listPayment = new PaymentInfo[] {};
				break;
			case "PB16000000241":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000242":
				listPayment = new PaymentInfo[] {};
				break;
			case "PB16000000232":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(456456);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000233":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000237":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000238":
				listPayment = new PaymentInfo[] {};
				break;
			case "PB16000000239":
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(123123);
				listPayment = new PaymentInfo[] {temp3};
				break;
			case "PB16000000243":
				listPayment = new PaymentInfo[] {};
				break;
				
			case "PB16000001013":
				temp1 = new PaymentInfo();
				temp1.setCustomerCode(invoice.getCustomerId());
				temp1.setAddress(invoice.getPayerAddress());
				temp1.setName(invoice.getPayerName());
				temp1.setHoaDonID(123123);
				
				temp2 = new PaymentInfo();
				temp2.setCustomerCode(invoice.getCustomerId());
				temp2.setAddress(invoice.getPayerAddress());
				temp2.setName(invoice.getPayerName());
				temp2.setHoaDonID(456789);
				
				temp3 = new PaymentInfo();
				temp3.setCustomerCode(invoice.getCustomerId());
				temp3.setAddress(invoice.getPayerAddress());
				temp3.setName(invoice.getPayerName());
				temp3.setHoaDonID(456456);
				
				listPayment = new PaymentInfo[] {temp1, temp2};
				break;
				
			default:
//				temp1 = new PaymentInfo();
//				temp1.setCustomerCode(invoice.getCustomerId());
//				temp1.setAddress(invoice.getPayerAddress());
//				temp1.setName(invoice.getPayerName());
//				temp1.setHoaDonID(456789);
//				listPayment = new PaymentInfo[] {temp1};
				
				listPayment = evnspcService.getPaymentInfos(bankid, tuNgay, denNgay, invoice.getRefId());
				break;
			}
		}
		
		if(listPayment == null) {
			log.info("listPayment response from EVNSPC null. Verified: " + mapper.writeValueAsString(listPayment));
			changeStatus(TransactionStatus.PENDING);
			return;
		}

		log.info("listPayment response from EVNSPC: " + mapper.writeValueAsString(listPayment));

		if (listPayment.length < 1) {
			log.info("listPayment response from EVNSPC length = " + listPayment.length + " -> FAILED");
			changeStatus(TransactionStatus.FAILED);
//			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			return;
		}
		

		for (PaymentInfo paymentInfo : listPayment) {
			if (String.valueOf(paymentInfo.getHoaDonID()).equals(invoice.getBillId())) {
				int result = changeStatus(TransactionStatus.APPROVED);
				if (result < 1) {
					changeStatus(TransactionStatus.PENDING);
				}
				break;
			} else {
				changeStatus(TransactionStatus.PENDING);
			}
		}

		return;
	}

	private String requestEvnSPC(String payload, String action) throws IOException {
		RequestBody body = RequestBody.create(payload, mediaType);
		Request request = new Request.Builder().url(url).method("POST", body).addHeader("Content-Type", "text/xml")
				.addHeader("SOAPAction", "http://tempuri.org/IPaymentService/" + action).build();

		Response response = client.newCall(request).execute();

		return response.body().string();
	}

	@Override
	public void guarantee() throws RemoteException, JsonProcessingException {
		GetHanMucTienThuResponseGetHanMucTienThuResult hanmucResult = evnspcService.getHanMucTienThu(bankid, "ALL");
		log.info(mapper.writeValueAsString(hanmucResult));

		NodeList nodeList1 = hanmucResult.get_any()[1].getChildNodes();

		Node node1 = nodeList1.item(0);

		NodeList nodeList2 = node1.getChildNodes();

		NodeList node3 = nodeList2.item(0).getChildNodes();

		Long tienBaoLanh = 0L;
		Long tienDuocThu = 0L;
		for (int i = 0; i < node3.getLength(); i++) {
			String nodeName = node3.item(i).getNodeName();
			log.info(node3.item(i).getNodeName());
			NodeList node4 = node3.item(i).getChildNodes();

			String nodeValue = node4.item(0).getNodeValue();
			log.info(nodeValue);
			if (nodeName.equals("TIEN_BAOLANH")) {
				tienBaoLanh = Long.parseLong(nodeValue);
			}
			if (nodeName.equals("TIEN_DUOCTHU")) {
				tienDuocThu = Long.parseLong(nodeValue);
			}
		}
		
		String reportDate = DateUtils.formatDate(new Date(), JConstants.DDMMYYYY);
		
		int percent = (int) ((tienBaoLanh - tienDuocThu) * 100.0 / tienBaoLanh + 0.5);
		
		String status = "Chưa CB";
		
		if (percent >= 80 && percent < 90) {
			status = "Mức 1";
		}
		if (percent >= 90 && percent < 95) {
			status = "Mức 2";
		}
		if (percent >= 95) {
			status = "Mức 3";
		}
		
		GuaranteeData guaranteeData = new GuaranteeData(bankid, "SPC", String.valueOf(tienBaoLanh - tienDuocThu), String.valueOf(tienBaoLanh), String.valueOf(percent) + "%", status, reportDate);
		listGuaranteeData.add(guaranteeData);
	}
	
	@Override
	public EvnPaymentResponse payments(String fromDate, String toDate, String page) throws JsonMappingException {
		log.info("TEST getPayments");
		Calendar from = DateUtils.timeToCalendarByFormat(fromDate, JConstants.yyyyMMddHHmmss);
		Calendar to = DateUtils.timeToCalendarByFormat(toDate, JConstants.yyyyMMddHHmmss);
		
		List<EvnPaymentData> invoices = new ArrayList<EvnPaymentData>();
		EvnPaymentResponse evnPaymentResponse = new EvnPaymentResponse();
		
		try {
			GetBillByBankResponseGetBillByBankResult billsByBankResult = evnspcService.getBillByBank(bankid, "ALL", from, to, "ALL");
			
			NodeList nodeList1 = billsByBankResult.get_any()[1].getChildNodes();

			Node node1 = nodeList1.item(0);

			NodeList nodeList2 = node1.getChildNodes();

			for(int j=0; j < nodeList2.getLength(); j++) {
				NodeList node3 = nodeList2.item(j).getChildNodes();
				
				String maDviQly = null;
				String bankId = null;
				String maGD = null;
				String maHuyGD = null;
				String ngayGD = null;
				String ngayHuyGD = null;
				String maKH = null;
				String tenKH = null;
				String diachiKH = null;
				String idHoaDon = null;
				String ky = null;
				String thang = null;
				String nam = null;
				String loaiHoaDon = null;
				String soTien = null;
				for (int i = 0; i < node3.getLength(); i++) {
					String nodeName = node3.item(i).getNodeName();
//					log.info(node3.item(i).getNodeName());
					NodeList node4 = node3.item(i).getChildNodes();

					String nodeValue = node4.item(0).getNodeValue();
//					log.info(nodeValue);
					
					
					if (nodeName.equals("MA_DVIQLY")) {
						maDviQly = nodeValue;
					}
					if (nodeName.equals("BANK_ID")) {
						bankId = nodeValue;
					}
					if (nodeName.equals("MA_GDICH")) {
						maGD = nodeValue;
					}
					if (nodeName.equals("MA_HUY_GDICH")) {
						maHuyGD = nodeValue;
					}
					if (nodeName.equals("NGAY_GDICH")) {
						ngayGD = nodeValue;
					}
					if (nodeName.equals("NGAY_HUY_GDICH")) {
						ngayHuyGD = nodeValue;
					}
					if (nodeName.equals("MA_KHANG")) {
						maKH = nodeValue;
					}
					if (nodeName.equals("TEN_KHANG")) {
						tenKH = nodeValue;
					}
					if (nodeName.equals("DCHI_KHANG")) {
						diachiKH = nodeValue;
					}
					if (nodeName.equals("ID_HDON")) {
						idHoaDon = nodeValue;
					}
					if (nodeName.equals("KY")) {
						ky = nodeValue;
					}
					if (nodeName.equals("THANG")) {
						thang = nodeValue;
					}
					if (nodeName.equals("NAM")) {
						nam = nodeValue;
					}
					if (nodeName.equals("LOAI_HDON")) {
						loaiHoaDon = nodeValue;
					}
					if (nodeName.equals("SO_TIEN")) {
						soTien = nodeValue;
					}
					
					
				}
				
				EvnPaymentData evnPaymentData = new EvnPaymentData(maGD, idHoaDon, maKH, soTien, maDviQly, bankId, maHuyGD, ngayGD, ngayHuyGD, tenKH, diachiKH, ky, thang, nam, loaiHoaDon);
				invoices.add(evnPaymentData);
			}
			
			evnPaymentResponse.setTotalRecord(String.valueOf(nodeList2.getLength()));
			evnPaymentResponse.setTotalPage("1");
			evnPaymentResponse.setInvoices(invoices);
			
			return evnPaymentResponse;
		} catch (RemoteException e) {
			log.error(e.getMessage(), e);
		}
		return null;
	}
}
