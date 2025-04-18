package vn.paytech.provider.gateway.channel;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.config.ResponseWrapper;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evncpc.BankCheckConfirm;
import vn.paytech.provider.gateway.io.evncpc.BankConfirmDichVuRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequestHoaDon;
import vn.paytech.provider.gateway.io.evncpc.DataSet;
import vn.paytech.provider.gateway.io.evncpc.DichVuKhac;
import vn.paytech.provider.gateway.io.evncpc.Guarantee;
import vn.paytech.provider.gateway.io.evncpc.HoaDon;
import vn.paytech.provider.gateway.io.evncpc.Khachhang;
import vn.paytech.provider.gateway.io.evncpc.request.BankCancelRequest;
import vn.paytech.provider.gateway.io.evncpc.request.BankCheckConfirmRequest;
import vn.paytech.provider.gateway.io.evncpc.request.BankConfirmRequest;
import vn.paytech.provider.gateway.io.evncpc.request.BankRequestTienDatCoc;
import vn.paytech.provider.gateway.io.evncpc.request.GetTokenRequest;
import vn.paytech.provider.gateway.provider.evn.TestEvncpc;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EvncpcChannel extends CoreChannel {
	
	@Value("${evncpc.baseUrl}")
	String baseUrl;
	
	@Value("${evncpc.bankid}")
	String bankid;
	
	@Value("${evncpc.pass_conn}")
	String pass_conn;
	
	@Value("${evncpc.timeout}")
	int timeout;
	
	@Value("${evncpc.deploy}")
	int deploy;
	
	@Value("${evncpc.tokenExpire}")
	int tokenExpire;
	
	@Value("${evncpc.clientId}")
	String clientId;
	
	@Value("${evncpc.clientSecret}")
	String clientSecret;
	
	@Value("${evncpc.pLoaiKH}")
	String pLoaiKH;
	
	@Value("${evncpc.api.endpointLogin}")
	String endpointLogin;
	
	@Value("${evncpc.api.endpointBankrequest}")
	String endpointBankrequest;
	
	@Value("${evncpc.api.endpointBankconfirm}")
	String endpointBankconfirm;
	
	@Value("${evncpc.api.endpointBankcheckconfirm}")
	String endpointBankcheckconfirm;
	
	@Value("${evncpc.api.endpointBankcancel}")
	String endpointBankcancel;
	
	@Value("${evncpc.api.endpointGuarantee}")
	String endpointGuarantee;
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;

	
	public String getBankId() {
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
	public ResponseWrapper<String> bankrequest(String customerId, String channel, String context, String paymenCycle) throws JsonProcessingException, JAXBException {
		BankRequest bankRequest = new BankRequest();
		bankRequest.setPbankid(bankid);
		bankRequest.setMa_khang(customerId);
		bankRequest.setPloai_khang(pLoaiKH);
		
		String url = endpointBankrequest;
		
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
				.queryParam("pbankid", bankRequest.getPbankid())
				.queryParam("pma_khang", bankRequest.getMa_khang())
				.queryParam("ploai_khang", bankRequest.getPloai_khang());
		
		log.info(">> Execute Request BankCheck EVNCPC: [CustomerId: {}, URL: {} ]", customerId, builder.toUriString());
		
		ResponseWrapper<String> response = null;
		
		if (deploy == 1 ) {
			HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = 200;
    		String responseBody  = TestEvncpc.emulatorCpc(url, customerId, null, paymenCycle);
    		response =   new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
		}else {
			response =  processRequest(HttpMethod.GET, builder.toUriString(), bankRequest, true);
		}
		
		log.info(">> Execute Response BankCheck EVNCPC: [CustomerId: {}, Response: {} ]", customerId, response.getBody());
		
		return response;
	}
	
	/**
	 * Thực hiện thanh toán
	 * @param bankConfirmRequest
	 * @return
	 * @throws JsonProcessingException
	 * @throws JAXBException
	 */
	public ResponseWrapper<String> bankConfirm(BankConfirmRequest bankConfirmRequest, String context) throws JsonProcessingException, JAXBException {
		
		String url = endpointBankconfirm + "/" + context;
		
		log.info(">> Execute Request BankConfirm EVNCPC: [CustomerId: {}, URL: {} | {}]", bankConfirmRequest.getPma_khang(), url, mapper.writeValueAsString(bankConfirmRequest));
		
		ResponseWrapper<String> response = null;

		if (deploy == 1 ) {
			HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = TestEvncpc.emulatorStatusCpc(url, bankConfirmRequest.getPma_khang(), bankConfirmRequest.getPid_hdon());
    		String responseBody  = TestEvncpc.emulatorCpc(url, bankConfirmRequest.getPma_khang(), bankConfirmRequest.getPid_hdon(), null);
    		response =   new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
		}else {
			response =  processRequest(HttpMethod.POST, url, bankConfirmRequest, true);
		}
		
		log.info(">> Execute RESPONSE  BankConfirm EVNCPC: [CustomerId: {}, httpStatus: {} | {}]", bankConfirmRequest.getPma_khang(), response.getStatusCode(), response.getBody());
		
		return response;
	}
	
	public ResponseWrapper<String> bankConfirmDichVu(String ma_dviqly, String dainhd, String hoadon_id, String loai_hdon, String kieuthu, String ma_khang, String macn, String magiaodich, String ngaygio, String sotien, String context) throws JsonProcessingException, JAXBException {
		BankConfirmDichVuRequest bankConfirmDichVu = new BankConfirmDichVuRequest();
		bankConfirmDichVu.setPbankid(bankid);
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
		
		ResponseWrapper<String> response = processRequest(HttpMethod.POST, url, bankConfirmDichVu, true);
				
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
		bankRequestHoaDon.setPbankid(bankid);
		bankRequestHoaDon.setPass_conn(pass_conn);
		
		bankRequestHoaDon.setHoadon_id(hoadon_id);
		bankRequestHoaDon.setMa_dviqly(ma_dviqly);
		
		String url = baseUrl + "/bankrequesthoadon";
		
		ResponseWrapper<String> response = processRequest(HttpMethod.POST, url, bankRequestHoaDon, true);
		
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
		bankCheckConfirm.setPbankid(bankid);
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
		
		ResponseWrapper<String> response = processRequest(HttpMethod.POST, url, bankCheckConfirm, true);
		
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
	public ResponseWrapper<String> bankCheckConfirmNew(String ma_khang, String ma_gd, String ma_hd, String maDL, String context) throws JsonProcessingException, JAXBException {
		
		BankCheckConfirmRequest bankCheckConfirmRequest = BankCheckConfirmRequest.builder()
				.pma_dviqly(maDL)
				.pma_khang(ma_khang)
				.pid_hdon(ma_hd)
				.pma_gd(ma_gd)
				.pbankid(String.valueOf(bankid))
				.build();
		
		String url = endpointBankcheckconfirm;
		
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
				.queryParam("pma_dviqly", bankCheckConfirmRequest.getPma_dviqly())
				.queryParam("pma_khang", bankCheckConfirmRequest.getPma_khang())
				.queryParam("pid_hdon", bankCheckConfirmRequest.getPid_hdon())
				.queryParam("pma_gd", bankCheckConfirmRequest.getPma_gd())
				.queryParam("pbankid", bankCheckConfirmRequest.getPbankid());
		
		
		log.info(">> Execute Request BankCheckConfirm EVNCPC: [CustomerId: {},  Resquest: {} ]", ma_khang, builder.toUriString());
		
		ResponseWrapper<String> response = null;
		
		if (deploy == 1 ) {
			HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = 200;
    		String responseBody  = TestEvncpc.emulatorCpc(url, ma_khang, ma_hd, null);
    		response =   new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
		}else {
			response =  processRequest(HttpMethod.GET, builder.toUriString(), bankCheckConfirmRequest, true);
		}
		
		log.info(">> Execute Response BankCheckConfirm EVNCPC: [CustomerId: {}, Response: {} ]", ma_khang, response.getBody());
		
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
	public ResponseWrapper<String> bankCancel(BankCancelRequest bankCancelRequest, String context) throws JsonProcessingException, JAXBException {

		
		String url = endpointBankcancel;
		
		log.info(">> Execute Request BankCancel EVNCPC: [CustomerId: {}, URL: {}, Resquest: {} ]", bankCancelRequest.getPma_khang(), url, mapper.writeValueAsString(bankCancelRequest));
		
		ResponseWrapper<String> response = null;
		
		if (deploy == 1 ) {
			HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = TestEvncpc.emulatorStatusCpc(url, bankCancelRequest.getPma_khang(), bankCancelRequest.getPid_hdon());
    		String responseBody  = TestEvncpc.emulatorCpc(url, bankCancelRequest.getPma_khang(), bankCancelRequest.getPid_hdon(), null);
    		response =   new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
		}else {
			response =  processRequest(HttpMethod.POST, url, bankCancelRequest, true);
		}
		
		log.info(">> Execute Response BankCancel EVNCPC: [CustomerId: {}, Response: {} ]", bankCancelRequest.getPma_khang(), response.getBody());

		
		return response;
	}
	
	public ResponseWrapper<String> bankRequestTienDatCoc(String ma_dviqly, String context) throws JsonProcessingException, JAXBException {
		BankRequestTienDatCoc bankRequestTienDatCoc = BankRequestTienDatCoc.builder()
				.pbankid(String.valueOf(bankid))
				.pma_dviqly(ma_dviqly)
				.build();
		
		String url = endpointGuarantee;
		
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
				.queryParam("pma_dviqly", bankRequestTienDatCoc.getPma_dviqly())
				.queryParam("pbankid", bankRequestTienDatCoc.getPbankid());

		log.info(">> Execute Request TienDatCoc EVNCPC: [CustomerId: {}, Resquest: {} ]", ma_dviqly, url, builder.toUriString());
		
		ResponseWrapper<String> response = null;
		
		if (deploy == 1 ) {
			HttpHeaders responseHeaders = new HttpHeaders();
    		int responseStatusCode = 200;
    		String responseBody  = TestEvncpc.emulatorCpc(url, ma_dviqly, null, null);
    		response =   new ResponseWrapper<>(responseHeaders, responseStatusCode, responseBody);
		}else {
			response = processRequest(HttpMethod.GET, builder.toUriString(), bankRequestTienDatCoc, true);
		}
		
		log.info(">> Execute Response TienDatCoc EVNCPC: [CustomerId: {}, Response: {} ]", ma_dviqly, response.getBody());
		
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
	private ResponseWrapper<String> processRequest(HttpMethod httpMethod, String url, Object obj, boolean enableLog) throws JsonProcessingException, JAXBException {
		
		String token = this.getToken();
		
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Bearer " + token);
        
        // Tạo HttpEntity (nếu cần)
     	HttpEntity<?> entity = new HttpEntity<>(obj,headers);
  
		ResponseWrapper<String> response = requestExtendVer2(httpMethod, headers, entity, String.class, url, enableLog);
		
		if (response.getStatusCode() == Integer.valueOf(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code)) {
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
		}
		
		else if (response.getStatusCode() == 401) {
			redisTemplate.delete("ACCESS_TOKEN_EVNCPC");
			this.getToken();
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Merchant Unauthorized");
		}
		
		else if (response.getStatusCode() == 500) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + response.getStatusCode());
		}
		
		else if (response.getStatusCode() == 400) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi valid CPC. StatusCode: " + response.getStatusCode());
		}
		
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
                List<Khachhang> listKhachHang = new ArrayList<>();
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
	
	/**
	 * Set thời gian timeout cho API
	 */
	@Override
	public ClientHttpRequestFactory clientHttpRequestFactory() {
		int timeoutConnect = timeout * 1000; // Thời gian timeout (đơn vị: mili giây)
		
		//Test timeout
		//int timeoutConnect = 1;
		
	    RequestConfig config = RequestConfig.custom()
	            .setConnectTimeout(timeoutConnect)
	            .setConnectionRequestTimeout(timeoutConnect)
	            .setSocketTimeout(timeoutConnect)
	            .build();
	    CloseableHttpClient client = HttpClientBuilder
	            .create()
	            .setDefaultRequestConfig(config)
	            .build();
	    return new HttpComponentsClientHttpRequestFactory(client);
    }
	
	/**
	 * Lấy token cho API
	 * @throws JsonProcessingException 
	 */
	public String getToken() throws JsonProcessingException{
		//GetToken từ KEY = TOKEN_KEY_PVCB
		String token = redisTemplate.opsForValue().get("ACCESS_TOKEN_EVNCPC");
		
		if (token == null) {
			//Gọi API login để lấy token mới
			token = fetchToken();
		}
		return token;
	}
	
	/**
	 * Request Get Token bằng API
	 * @throws JsonProcessingException 
	 */
	public String fetchToken() throws JsonProcessingException{
		String url = endpointLogin;

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("client_id", clientId);
		headers.set("client_secret", clientSecret);

		GetTokenRequest getTokenRequest = GetTokenRequest.builder()
				.client_id("")
				.auth_key("")
				.build();
		
		
		
		log.info(">> Execute Request GetToken EVNCPC: [Url: {}, Request: {} ]", url, mapper.writeValueAsString(getTokenRequest));

		// Tạo HttpEntity
		HttpEntity<?> entity = new HttpEntity<>(getTokenRequest, headers);

		ResponseWrapper<String> responseEntity;
		try {
			responseEntity = requestExtendVer2(HttpMethod.POST, headers, entity, String.class, url, true);
			int statusCode = responseEntity.getStatusCode();
			
			log.info(">> Execute Request GetToken EVNCPC: [StatusCode: {}, Response: {} ]", statusCode, responseEntity.getBody());
			
			if (statusCode == 200) {
				// Đọc nội dung phản hồi
				String jsonResponse = responseEntity.getBody();

				// Trích xuất token từ phản hồi JSON
				String token = jsonResponse;

				// Set token vào redis
				redisTemplate.opsForValue().set("ACCESS_TOKEN_EVNCPC", token, tokenExpire, TimeUnit.MINUTES);

				// Trả về token
				return token;
			} else {
				System.err.println("Error occurred. Status code: " + statusCode);
			}
			return null;
		} catch (JsonProcessingException e) {
			e.printStackTrace();
			return null;
		}

	}

}
