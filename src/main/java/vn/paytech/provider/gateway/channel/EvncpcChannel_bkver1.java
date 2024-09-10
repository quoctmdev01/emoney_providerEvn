package vn.paytech.provider.gateway.channel;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.config.ResponseWrapper;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evncpc.BankCancelRequest;
import vn.paytech.provider.gateway.io.evncpc.BankCheckConfirm;
import vn.paytech.provider.gateway.io.evncpc.BankCheckConfirmNew;
import vn.paytech.provider.gateway.io.evncpc.BankConfirmDichVuRequest;
import vn.paytech.provider.gateway.io.evncpc.BankConfirmRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequestHoaDon;
import vn.paytech.provider.gateway.io.evncpc.BankRequestTienDatCoc;
import vn.paytech.provider.gateway.io.evncpc.BaseRequest;
import vn.paytech.provider.gateway.io.evncpc.DataSet;
import vn.paytech.provider.gateway.io.evncpc.DichVuKhac;
import vn.paytech.provider.gateway.io.evncpc.Guarantee;
import vn.paytech.provider.gateway.io.evncpc.HoaDon;
import vn.paytech.provider.gateway.io.evncpc.Khachhang;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EvncpcChannel_bkver1 extends CoreChannel {
	private static int inquiryCase1 = 2;
	private static int inquiryCase2 = 2;
	
	@Value("${evncpc.url}")
	String baseUrl;
	
	@Value("${evncpc.bankid}")
	int bankid;
	
	@Value("${evncpc.pass_conn}")
	String pass_conn;
	
	public int getBankId() {
		return this.bankid;
	}
	
	/**
	 * Lấy thông tin khách hàng, các hóa đơn
	 * @param customerId
	 * @param channel
	 * @param context
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankrequest(String customerId, String channel, String context) throws JsonProcessingException, JAXBException {
		BankRequest bankRequest = new BankRequest();
		bankRequest.setBankid(bankid);
		bankRequest.setMa_khang(customerId);
		bankRequest.setMadiemthu(channel);
		bankRequest.setPass_conn(pass_conn);
		
		String url = baseUrl + "/" + context;
		
		ResponseWrapper<String> response = processRequest(url, bankRequest, true);
		
		return response;
	}
	
	/**
	 * Thực hiện thanh toán
	 * @param dainhd
	 * @param hoadon_id
	 * @param kieuthu
	 * @param ma_khang
	 * @param macn
	 * @param magiaodich
	 * @param ngaygio
	 * @param sotien
	 * @param context
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankConfirm(String dainhd, String hoadon_id, String kieuthu, String ma_khang, String macn, String magiaodich, String ngaygio, String sotien, String context) throws JsonProcessingException, JAXBException {
		BankConfirmRequest bankConfirm = new BankConfirmRequest();
		bankConfirm.setBankid(bankid);
		bankConfirm.setPass_conn(pass_conn);
		
		bankConfirm.setDainhd(dainhd);
		bankConfirm.setHoadon_id(hoadon_id);
		bankConfirm.setKieuthu(kieuthu);
		bankConfirm.setMa_khang(ma_khang);
		bankConfirm.setMacn(macn);
		bankConfirm.setMagiaodich(magiaodich);
		bankConfirm.setNgaygio(ngaygio);
		bankConfirm.setSotien(sotien);
		
		String url = baseUrl + "/" + context;
		
		ResponseWrapper<String> response = processRequest(url, bankConfirm, true);
				
		return response;
	}
	
	public ResponseWrapper<String> bankConfirmDichVu(String ma_dviqly, String dainhd, String hoadon_id, String loai_hdon, String kieuthu, String ma_khang, String macn, String magiaodich, String ngaygio, String sotien, String context) throws JsonProcessingException, JAXBException {
		BankConfirmDichVuRequest bankConfirmDichVu = new BankConfirmDichVuRequest();
		bankConfirmDichVu.setBankid(bankid);
		bankConfirmDichVu.setPass_conn(pass_conn);
		
		bankConfirmDichVu.setDainhd(dainhd);
		bankConfirmDichVu.setHoadon_id(hoadon_id);
		bankConfirmDichVu.setKieuthu(kieuthu);
		bankConfirmDichVu.setMa_khang(ma_khang);
		bankConfirmDichVu.setMacn(macn);
		bankConfirmDichVu.setMagiaodich(magiaodich);
		bankConfirmDichVu.setNgaygio(ngaygio);
		bankConfirmDichVu.setSotien(sotien);
		
		String url = baseUrl + "/" + context;
		
		ResponseWrapper<String> response = processRequest(url, bankConfirmDichVu, true);
				
		return response;
	}
	
	/**
	 * Lấy thông tin chi tiết hóa đơn
	 * Tạm thời không dùng gì cả
	 * @param hoadon_id
	 * @param ma_dviqly
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	@Deprecated
	public ResponseWrapper<String> bankRequestHoaDon(String hoadon_id, String ma_dviqly) throws JsonProcessingException, JAXBException {
		BankRequestHoaDon bankRequestHoaDon = new BankRequestHoaDon();
		bankRequestHoaDon.setBankid(bankid);
		bankRequestHoaDon.setPass_conn(pass_conn);
		
		bankRequestHoaDon.setHoadon_id(hoadon_id);
		bankRequestHoaDon.setMa_dviqly(ma_dviqly);
		
		String url = baseUrl + "/bankrequesthoadon";
		
		ResponseWrapper<String> response = processRequest(url, bankRequestHoaDon, true);
		
		return response;
	}
	
	/**
	 * Kiểm tra trạng thái thanh toán
	 * @param ma_khang
	 * @param ma_gd
	 * @param context
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankCheckConfirm(String ma_khang, String ma_gd, String ma_hd, String so_tien, String context) throws JsonProcessingException, JAXBException {
		BankCheckConfirm bankCheckConfirm = new BankCheckConfirm();
		bankCheckConfirm.setBankid(bankid);
		bankCheckConfirm.setPass_conn(pass_conn);
		
		bankCheckConfirm.setMa_hd(ma_hd);
		bankCheckConfirm.setSo_tien(so_tien);
		
		bankCheckConfirm.setMa_khang(ma_khang);
		bankCheckConfirm.setMa_gd(ma_gd);
		
		String url = baseUrl + "/" + context;
		
		if(Utils.isNotProduct(env)) {
			switch (ma_khang.toUpperCase()) {
			case "PC10II0000210":
				url = "https://devservice.vitapay.vn:9955/test-evncpc" + "/" + context;
				break;

			default:
				break;
			}
		}
		
		ResponseWrapper<String> response = processRequest(url, bankCheckConfirm, true);
		
		return response;
	}
	
	/**
	 * Kiểm tra trạng thái thanh toán new
	 * @param ma_khang
	 * @param ma_gd
	 * @param context
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankCheckConfirmNew(String ma_khang, String ma_gd, String ma_hd, String so_tien, String context) throws JsonProcessingException, JAXBException {
		BankCheckConfirmNew bankCheckConfirm = new BankCheckConfirmNew();
		bankCheckConfirm.setBankid(bankid);
		bankCheckConfirm.setPass_conn(pass_conn);
		
		bankCheckConfirm.setId_hdon(ma_hd);
		bankCheckConfirm.setSo_tien(so_tien);
		
		bankCheckConfirm.setMa_khang(ma_khang);
		bankCheckConfirm.setMa_gd(ma_gd);
		
		String url = baseUrl + "/" + context;
		
		if(Utils.isNotProduct(env)) {
			switch (ma_khang.toUpperCase()) {
			case "PC10II0000210":
				url = "https://devservice.vitapay.vn:9955/test-evncpc" + "/" + context;
				break;
			case "PC10II0000211":
			case "PC10II0000800":
			case "PC10II0000801":
				url = "https://devservice.vitapay.vn:9955/test-evncpc" + "/" + context;
				break;
			default:
				break;
			}
		}
		
		ResponseWrapper<String> response = processRequest(url, bankCheckConfirm, true);
		
		return response;
	}
	
	/**
	 * Hủy thanh toán hóa đơn
	 * @param ma_khang
	 * @param hoadon_id
	 * @param sotien
	 * @param magiaodich
	 * @param mahuygiaodich
	 * @param context
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankCancel(String ma_khang, String hoadon_id, String sotien, String magiaodich, String mahuygiaodich, String context) throws JsonProcessingException, JAXBException {
		BankCancelRequest bankCancel = new BankCancelRequest();
		bankCancel.setBankid(bankid);
		bankCancel.setPass_conn(pass_conn);
		
		bankCancel.setMa_khang(ma_khang);
		bankCancel.setHoadon_id(hoadon_id);
		bankCancel.setSotien(sotien);
		bankCancel.setMagiaodich(magiaodich);
		bankCancel.setMahuygiaodich(mahuygiaodich);
		
		String url = baseUrl + "/" + context;
		
		ResponseWrapper<String> response = processRequest(url, bankCancel, true);
		
		return response;
	}
	
	public ResponseWrapper<String> bankRequestTienDatCoc(String ma_dviqly, String context) throws JsonProcessingException, JAXBException {
		BankRequestTienDatCoc bankRequestTienDatCoc = new BankRequestTienDatCoc();
		bankRequestTienDatCoc.setBankid(bankid);
		
		bankRequestTienDatCoc.setMa_dviqly(ma_dviqly);
		
		String url = baseUrl + "/" + context;
		
		ResponseWrapper<String> response = processRequest(url, bankRequestTienDatCoc, true);
		
		return response;
	}
	
	/**
	 * Xử lý request
	 * @param url
	 * @param obj
	 * @param enableLog
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	private ResponseWrapper<String> processRequest(String url, BaseRequest obj, boolean enableLog) throws JsonProcessingException, JAXBException {
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        MultiValueMap<String, String> request = obj.convertToMultiValueMap();
        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        Class requestClass = null;
        if(url.endsWith("bankrequest")) {
        	requestClass = BankRequest.class;
        }
        
        if(url.endsWith("bankconfirm") || url.endsWith("bankconfirm_dichvu")) {
    		requestClass = BankConfirmRequest.class;
        }
        
        if(url.endsWith("bankcancel")) {
        	requestClass = BankCancelRequest.class;
        }
        
        if(url.endsWith("bankcheckconfirm")) {
    		requestClass = BankCheckConfirm.class;
        }
        
        if(url.endsWith("bankcheckconfirm_new")) {
    		requestClass = BankCheckConfirmNew.class;
        }
        
        if(url.endsWith("bankrequest_tiendatcoc")) {
        	requestClass = BankRequestTienDatCoc.class;
        }
        
        
        if(Utils.isNotProduct(env)) {
        	HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = 200;
    		String fakeXml = "";
        	
        	if(url.endsWith("bankrequest")) {
        		BankRequest requestObj = (BankRequest) obj;
        		requestClass = BankRequest.class;
        		
        		switch (requestObj.getMa_khang()) {
        		case "PC10II0000100":
        		case "PC10II0000101":
        		case "PC10II0000102":
        		case "PC10II0000103":
        		case "PC10II0000104":
        		case "PC10II0000105":
        		case "PC10II0000106":
        		case "PC10II0000107":
        		case "PC10II0000108":
        		case "PC10II0000200":
        		case "PC10II0000300":
        		case "PC10II0000301":
        		case "PC10II0000502":
        		case "PC10II0000503":
        		case "PC10II0000504":
				case "PC10II0000000": // nợ 1 hóa đơn
				case "PC10II0000600":
				case "PC10II0000700":
				case "PC10II0000703":
				case "PC10II0000704":
				case "PC10II0000705":
				case "PC03AA0000001":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000000</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000001": // nợ 2 hóa đơn cùng 1 kỳ tháng 07/23
				case "PC10II0000201":
				case "PC10II0000501":
				case "PC10II0000505":
				case "PC10II0000601":
				case "PC10II0000701":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000001</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
							"        <MAHD>23072</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000002</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000202": // nợ 2 hóa đơn cùng 1 kỳ
				case "PC10II0000203":
				
				
				
				case "PC10II0000210":
				case "PC10II0000211":
				case "PC10II0000208":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>100001</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
							"        <MAHD>23072</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>100002</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000204":
				case "PC10II0000205":
				case "PC10II0000005":
				case "PC10II0000006":
				case "PC10II0000206":
				case "PC10II0000207":
				case "PC10II0000009":
				case "PC10II0000010":
				case "PC10II0000702":
				case "PC10II0000800":
				case "PC10II0000801":
				case "PC10II0000002": // nợ 2 hóa đơn tháng 07/23 và 08/23
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000003</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
							"        <MAHD>23081</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>08/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-07-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-08-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000004</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC11II0004756":
					if(inquiryCase1 % 2 == 0) {
						fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
								"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
								"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
								"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
								"      <xs:complexType>\r\n" + 
								"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
								"          <xs:element name=\"Khachhang\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"          <xs:element name=\"HoaDon\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"          <xs:element name=\"DichVuKhac\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"        </xs:choice>\r\n" + 
								"      </xs:complexType>\r\n" + 
								"    </xs:element>\r\n" + 
								"  </xs:schema>\r\n" + 
								"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
								"    <NewDataSet xmlns=\"\">\r\n" + 
								"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
								"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
								"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
								"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
								"        <MADL>PC10II</MADL>\r\n" + 
								"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
								"        <PHIEN>04</PHIEN>\r\n" + 
								"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
								"        <DANHSO>-</DANHSO>\r\n" + 
								"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
								"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
								"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
								"      </Khachhang>\r\n" + 
								"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
								"        <MAHD>23071</MAHD>\r\n" + 
								"        <SOTIEN>42924</SOTIEN>\r\n" + 
								"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
								"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
								"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
								"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
								"        <HOADONID>000003</HOADONID>\r\n" + 
								"        <SOHO>1</SOHO>\r\n" + 
								"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
								"      </HoaDon>\r\n" + 
								"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
								"        <MAHD>23081</MAHD>\r\n" + 
								"        <SOTIEN>42924</SOTIEN>\r\n" + 
								"        <MOTA>08/23(1): 42924</MOTA>\r\n" + 
								"        <TUNGAY>2023-07-05T00:00:00+07:00</TUNGAY>\r\n" + 
								"        <DENNGAY>2023-08-04T00:00:00+07:00</DENNGAY>\r\n" + 
								"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
								"        <HOADONID>000004</HOADONID>\r\n" + 
								"        <SOHO>1</SOHO>\r\n" + 
								"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
								"      </HoaDon>\r\n" + 
								"    </NewDataSet>\r\n" + 
								"  </diffgr:diffgram>\r\n" + 
								"</DataSet>";
					} else {
						fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
								"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
								"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
								"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
								"      <xs:complexType>\r\n" + 
								"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
								"          <xs:element name=\"Khachhang\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"          <xs:element name=\"HoaDon\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"          <xs:element name=\"DichVuKhac\">\r\n" + 
								"            <xs:complexType>\r\n" + 
								"              <xs:sequence>\r\n" + 
								"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
								"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
								"              </xs:sequence>\r\n" + 
								"            </xs:complexType>\r\n" + 
								"          </xs:element>\r\n" + 
								"        </xs:choice>\r\n" + 
								"      </xs:complexType>\r\n" + 
								"    </xs:element>\r\n" + 
								"  </xs:schema>\r\n" + 
								"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
								"    <NewDataSet xmlns=\"\">\r\n" + 
								"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
								"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
								"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
								"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
								"        <MADL>PC10II</MADL>\r\n" + 
								"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
								"        <PHIEN>04</PHIEN>\r\n" + 
								"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
								"        <DANHSO>-</DANHSO>\r\n" + 
								"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
								"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
								"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
								"      </Khachhang>\r\n" + 
								"    </NewDataSet>\r\n" + 
								"  </diffgr:diffgram>\r\n" + 
								"</DataSet>";
					}
					
//					inquiryCase1++;
					
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000003": // nợ 3 hóa đơn, 2 kỳ tháng 07/23 và 1 kỳ 08/23
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000005</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
							"        <MAHD>23072</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000006</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon3\" msdata:rowOrder=\"2\">\r\n" + 
							"        <MAHD>23081</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>08/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-07-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-08-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000007</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000004": // nợ 3 hóa đơn, kỳ tháng 07/23 nợ 2 hóa đơn TD và VC và 1 kỳ 08/23 nợ 1 TD
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Khachhang\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TENKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIACHIKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MASOTHUEKH\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"PHIEN\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOGHICSCMIS\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DANHSO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOCONGTO\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGANHNGHE\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DIENTHOAI\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"HoaDon\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MAHD\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MOTA\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TUNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DENNGAY\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"GIABIEU\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOHO\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"          <xs:element name=\"DichVuKhac\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MADL\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"HOADONID\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"TEN_LOAI_HDON\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAY_PSINH\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SO_TIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Khachhang diffgr:id=\"Khachhang1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAKH>"+requestObj.getMa_khang()+"</MAKH>\r\n" + 
							"        <TENKH>Rơ Châm A Viên "+requestObj.getMa_khang()+"</TENKH>\r\n" + 
							"        <DIACHIKH>1/1H</DIACHIKH>\r\n" + 
							"        <MADL>PC10II</MADL>\r\n" + 
							"        <MASOTHUEKH xml:space=\"preserve\"> </MASOTHUEKH>\r\n" + 
							"        <PHIEN>04</PHIEN>\r\n" + 
							"        <SOGHICSCMIS>IX6</SOGHICSCMIS>\r\n" + 
							"        <DANHSO>-</DANHSO>\r\n" + 
							"        <SOCONGTO>15139685</SOCONGTO>\r\n" + 
							"        <NGANHNGHE>4402</NGANHNGHE>\r\n" + 
							"        <DIENTHOAI>0793659197</DIENTHOAI>\r\n" + 
							"      </Khachhang>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000008</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon2\" msdata:rowOrder=\"1\">\r\n" + 
							"        <MAHD>23071</MAHD>\r\n" + 
							"        <SOTIEN>8600</SOTIEN>\r\n" + 
							"        <MOTA>07/23(1): 8600</MOTA>\r\n" + 
							"        <TUNGAY>2023-06-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-07-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000009</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>VC</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"      <HoaDon diffgr:id=\"HoaDon3\" msdata:rowOrder=\"2\">\r\n" + 
							"        <MAHD>23081</MAHD>\r\n" + 
							"        <SOTIEN>42924</SOTIEN>\r\n" + 
							"        <MOTA>08/23(1): 42924</MOTA>\r\n" + 
							"        <TUNGAY>2023-07-05T00:00:00+07:00</TUNGAY>\r\n" + 
							"        <DENNGAY>2023-08-04T00:00:00+07:00</DENNGAY>\r\n" + 
							"        <GIABIEU xml:space=\"preserve\"> </GIABIEU>\r\n" + 
							"        <HOADONID>000010</HOADONID>\r\n" + 
							"        <SOHO>1</SOHO>\r\n" + 
							"        <LOAI_HDON>TD</LOAI_HDON>\r\n" + 
							"      </HoaDon>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);

				default:
					break;
				}
        	}
        	
        	if(url.endsWith("bankconfirm") || url.endsWith("bankconfirm_dichvu")) {
        		BankConfirmRequest requestObj = (BankConfirmRequest) obj;
        		requestClass = BankConfirmRequest.class;
        		
        		switch (requestObj.getMa_khang()) {
        		case "PC10II0000703":
        		case "PC10II0000705":
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">zzz</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000704":
        			if(inquiryCase2 % 2 == 0) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">zzz</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        				
        			}
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">005</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PQ05000493650": // case sai định dạng ngày giờ
        			requestObj.setNgaygio("123123");
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        			ResponseWrapper<String> response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PQ05000521996": // case truyền sai mã ngân hàng
        			requestObj.setBankid(1111111111);
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PC11KK0006700": // case không truyền mã giao dịch
        			requestObj.setMagiaodich(null);
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PQ10000112143": // case không truyền số tiền
        			requestObj.setSotien(null);
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PC05BB0900757": // case truyền sai số tiền
        			requestObj.setSotien("11");
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
				case "PC10II0000000":
				case "PC10II0000001":
				case "PC10II0000002":
				case "PC10II0000003":
				case "PC10II0000004":
				case "PC10II0000501":
				case "PC10II0000502":
				case "PC10II0000503":
				case "PC10II0000504":
				case "PC10II0000505":
				case "PC10II0000600":
				case "PC10II0000700":
				case "PC10II0000701":
				case "PC10II0000702":
				case "PC10II0000601":
				case "PC10II0000602":
				case "PC03AA0000001":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);

				// case thất bại
				case "PC10II0000100": // bankid khong phu hop
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">001</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000101": // Khong tim thay thong tin khach hang
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">003</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000102": // Tien no <> tien ngan hang
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">004</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000103": // hoa don nay da het no
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">005</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000104": // Ngay nop <> ngay he thong (chi cho huy cac hoa don trong ngay)
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">006</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000105": // hoa don nay da gach no ----> ngan hang ko the xoa
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">007</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000106": // khong ket noi duoc database
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">008</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000107": // Lỗi khác
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">009</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000108": // Vượt quá số tiền đặt cọc
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">010</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
					
        		case "PC10II0000200": // timeout 1 hóa đơn
        			url = urlMockup120s;
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PC10II0000300": // timeout 1 hóa đơn
        		case "PC10II0000301":
        			url = urlMockup120s;
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PC10II0000201": // 2 hóa đơn timeout hóa đơn đầu
        			url = urlMockup120s;
        			response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        			
        			return response;
        		case "PC10II0000202": // 2 hóa đơn timeout hóa đơn thứ 2 -> inquiry thành công
        			if(requestObj.getHoadon_id().equals("100002")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000800":
        			if(requestObj.getHoadon_id().equals("000004")) {
        				fakeXml = "";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000203": // 2 hóa đơn timeout hóa đơn thứ 2 -> inquiry thất bại
        			if(requestObj.getHoadon_id().equals("100002")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000005": // 2 hóa đơn timeout hóa đơn thứ 2 -> inquiry thành công
        			if(requestObj.getHoadon_id().equals("000004")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000006": // 2 hóa đơn timeout hóa đơn thứ 2 -> inquiry thất bại
        			if(requestObj.getHoadon_id().equals("000004")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000210": // 2 hóa đơn, hóa đơn thứ 2 hết hạn mức
        			if(requestObj.getHoadon_id().equals("100002")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">010</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000204": // 2 hóa đơn, hóa đơn thứ 2 hết hạn mức
        			if(requestObj.getHoadon_id().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">010</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000211":
        			if(requestObj.getHoadon_id().equals("100002")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">007</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000205": // 2 hóa đơn, hóa đơn thứ 2 hết nợ
        			if(requestObj.getHoadon_id().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">007</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000801":
        			if(requestObj.getHoadon_id().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">007</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000206": // 2 hóa đơn timeout hóa đơn thứ nhất -> inquiry thất bại
        			if(requestObj.getHoadon_id().equals("000003")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000207": // 2 hóa đơn timeout hóa đơn thứ nhất -> inquiry thành công
        			if(requestObj.getHoadon_id().equals("000003")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        			
        		case "PC10II0000009": // 2 hóa đơn khác kỳ timeout hóa đơn thứ nhất -> inquiry thành công
        			if(requestObj.getHoadon_id().equals("000003")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000010": // 2 hóa đơn khác kỳ timeout hóa đơn thứ nhất -> inquiry thất bại
        			if(requestObj.getHoadon_id().equals("000003")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        			
        		
        		case "PC10II0000208": // 2 hóa đơn timeout hóa đơn thứ nhất -> inquiry thành công
        			if(requestObj.getHoadon_id().equals("100001")) {
        				url = urlMockup120s;
        				response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
            			
            			return response;
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
				default:
					break;
				}
        	}
        	
        	if(url.endsWith("bankcancel")) {
        		BankCancelRequest requestObj = (BankCancelRequest) obj;
        		requestClass = BankCancelRequest.class;
        		
        		switch (requestObj.getMa_khang()) {
				case "PC10II0000000":
				case "PC10II0000001":
				case "PC10II0000002":
				case "PC10II0000003":
				case "PC10II0000004":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);

				case "PC10II0000501":
					if(requestObj.getHoadon_id().equals("000001")) {
						fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
								"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">006</anyType>";
						return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
					} else {
						fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
								"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
						return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
					}
				case "PC10II0000503":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">006</anyType>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000504":
					url = urlMockup60s;
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        	        ResponseWrapper<String> response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        	        
        	        return response;
				case "PC10II0000505":
					if(requestObj.getHoadon_id().equals("000001")) {
						url = urlMockup60s;
	        			request = requestObj.convertToMultiValueMap();
	        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
	        	        response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
	        	        
	        	        return response;
					} else {
						fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
								"<anyType xmlns:q1=\"http://www.w3.org/2001/XMLSchema\" d1p1:type=\"q1:string\" xmlns:d1p1=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns=\"http://tempuri.org/\">000</anyType>";
						return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
					}
				case "PQ03000275727":
					requestObj.setHoadon_id("000000");
					
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        	        response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        	        
        	        return response;
				case "PQ11000000871":
					requestObj.setMa_khang("123123");
					
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        	        response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        	        
        	        return response;
				case "PC05II0944336":
					requestObj.setSotien("123123");
					
        			request = requestObj.convertToMultiValueMap();
        	        requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        	        response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
        	        
        	        return response;
				default:
					break;
				}
        	}
        	
        	if(url.endsWith("bankcheckconfirm")) {
        		BankCheckConfirm requestObj = (BankCheckConfirm) obj;
        		requestClass = BankCheckConfirm.class;
        		
        		switch (requestObj.getMa_khang()) {
        		case "PC10II0000202":
        		case "PC10II0000005":
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
							"        <DAINHD>0</DAINHD>\r\n" + 
							"      </Table>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000006":
        			if(requestObj.getMa_hd().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000009":
        			if(requestObj.getMa_hd().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000010":
        			if(requestObj.getMa_hd().equals("000003")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000203":
        			if(requestObj.getMa_hd().equals("100002")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000204":
        		case "PC10II0000205":
        			if(requestObj.getMa_hd().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000206":
        			if(requestObj.getMa_hd().equals("000003")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000207":
    				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
							"        <DAINHD>0</DAINHD>\r\n" + 
							"      </Table>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			
        		case "PC10II0000200":
        		case "PC10II0000300":
				case "PC10II0000000":
				case "PC10II0000001":
				case "PC10II0000002":
				case "PC10II0000003":
				case "PC10II0000004":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
							"        <MA_HD>"+requestObj.getMa_hd()+"</MA_HD>\r\n" + 
							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
							"        <DAINHD>0</DAINHD>\r\n" + 
							"      </Table>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000301":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				default:
					break;
				}
        	}
        	
        	if(url.endsWith("bankcheckconfirm_new")) {
        		BankCheckConfirmNew requestObj = (BankCheckConfirmNew) obj;
        		requestClass = BankCheckConfirmNew.class;
        		
        		switch (requestObj.getMa_khang()) {
        		case "PC10II0000202":
        		case "PC10II0000005":
        		case "PC10II0000600":
        		case "PC10II0000601":
        		case "PC10II0000602":
        		case "PC10II0000800":
        			fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        		case "PC10II0000006":
        			if(requestObj.getId_hdon().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000009":
        			if(requestObj.getId_hdon().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000010":
        			if(requestObj.getId_hdon().equals("000003")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000203":
        			if(requestObj.getId_hdon().equals("100002")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000204":
        		case "PC10II0000205":
        			if(requestObj.getId_hdon().equals("000004")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000206":
        			if(requestObj.getId_hdon().equals("000003")) {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			} else {
        				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
    							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
    							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
    							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
    							"      <xs:complexType>\r\n" + 
    							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
    							"          <xs:element name=\"Table\">\r\n" + 
    							"            <xs:complexType>\r\n" + 
    							"              <xs:sequence>\r\n" + 
    							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
    							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
    							"              </xs:sequence>\r\n" + 
    							"            </xs:complexType>\r\n" + 
    							"          </xs:element>\r\n" + 
    							"        </xs:choice>\r\n" + 
    							"      </xs:complexType>\r\n" + 
    							"    </xs:element>\r\n" + 
    							"  </xs:schema>\r\n" + 
    							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
    							"    <NewDataSet xmlns=\"\">\r\n" + 
    							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
    							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
    							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
    							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
    							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
    							"        <DAINHD>0</DAINHD>\r\n" + 
    							"      </Table>\r\n" + 
    							"    </NewDataSet>\r\n" + 
    							"  </diffgr:diffgram>\r\n" + 
    							"</DataSet>";
    					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			}
        		case "PC10II0000207":
    				fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
							"        <DAINHD>0</DAINHD>\r\n" + 
							"      </Table>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
        			
        		case "PC10II0000200":
        		case "PC10II0000300":
				case "PC10II0000000":
				case "PC10II0000001":
				case "PC10II0000002":
				case "PC10II0000003":
				case "PC10II0000004":
				case "PC10II0000703":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"  <diffgr:diffgram xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\">\r\n" + 
							"    <NewDataSet xmlns=\"\">\r\n" + 
							"      <Table diffgr:id=\"Table1\" msdata:rowOrder=\"0\">\r\n" + 
							"        <MA_KHANG>"+requestObj.getMa_khang()+"</MA_KHANG>\r\n" + 
							"        <MA_HD>"+requestObj.getId_hdon()+"</MA_HD>\r\n" + 
							"        <SOTIEN>"+requestObj.getSo_tien()+"</SOTIEN>\r\n" + 
							"        <NGAYNGANHANG>2023-08-07T00:00:00+07:00</NGAYNGANHANG>\r\n" + 
							"        <DAINHD>0</DAINHD>\r\n" + 
							"      </Table>\r\n" + 
							"    </NewDataSet>\r\n" + 
							"  </diffgr:diffgram>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000301":
				case "PC10II0000702":
				case "PC10II0000704":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"</DataSet>";
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				case "PC10II0000705":
					fakeXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n" + 
							"<DataSet xmlns=\"http://tempuri.org/\">\r\n" + 
							"  <xs:schema id=\"NewDataSet\" xmlns=\"\" xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\">\r\n" + 
							"    <xs:element name=\"NewDataSet\" msdata:IsDataSet=\"true\" msdata:UseCurrentLocale=\"true\">\r\n" + 
							"      <xs:complexType>\r\n" + 
							"        <xs:choice minOccurs=\"0\" maxOccurs=\"unbounded\">\r\n" + 
							"          <xs:element name=\"Table\">\r\n" + 
							"            <xs:complexType>\r\n" + 
							"              <xs:sequence>\r\n" + 
							"                <xs:element name=\"MA_KHANG\" type=\"xs:string\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"MA_HD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"SOTIEN\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"NGAYNGANHANG\" type=\"xs:dateTime\" minOccurs=\"0\" />\r\n" + 
							"                <xs:element name=\"DAINHD\" type=\"xs:decimal\" minOccurs=\"0\" />\r\n" + 
							"              </xs:sequence>\r\n" + 
							"            </xs:complexType>\r\n" + 
							"          </xs:element>\r\n" + 
							"        </xs:choice>\r\n" + 
							"      </xs:complexType>\r\n" + 
							"    </xs:element>\r\n" + 
							"  </xs:schema>\r\n" + 
							"</DataSet>";
					responseStatusCode = 400;
					return new ResponseWrapper<>(responseHeaders, responseStatusCode, fakeXml);
				default:
					break;
				}
        	}
        }
        
		ResponseWrapper<String> response = requestExtend1(HttpMethod.POST, headers, requestClass, requestEntity, String.class, url, enableLog);
		
		return response;
	}
	
	/**
	 * Parse xml string sang Document
	 * @param xmlString
	 * @return
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws IOException
	 */
	public Document parseXmlFromString(String xmlString)
			throws ParserConfigurationException, SAXException, IOException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		InputStream inputStream = new ByteArrayInputStream(xmlString.getBytes());
		Document document = builder.parse(inputStream);
		return document;
	}
	
	@Deprecated
	public DataSet parseXmlToObject1(String xml) throws JAXBException {
		JAXBContext jaxbContext = JAXBContext.newInstance(DataSet.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        StringReader reader = new StringReader(xml);
        return (DataSet) unmarshaller.unmarshal(reader);
	}
	
	/**
	 * Parse xml String thành Object
	 * @param xml
	 * @param context
	 * @return
	 * @throws JAXBException
	 */
	public DataSet parseXmlToObject2(String xml, String context) throws JAXBException {
		DataSet dataSet = null;
		try {
			dataSet = new DataSet();
            // Parse chuỗi XML thành Document
            Document document = parseXmlFromString(xml);
            
            if(context.endsWith("bankrequest")) {
            	// Trích xuất thông tin Khachhang
                List<Khachhang> listKhachHang = new ArrayList();
	            NodeList khachhangList = document.getElementsByTagName("Khachhang");
	            for (int i = 0; i < khachhangList.getLength(); i++) {
	                Element khachhangElement = (Element) khachhangList.item(i);
	                String MAKH 		= khachhangElement.getElementsByTagName("MAKH").item(0).getTextContent();
	                String TENKH 		= khachhangElement.getElementsByTagName("TENKH").item(0).getTextContent();
	                String DIACHIKH 	= khachhangElement.getElementsByTagName("DIACHIKH").item(0).getTextContent();
	                String MADL 		= khachhangElement.getElementsByTagName("MADL").item(0).getTextContent();
	                String MASOTHUEKH 	= khachhangElement.getElementsByTagName("MASOTHUEKH").item(0).getTextContent();
	                String PHIEN 		= khachhangElement.getElementsByTagName("PHIEN").item(0).getTextContent();
	                String SOGHICSCMIS 	= khachhangElement.getElementsByTagName("SOGHICSCMIS").item(0).getTextContent();
	                String DANHSO 		= khachhangElement.getElementsByTagName("DANHSO").item(0).getTextContent();
	                String SOCONGTO 	= khachhangElement.getElementsByTagName("SOCONGTO").item(0).getTextContent();
	                String NGANHNGHE 	= khachhangElement.getElementsByTagName("NGANHNGHE").item(0).getTextContent();
	                String DIENTHOAI 	= khachhangElement.getElementsByTagName("DIENTHOAI").item(0).getTextContent();
	                
	                Khachhang khachhang = new Khachhang();
	                khachhang.setTENKH(TENKH);
	                khachhang.setDIACHIKH(DIACHIKH);
	                khachhang.setMAKH(MAKH);
	                khachhang.setMADL(MADL);
	                khachhang.setMASOTHUEKH(MASOTHUEKH);
	                khachhang.setPHIEN(PHIEN);
	                khachhang.setSOGHICSCMIS(SOGHICSCMIS);
	                khachhang.setDANHSO(DANHSO);
	                khachhang.setSOCONGTO(SOCONGTO);
	                khachhang.setNGANHNGHE(NGANHNGHE);
	                khachhang.setDIENTHOAI(DIENTHOAI);
	                listKhachHang.add(khachhang);
	            }
            
	            // Trích xuất HoaDon.
	            List<HoaDon> listHoaDon = new ArrayList();
	            NodeList hoaDonList = document.getElementsByTagName("HoaDon");
	            for (int i = 0; i < hoaDonList.getLength(); i++) {
	            	Element hoaDonElement = (Element) hoaDonList.item(i);
	            	String MAHD = hoaDonElement.getElementsByTagName("MAHD").item(0).getTextContent();
	            	String SOTIEN = hoaDonElement.getElementsByTagName("SOTIEN").item(0).getTextContent();
	            	String MOTA = hoaDonElement.getElementsByTagName("MOTA").item(0).getTextContent();
	            	String TUNGAY = hoaDonElement.getElementsByTagName("TUNGAY").getLength() > 0 ? hoaDonElement.getElementsByTagName("TUNGAY").item(0).getTextContent() : "";
	            	String DENNGAY = hoaDonElement.getElementsByTagName("DENNGAY").getLength() > 0 ? hoaDonElement.getElementsByTagName("DENNGAY").item(0).getTextContent() : "";
	            	String GIABIEU = hoaDonElement.getElementsByTagName("GIABIEU").item(0).getTextContent();
	            	String HOADONID = hoaDonElement.getElementsByTagName("HOADONID").item(0).getTextContent();
	            	String SOHO = hoaDonElement.getElementsByTagName("SOHO").getLength() > 0 ? hoaDonElement.getElementsByTagName("SOHO").item(0).getTextContent() : "";
	            	String LOAI_HDON = hoaDonElement.getElementsByTagName("LOAI_HDON").item(0).getTextContent();
	            	
	            	HoaDon hoaDon = new HoaDon();
	            	hoaDon.setMAHD(MAHD);
	            	hoaDon.setMOTA(MOTA);
	            	hoaDon.setSOTIEN(SOTIEN);
	            	hoaDon.setTUNGAY(TUNGAY);
	            	hoaDon.setDENNGAY(DENNGAY);
	            	hoaDon.setGIABIEU(GIABIEU);
	            	hoaDon.setHOADONID(HOADONID);
	            	hoaDon.setSOHO(SOHO);
	            	hoaDon.setLOAI_HDON(LOAI_HDON);
	            	
	            	listHoaDon.add(hoaDon);
	            }
	            
	            // Trích xuất DichVuKhac.
	            List<DichVuKhac> listDichVuKhac = new ArrayList();
	            NodeList dichVuKhacList = document.getElementsByTagName("DichVuKhac");
	            for (int i = 0; i < dichVuKhacList.getLength(); i++) {
	            	Element dichVuKhacElement = (Element) dichVuKhacList.item(i);
	            	String MADL = dichVuKhacElement.getElementsByTagName("MADL").item(0).getTextContent();
	            	String HOADONID = dichVuKhacElement.getElementsByTagName("HOADONID").item(0).getTextContent();
	            	String LOAI_HDON = dichVuKhacElement.getElementsByTagName("LOAI_HDON").item(0).getTextContent();
	            	String TEN_LOAI_HDON = dichVuKhacElement.getElementsByTagName("TEN_LOAI_HDON").item(0).getTextContent();
	            	String NGAY_PSINH = dichVuKhacElement.getElementsByTagName("NGAY_PSINH").item(0).getTextContent();
	            	String SO_TIEN = dichVuKhacElement.getElementsByTagName("SO_TIEN").item(0).getTextContent();
	            	
	            	DichVuKhac dichVuKhac = new DichVuKhac();
	            	dichVuKhac.setMADL(MADL);
	            	dichVuKhac.setHOADONID(HOADONID);
	            	dichVuKhac.setLOAI_HDON(LOAI_HDON);
	            	dichVuKhac.setLOAI_HDON(TEN_LOAI_HDON);
	            	dichVuKhac.setTEN_LOAI_HDON(TEN_LOAI_HDON);
	            	dichVuKhac.setNGAY_PSINH(NGAY_PSINH);
	            	dichVuKhac.setSO_TIEN(SO_TIEN);
	            	
	            	listDichVuKhac.add(dichVuKhac);
	            }
	            
	            dataSet.setKhachhangs(listKhachHang);
	            dataSet.setHoaDons(listHoaDon);
	            dataSet.setDichVuKhacs(listDichVuKhac);
            }
            
            // Trích xuất trạng thái thanh toán/trạng thái hủy thanh toán
            if(context.endsWith("bankconfirm") || context.contains("bankcancel")) {
                String anyTypeStatus = null;
                NodeList anyTypeNodes = document.getElementsByTagName("anyType");
                if (anyTypeNodes.getLength() > 0) {
                    Node anyTypeNode = anyTypeNodes.item(0);
                    if (anyTypeNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element anyTypeElement = (Element) anyTypeNode;
                        anyTypeStatus = anyTypeElement.getTextContent();
                    }
                }
                
                dataSet.setAnyTypeStatus(anyTypeStatus);
            }
            
            if(context.endsWith("bankcheckconfirm") || context.endsWith("bankcheckconfirm_new")) {
            	List<Khachhang> listKhachHang = new ArrayList();
            	List<HoaDon> listHoaDon = new ArrayList();
            	NodeList tableList = document.getElementsByTagName("Table");
            	for (int i = 0; i < tableList.getLength(); i++) {
	            	Element tableElement = (Element) tableList.item(i);
	            	String MA_KHANG = tableElement.getElementsByTagName("MA_KHANG").item(0).getTextContent();
	            	String MA_HD = tableElement.getElementsByTagName("MA_HD").item(0).getTextContent();
	            	String SOTIEN = tableElement.getElementsByTagName("SOTIEN").item(0).getTextContent();
	            	
	            	Khachhang khachhang = new Khachhang();
	            	khachhang.setMAKH(MA_KHANG);
	            	listKhachHang.add(khachhang);
	            	
	            	HoaDon hoadon = new HoaDon();
	            	hoadon.setMAHD(MA_HD);
	            	hoadon.setSOTIEN(SOTIEN);
	            	listHoaDon.add(hoadon);
            	}
            	dataSet.setKhachhangs(listKhachHang);
	            dataSet.setHoaDons(listHoaDon);
            }
            
            if(context.endsWith("bankrequest_tiendatcoc")) {
            	Guarantee guarantee = new Guarantee();
	            NodeList kiemTraTienDatCocList = document.getElementsByTagName("KIEMTRA_TIEN_DATCOC");
	            int TIEN_BLANH = 0;
	            for (int i = 0; i < kiemTraTienDatCocList.getLength(); i++) {
	            	Element kiemTraTienDatCocElement = (Element) kiemTraTienDatCocList.item(i);
	            	TIEN_BLANH += Integer.parseInt(kiemTraTienDatCocElement.getElementsByTagName("TIEN_BLANH").item(0).getTextContent());
	            }
	            
	            NodeList table1List = document.getElementsByTagName("Table1");
	            int TONG_THU = 0;
	            for (int i = 0; i < table1List.getLength(); i++) {
	            	Element table1Element = (Element) kiemTraTienDatCocList.item(i);
	            	TONG_THU += Integer.parseInt(table1Element.getElementsByTagName("TONG_THU").item(0).getTextContent());
	            }
	            
	            guarantee.setTIEN_BLANH(TIEN_BLANH);
	            guarantee.setTONG_THU(TONG_THU);
	            
	            dataSet.setGuarantee(guarantee);
            }
            
        } catch (Exception e) {
        	log.error(e.getMessage(), e);
            return null;
        }
		
		return dataSet;
    }
	
	@Override
	public ClientHttpRequestFactory clientHttpRequestFactory() {
        HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory();
        clientHttpRequestFactory.setConnectionRequestTimeout(60000);
        clientHttpRequestFactory.setReadTimeout(60000);
        clientHttpRequestFactory.setConnectTimeout(60000);
        return clientHttpRequestFactory;
    }
}
