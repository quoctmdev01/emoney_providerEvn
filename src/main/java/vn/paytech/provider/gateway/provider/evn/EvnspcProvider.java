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
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.axis.AxisFault;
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
import org.tempuri.GetHanMucTienThuResponseGetHanMucTienThuResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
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

		client = new OkHttpClient()
					.newBuilder()
					.connectionPool(new ConnectionPool(30, 5, TimeUnit.MINUTES))
					.callTimeout(60, TimeUnit.SECONDS)
					.connectTimeout(60, TimeUnit.SECONDS)
					.readTimeout(60, TimeUnit.SECONDS)
					.addInterceptor(logging).build();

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
		if(Utils.isEmpty(transactionCode))
			transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
		invoice.setRefId(transactionCode);
		log.info("transactionCode: " + transactionCode);
		try {
			GetHanMucTienThuResponseGetHanMucTienThuResult hanmucResult = evnspcService.getHanMucTienThu(bankid, "ALL");
			log.info(mapper.writeValueAsString(hanmucResult));
			
			NodeList nodeList1 = hanmucResult.get_any()[1].getChildNodes();
			
			Node node1 = nodeList1.item(0);
			
			NodeList nodeList2 = node1.getChildNodes();
			
			NodeList node3 = nodeList2.item(0).getChildNodes();
			
			Long tienBaoLanh = 0L;
			Long tienDuocThu = 0L;
			for(int i = 0; i < node3.getLength(); i++) {
				String nodeName = node3.item(i).getNodeName();
				log.info(node3.item(i).getNodeName());
				NodeList node4 = node3.item(i).getChildNodes();
				
				String nodeValue = node4.item(0).getNodeValue();
				log.info(nodeValue);
				if(nodeName.equals("TIEN_BAOLANH")) {
					tienBaoLanh = Long.parseLong(nodeValue);
				}
				if(nodeName.equals("TIEN_DUOCTHU")) {
					tienDuocThu = Long.parseLong(nodeValue);
				}
			}
			int percent = (int)(tienDuocThu * 100.0 / tienBaoLanh + 0.5);
			if(percent <= 5) {
				throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "Không đủ tiền được phép thu / hết hạn mức EVN SPC");
			}
		} catch (Exception e) {
			if(Utils.isNotEmpty(invoice.getAmount())) {
				invoice.setAmount(0L);
				changeStatus(TransactionStatus.FAILED);
			}
				
			log.error(e.getMessage(), e);
			throw e;
		}
		

		String payload = GET_CUSTOMER_FEE_INFO_PAYLOAD
				.replace("BANK_ID", bankid)
				.replace("CUSTOMER_CODE", order.getCustomerId());
		log.info("authorize request: " + payload);
		
		try {
			switch (order.getCustomerId()) {
			
			// case timeout ngay
			case "PB16000000018":
				response  = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000009 test</a:Address><a:Bills><a:BillInfo><a:Amount>378465</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462627</a:HoaDonID><a:Month>108</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000009</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 0</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			// case nhiều hóa đơn timeout
			case "PB16000000019":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			// case nhiều hóa đơn thành công 1, pending 1
			case "PB16000000020":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			// case nhiều hóa đơn thành công 1, failed 1
			case "PB16000000021":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
			// case nhiều hóa đơn thành công 1, timeout 1
			case "PB16000000022":
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
				
			case "PB16000000099":
				// nhieu ky
//				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address>Tầng 6, tòa nhà Anna, Công viên phần mềm Quang Trung, Phường Tân Chánh Hiệp, Quận 12, Thành phố Hồ Chí Minh, Việt Nam</a:Address><a:Bills><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220710TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1136022757</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220711TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1146116108</a:HoaDonID><a:Month>7</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>220910TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1156803976</a:HoaDonID><a:Month>9</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1166607193</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221110TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1175384726</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>2879</a:Amount><a:BillCode>221210TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1185597590</a:HoaDonID><a:Month>12</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16010053638</a:CustomerCode><a:DanhSo>20009AQ</a:DanhSo><a:MaSoThue>0310041077</a:MaSoThue><a:MaTram> </a:MaTram><a:Name>Công Ty Cổ Phần Giải Pháp Thanh Toán Điện Lực Và Viễn Thông </a:Name><a:NganhNghe> </a:NganhNghe><a:PhienGCS> </a:PhienGCS><a:Session> </a:Session><a:SoCongTo>001411006314</a:SoCongTo><a:SoGhiChiSo>A0610-780</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				
				// 2 ky
//				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000009 test</a:Address><a:Bills><a:BillInfo><a:Amount>378465</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462627</a:HoaDonID><a:Month>11</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo><a:BillInfo><a:Amount>76236</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462374</a:HoaDonID><a:Month>10</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000009</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 0</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				
				// 1 ky
				response  = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><GetCustomerFeeInfoResponse xmlns=\"http://tempuri.org/\"><GetCustomerFeeInfoResult xmlns:a=\"http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC\" xmlns:i=\"http://www.w3.org/2001/XMLSchema-instance\"><a:Address> Địa chỉ mã PB16000000009 test</a:Address><a:Bills><a:BillInfo><a:Amount>378465</a:Amount><a:BillCode>221010TD</a:BillCode><a:DenNgay i:nil=\"true\"/><a:HoaDonID>1027462627</a:HoaDonID><a:Month>108</a:Month><a:SoHo>0</a:SoHo><a:TuNgay i:nil=\"true\"/><a:TyLeGia i:nil=\"true\"/><a:Year>2022</a:Year></a:BillInfo></a:Bills><a:CustomerCode>PB16000000009</a:CustomerCode><a:DanhSo>01301KPY</a:DanhSo><a:MaSoThue/><a:MaTram></a:MaTram><a:Name>Danh Thị Mượn 0</a:Name><a:NganhNghe></a:NganhNghe><a:PhienGCS></a:PhienGCS><a:Session></a:Session><a:SoCongTo>03320619</a:SoCongTo><a:SoGhiChiSo>E2909-025</a:SoGhiChiSo></GetCustomerFeeInfoResult></GetCustomerFeeInfoResponse></s:Body></s:Envelope>";
				break;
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
			if(Utils.isNotEmpty(invoice.getAmount())) {
				invoice.setAmount(0L);
				changeStatus(TransactionStatus.FAILED);
			}
				
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}

	@Override
	public void approve() throws Exception {
		log.info("start approve invoice customer_id: " + invoice.getCustomerId());
		
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
		try {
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
			
//			if(invoiceDetail.size() != order.getBillData().size()) {
//				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Số lượng hóa đơn không khớp với lần tra cứu trước");
//			}
			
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
			
//			String transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			transactionCode = invoice.getRefId();
			if(Utils.isEmpty(transactionCode))
				transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			
			log.info("transactionCode: " + transactionCode);
			invoice.setRefId(transactionCode);
			invoice.setRequestIdApprove(transactionCode);
			
			String payDate = DateUtils.toGlobalFormat(new Date());
			
			String payload = PAY_BILL_FEES_BY_CUSTOMER_CODE_PAYLOAD
					.replace("BANK_ID", bankid)
					.replace("CUSTOMER_CODE", order.getCustomerId())
					.replace("BILL_CODE", billCode)
					.replace("AMOUNT_STR", String.valueOf(invoice.getAmount()))
					.replace("PAY_DATE", payDate)
					.replace("TRANSACTION_CODE", transactionCode)
					.replace("KY_HIEU_HOA_DON", "")
					.replace("DEPART_CODE", order.getChannel().toUpperCase())
					.replace("DA_IN_HD", "1");
			
				
			log.info("approve request: " + payload);
						
			try {				
				response = "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\"><s:Body><PayBillFeesByCustomerCodeResponse xmlns=\"http://tempuri.org/\"><PayBillFeesByCustomerCodeResult><xs:schema id=\"NewDataSet\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns=\"\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\"><xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:MainDataTable=\"table\" msdata:UseCurrentLocale=\"true\"><xs:complexType><xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\"><xs:element name=\"table\"><xs:complexType><xs:sequence><xs:element name=\"TransactionCode\" type=\"xs:string\" minOccurs=\"0\"/><xs:element name=\"Status\" type=\"xs:string\" minOccurs=\"0\"/></xs:sequence></xs:complexType></xs:element></xs:choice></xs:complexType></xs:element></xs:schema><diffgr:diffgram xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\"><DocumentElement xmlns=\"\"><table diffgr:id=\"table1\" msdata:rowOrder=\"0\" diffgr:hasChanges=\"inserted\"><TransactionCode>TRANSACTION_CODE</TransactionCode><Status>STATUS_STR</Status></table></DocumentElement></diffgr:diffgram></PayBillFeesByCustomerCodeResult></PayBillFeesByCustomerCodeResponse></s:Body></s:Envelope>";
				
				String statusFake = "";
				switch (order.getCustomerId()) {
				case "PB16000000009":
					statusFake = "0";
					break;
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
				
				// timeout ngay
				case "PB16000000018":
					url = urlMockupTimeout;
					response = requestEvnSPC(payload, "PayBillFeesByCustomerCode");
					statusFake = "0";
					break;
				// case nhiều hóa đơn timeout ngay
				case "PB16000000019":
					url = urlMockupTimeout;
					response = requestEvnSPC(payload, "PayBillFeesByCustomerCode");
					statusFake = "0";
					break;
				// case nhiều hóa đơn thành công 1, pending 1
				case "PB16000000020":
					if(billCode.equals("220711TD"))
						url = urlMockupTimeout;
					response = requestEvnSPC(payload, "PayBillFeesByCustomerCode");
					statusFake = "0";
					break;
				// case nhiều hóa đơn thành công 1, failed 1
				case "PB16000000021":
					statusFake = "0";
					if(billCode.equals("220711TD"))
						statusFake = "6";
					break;
				// case nhiều hóa đơn thành công 1, timeout 1
				case "PB16000000022":
					if(billCode.equals("220711TD"))
						url = urlMockupTimeout;
					response = requestEvnSPC(payload, "PayBillFeesByCustomerCode");
					statusFake = "0";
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
				
				log.info("Start generate PayBillFeesByCustomerCode for invoice id: " + invoice.getId());
				
				String generatePayBillFeesByCustomerCode = lineSeparator
						+ "==================================" + lineSeparator
						+ tenLoaiDichVu + lineSeparator
						+ "Request: " + lineSeparator
						+ "BankID: " + bankid + lineSeparator
						+ "CustomerCode: " + invoice.getCustomerId() + lineSeparator
						+ "Billcodes: " + billCode + lineSeparator
						+ "Amount: " + invoice.getAmount() + lineSeparator
						+ "TransactionCode: " + transactionCode + lineSeparator
						+ "PayDate: " + payDate + lineSeparator
						+ "KyHieuHoaDon: " + invoice.getBillId() + lineSeparator
						+ "DepartCode: " + invoice.getChannel() + lineSeparator
						+ "==================================" + lineSeparator
						+ "Response: " + lineSeparator
						+ "TransactionCode: " + transactionCode + lineSeparator
						+ "Status: " + statusResponse + lineSeparator
						+ "==================================";
				
				log.info("End Generate PayBillFeesByCustomerCode. Result: " + generatePayBillFeesByCustomerCode);
				
				switch (statusResponse) {
				case "0":
					if(Utils.isProduct(env))
						getPhieuThu(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
					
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
				changeStatus(TransactionStatus.FAILED);
				log.error(e.getMessage(), e);
				if(e.getMessage().equals("timeout")) {
					changeStatus(TransactionStatus.PENDING);
				}
				throw e;
			}
			
		} catch (Exception e) {
			changeStatus(TransactionStatus.FAILED);
			log.error(e.getMessage(), e);
			if(e.getMessage().equals("timeout")) {
				changeStatus(TransactionStatus.PENDING);
			}
			throw e;
		}
		
		
	}

	private void getPhieuThu(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount) throws IOException {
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
	
	private void getPhieuThuTienDien(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_DIEN.replace("BANK_ID", bankid)
				.replace("TRANSACTION_CODE", transactionCode)
				.replace("HOADON_ID", idHoaDon)
				.replace("SO_TIEN", String.valueOf(amount));
		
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
			
			String generateStr = lineSeparator
					+ "==================================" + lineSeparator
					+ "Request: " + lineSeparator
					+ "BankID: " + bankid + lineSeparator
					+ "TransactionCode: " + transactionCode + lineSeparator
					+ "LoaiHDon: " + maLoaiDichVu + lineSeparator
					+ "LoaiPSinh: " + loaiPS + lineSeparator
					+ "HoaDonID: " + idHoaDon + lineSeparator
					+ "SoTien: " + Utils.vnd(amount) + lineSeparator
					+ "==================================" + lineSeparator
					+ "Response: " + lineSeparator
					+ "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator
					+ "TEN_DL: " + table.getString("TEN_DL") + lineSeparator
					+ "MA_KHANG: " + table.getString("MA_KHANG") + lineSeparator
					+ "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator
					+ "DCHI_KHANG: " + table.getString("DCHI_KHANG") + lineSeparator
					+ "KY: " + table.getInt("KY") + lineSeparator
					+ "THANG: " + table.getInt("THANG") + lineSeparator
					+ "NAM: " + table.getInt("NAM") + lineSeparator
					+ "TYLE_THUE: " + table.getLong("TYLE_THUE") + lineSeparator
					+ "KIHIEU_SERY: " + table.getString("KIHIEU_SERY") + lineSeparator
					+ "SO_SERY: " + table.get("SO_SERY").toString() + lineSeparator
					+ "SO_CTO: " + table.getLong("SO_CTO") + lineSeparator
					+ "SO_HO: " + table.getInt("SO_HO") + lineSeparator
					+ "SO_TIEN: " + table.getLong("SO_TIEN") + lineSeparator
					+ "TIEN_GTGT: " + table.getLong("TIEN_GTGT") + lineSeparator
					+ "==================================";
			
			log.info("End Generate GetPhieuThuTienDien. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
		}
		
		
	}
	
	private void getPhieuThuTienCSPK(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_CSPK.replace("BANK_ID", bankid)
				.replace("TRANSACTION_CODE", transactionCode)
				.replace("HOADON_ID", idHoaDon)
				.replace("SO_TIEN", String.valueOf(amount));
		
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
			
			String generateStr = lineSeparator
					+ "==================================" + lineSeparator
					+ "Request: " + lineSeparator
					+ "BankID: " + bankid + lineSeparator
					+ "TransactionCode: " + transactionCode + lineSeparator
					+ "HoaDonID: " + idHoaDon + lineSeparator
					+ "SoTien: " + Utils.vnd(amount) + lineSeparator
					+ "==================================" + lineSeparator
					+ "Response: " + lineSeparator
					+ "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator
					+ "TEN_DL: " + table.getString("TEN_DL") + lineSeparator
					+ "MA_KHANG: " + table.getString("MA_KHANG") + lineSeparator
					+ "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator
					+ "DCHI_KHANG: " + table.getString("DCHI_KHANG") + lineSeparator
					+ "TYLE_THUE: " + table.getLong("TYLE_THUE") + lineSeparator
					+ "KIHIEU_SERY: " + table.getString("KIHIEU_SERY") + lineSeparator
					+ "SO_SERY: " + table.get("SO_SERY").toString() + lineSeparator
					+ "KY: " + table.getInt("KY") + lineSeparator
					+ "THANG: " + table.getInt("THANG") + lineSeparator
					+ "NAM: " + table.getInt("NAM") + lineSeparator
					+ "SO_CTO: " + table.getLong("SO_CTO") + lineSeparator
					+ "SO_HO: " + table.getInt("SO_HO") + lineSeparator
					+ "TIEN_VC: " + table.getLong("TIEN_VC") + lineSeparator
					+ "THUE_VC: " + table.getLong("THUE_VC") + lineSeparator
					+ "SLUONG_VC: " + table.getLong("SLUONG_VC") + lineSeparator
					+ "COSFI: " + String.valueOf(table.get("COSFI")) + lineSeparator
					+ "KCOSFI: " + String.valueOf(table.get("KCOSFI")) + lineSeparator
					+ "SLUONG_HC: " + table.getLong("SLUONG_HC") + lineSeparator
					+ "TIEN_HC: " + table.getLong("TIEN_HC") + lineSeparator
					+ "==================================";
			
			log.info("End Generate GetPhieuThuTienCSPK. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
		}
	}
	
	private  void getPhieuThuTienDichVu(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount) throws IOException {
		String payload = GET_PHIEU_THU_TIEN_DV.replace("BANK_ID", bankid)
				.replace("TRANSACTION_CODE", transactionCode)
				.replace("LOAI_HOADON", maLoaiDichVu)
				.replace("LOAI_PS", loaiPS)
				.replace("HOADON_ID", idHoaDon)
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
			
			String generateStr = lineSeparator
					+ "==================================" + lineSeparator
					+ "Request: " + lineSeparator
					+ "BankID: " + bankid + lineSeparator
					+ "TransactionCode: " + transactionCode + lineSeparator
					+ "LoaiHDon: " + maLoaiDichVu + lineSeparator
					+ "LoaiPSinh: " + loaiPS + lineSeparator
					+ "HoaDonID: " + idHoaDon + lineSeparator
					+ "SoTien: " + Utils.vnd(amount) + lineSeparator
					+ "==================================" + lineSeparator
					+ "Response: " + lineSeparator
					+ "TEN_CTY_DL: " + table.getString("TEN_CTY_DL") + lineSeparator
					+ "TEN_DL: " + table.getString("TEN_DL") + lineSeparator
					+ "THANG: " + thang + lineSeparator
					+ "NAM: " + table.getInt("NAM") + lineSeparator
					+ "TEN_KHANG: " + table.getString("TEN_KHANG") + lineSeparator
					+ "DIA_CHI: " + table.getString("DIA_CHI") + lineSeparator
					+ "MA_KHANG: " + table.getString("MA_KHANG") + lineSeparator
					+ "ID_HDON: " + table.getLong("ID_HDON") + lineSeparator
					+ "TEN_LOAI_CPHI: " + table.getString("TEN_LOAI_CPHI") + lineSeparator
					+ "NGAY_PHANH: " + table.getString("NGAY_PHANH") + lineSeparator
					+ "SO_TIEN: " + table.getLong("SO_TIEN") + lineSeparator
					+ "TYLE_THUE: " + table.getLong("TYLE_THUE") + lineSeparator
					+ "TIEN_THUE: " + table.getLong("TIEN_THUE") + lineSeparator
					+ "TONG_TIEN: " + table.getLong("TONG_TIEN") + lineSeparator
					+ "==================================";
			
			log.info("End Generate PhieuThuTienDV. Result: " + generateStr);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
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
			log.error(e.getMessage(), e);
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
				
//				lstVO.add(new VO("Date", billCode.substring(2, 4) + "/" + billCode.substring(0, 2), "DATE"));
				
				String dot = billCode.substring(4, 5);
				lstVO.add(new VO("Đợt", dot, "DOT"));
				
				lstVO.add(new VO("Kỳ", billCode.substring(2, 4) + "/" + nam, "KYTT"));
				
				String maLoaiHoaDon = billCode.substring(5, 6);
				lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
				
				String maLoaiDichVu = billCode.substring(6, 8);
				lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
				
				invoiceDetail.add(lstVO);
			}
			
			if(invoiceDetail.size() > 1) {
				// tìm tháng và năm xa nhất trong danh sách hóa đơn
				String firstThang = "";
				String firstNam = "";
				for(VO vo: invoiceDetail.get(0)) {
					if(vo.getType().equals("Thang")) {
						firstThang = vo.getValue();
					}
					if(vo.getType().equals("Nam")) {
						firstNam = vo.getValue();
					}
				}
				
				// get các item có Thang trùng với tháng của hóa đơn xa nhất
				List<List<VO>> invoiceDetail2 = new ArrayList<List<VO>>();
				for(int i= 0; i < invoiceDetail.size(); i++) {
					for(VO vo: invoiceDetail.get(i)) {
						if(vo.getType().equals("Thang") && vo.getValue().equals(firstThang)) {
							invoiceDetail2.add(invoiceDetail.get(i));
						}
					}
				}
				
				// get các item có Nam trùng với năm của hóa đơn xa nhất
				List<List<VO>> invoiceDetail3 = new ArrayList<List<VO>>();
				for(int i= 0; i < invoiceDetail2.size(); i++) {
					for(VO vo: invoiceDetail2.get(i)) {
						if(vo.getType().equals("Thang") && vo.getValue().equals(firstThang)) {
							invoiceDetail3.add(invoiceDetail2.get(i));
						}
					}
				}
				
				invoiceDetail = invoiceDetail3;
				Long lastTotalAmount = 0L;
				for(List<VO> listVO: invoiceDetail3) {
					for(VO vo: listVO) {
						if(vo.getType().equals("CURRENCY")) {
							lastTotalAmount += Long.parseLong(vo.getValue());
						}
					}
				}
				totalAmount = lastTotalAmount;
			}
			
			invoice.setAmount(totalAmount);
			
			changeStatus(TransactionStatus.AUTHORIZED);
		} catch (Exception e) {
			log.info(e.getMessage(), e);
			throw new RestException(MerchantCode.INVOICE_PAID, order);
		}
		
//		log.info("invoiceDetail: " + mapper.writeValueAsString(invoiceDetail));
	}

//	@Override
	public void parse2() throws DOMException, Exception {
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
				
//				lstVO.add(new VO("Date", billCode.substring(2, 4) + "/" + billCode.substring(0, 2), "DATE"));
				
				String dot = billCode.substring(4, 5);
				lstVO.add(new VO("Đợt", dot, "DOT"));
				
				lstVO.add(new VO("Kỳ", billCode.substring(2, 4) + "/" + nam, "KYTT"));
				
				String maLoaiHoaDon = billCode.substring(5, 6);
				lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
				
				String maLoaiDichVu = billCode.substring(6, 8);
				lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
				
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
			
			String cancelDate = DateUtils.toGlobalFormat(new Date());
			
			String payloadCancelBillByCustomerCode = CANCEL_BILL_BY_CUSTOMER_CODE.replace("BANK_ID", bankid)
																					.replace("CUSTOMER_CODE", invoice.getCustomerId())
																					.replace("BILL_CODE", billCode)
																					.replace("AMOUNT_STR", amount)
																					.replace("CANCEL_DATE", cancelDate)
																					.replace("TRANSACTION_CODE", transactionCode);
			
			log.info("CancelBillFeesByCustomerCode request: " + payloadCancelBillByCustomerCode);
			
			response = requestEvnSPC(payloadCancelBillByCustomerCode, "CancelBillFeesByCustomerCode");
			
			log.info("CancelBillFeesByCustomerCode response: " + response);
			
			// parse response CancelBillFeesByCustomerCode
			JSONObject jsonObjectCancel = XML.toJSONObject(response);
			int jsonEnvelopeCancelStatus = jsonObjectCancel.getJSONObject("s:Envelope").getJSONObject("s:Body")
					.getJSONObject("CancelBillFeesByCustomerCodeResponse").getInt("CancelBillFeesByCustomerCodeResult");
			
			log.info("Start generate CancelBillFeesByCustomerCodeResponse for invoice id: " + invoice.getId());
			
			String generateCancelBillFeesByCustomerCodeResponse = lineSeparator
					+ "==================================" + lineSeparator
					+ "Request: " + lineSeparator
					+ "BankID: " + bankid + lineSeparator
					+ "CustomerCode: " + invoice.getCustomerId() + lineSeparator
					+ "Billcodes: " + billCode + lineSeparator
					+ "Amount: " + invoice.getAmount() + lineSeparator
					+ "TransactionCode: " + transactionCode + lineSeparator
					+ "CancelDate: " + cancelDate + lineSeparator
					+ "==================================" + lineSeparator
					+ "Response: " + lineSeparator
					+ "CancelBillFeesByCustomerCode: " + jsonEnvelopeCancelStatus + lineSeparator
					+ "==================================";
			
			log.info("End generate CancelBillFeesByCustomerCodeResponse. Result: " + generateCancelBillFeesByCustomerCodeResponse);
			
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
		
		if(Utils.isEmpty(invoice.getRefId())) {
			throw new RestException(MerchantCode.INVOICE_NOTFOUND);
		}
		
		// test inquiry
		Calendar tuNgay = Calendar.getInstance();
		tuNgay.setTime(invoice.getCreateDate());
		tuNgay.set(Calendar.HOUR, 0);
		tuNgay.set(Calendar.MINUTE, 0);
		tuNgay.set(Calendar.SECOND, 1);
		
		Calendar denNgay = Calendar.getInstance();
		denNgay.setTime(invoice.getUpdateDate()!=null ? invoice.getUpdateDate() : invoice.getCreateDate());
		denNgay.set(Calendar.HOUR, 23);
		denNgay.set(Calendar.MINUTE, 59);
		denNgay.set(Calendar.SECOND, 59);
		
		// IN13566868711208703648 - failed
		// IN10693529611208759279 - success
		PaymentInfo[] listPayment = evnspcService.getPaymentInfos(bankid, tuNgay, denNgay, invoice.getRefId());
		
		log.info(mapper.writeValueAsString(listPayment));
		
		if(listPayment.length < 1) {
			changeStatus(TransactionStatus.FAILED);
//			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			return;
		}
		
		for(PaymentInfo paymentInfo: listPayment) {
			if(String.valueOf(paymentInfo.getHoaDonID()).equals(invoice.getBillId())) {
				int result = changeStatus(TransactionStatus.APPROVED);
				if(result < 1) {
					changeStatus(TransactionStatus.PENDING);
				}
				break;
			}
		}
		
		return;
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
