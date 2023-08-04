package vn.paytech.provider.gateway.channel;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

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
import vn.paytech.provider.gateway.io.evncpc.BankCancelRequest;
import vn.paytech.provider.gateway.io.evncpc.BankConfirmRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequest;
import vn.paytech.provider.gateway.io.evncpc.BankRequestHoaDon;
import vn.paytech.provider.gateway.io.evncpc.BaseRequest;
import vn.paytech.provider.gateway.io.evncpc.DataSet;
import vn.paytech.provider.gateway.io.evncpc.DichVuKhac;
import vn.paytech.provider.gateway.io.evncpc.HoaDon;
import vn.paytech.provider.gateway.io.evncpc.Khachhang;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EvncpcChannel extends CoreChannel {
	@Value("${evncpc.url}")
	String baseUrl;
	
	@Value("${evncpc.bankid}")
	int bankid;
	
	@Value("${evncpc.pass_conn}")
	String pass_conn;
	
	public ResponseWrapper<String> getBill(String customerId, String channel) throws JsonProcessingException, JAXBException {
		BankRequest bankRequest = new BankRequest();
		bankRequest.setBankid(bankid);
		bankRequest.setMa_khang(customerId);
		bankRequest.setMadiemthu(channel);
		bankRequest.setPass_conn(pass_conn);
		
		String url = baseUrl + "/bankrequest";
		
		ResponseWrapper<String> response = processRequest(url, bankRequest, true);
		
		return response;
	}
	
	public ResponseWrapper<String> payBill(String dainhd, String hoadon_id, String kieuthu, String ma_khang, String macn, String magiaodich, String ngaygio, String sotien) throws JsonProcessingException, JAXBException {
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
		
		String url = baseUrl + "/bankconfirm";
		
		ResponseWrapper<String> response = processRequest(url, bankConfirm, true);
		
//		DataSet dataSet = parseXmlToObject2(xmlResponse);
		
		return response;
	}
	
	public ResponseWrapper<String> inquiry(String hoadon_id, String ma_dviqly) throws JsonProcessingException, JAXBException {
		BankRequestHoaDon bankRequestHoaDon = new BankRequestHoaDon();
		bankRequestHoaDon.setBankid(bankid);
		bankRequestHoaDon.setPass_conn(pass_conn);
		
		bankRequestHoaDon.setHoadon_id(hoadon_id);
		bankRequestHoaDon.setMa_dviqly(ma_dviqly);
		
		String url = baseUrl + "/bankrequesthoadon";
		
		ResponseWrapper<String> response = processRequest(url, bankRequestHoaDon, true);
		
		return response;
	}
	
	public ResponseWrapper<String> cancel(String ma_khang, String hoadon_id, String sotien, String magiaodich, String mahuygiaodich) throws JsonProcessingException, JAXBException {
		BankCancelRequest bankCancel = new BankCancelRequest();
		bankCancel.setBankid(bankid);
		bankCancel.setPass_conn(pass_conn);
		
		bankCancel.setMa_khang(ma_khang);
		bankCancel.setHoadon_id(hoadon_id);
		bankCancel.setSotien(sotien);
		bankCancel.setMagiaodich(magiaodich);
		bankCancel.setMahuygiaodich(mahuygiaodich);
		
		String url = baseUrl + "/bankcancel";
		
		ResponseWrapper<String> response = processRequest(url, bankCancel, true);
		
		return response;
	}
	
	private ResponseWrapper<String> processRequest(String url, BaseRequest obj, boolean enableLog) throws JsonProcessingException, JAXBException {
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        MultiValueMap<String, String> request = obj.convertToMultiValueMap();
        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        
		ResponseWrapper<String> response = requestExtend1(HttpMethod.POST, headers, BankConfirmRequest.class, requestEntity, String.class, url, enableLog);
		
		return response;
	}
	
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
	
	public DataSet parseXmlToObject2(String xml) throws JAXBException {
		DataSet dataSet = null;
		try {
			dataSet = new DataSet();
            // Parse chuỗi XML thành Document
            Document document = parseXmlFromString(xml);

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
            
            // Trích xuất trạng thái thanh toán/trạng thái hủy thanh toán
            String anyTypeStatus = null;
            NodeList anyTypeNodes = document.getElementsByTagName("anyType");
            if (anyTypeNodes.getLength() > 0) {
                Node anyTypeNode = anyTypeNodes.item(0);
                if (anyTypeNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element anyTypeElement = (Element) anyTypeNode;
                    anyTypeStatus = anyTypeElement.getTextContent();
                }
            }
            
            // Trích xuất ...
            
            dataSet.setKhachhangs(listKhachHang);
            dataSet.setHoaDons(listHoaDon);
            dataSet.setDichVuKhacs(listDichVuKhac);
            dataSet.setAnyTypeStatus(anyTypeStatus);
            
            
        } catch (Exception e) {
        	log.error(e.getMessage(), e);
            return null;
        }
		
		return dataSet;
    }
}
