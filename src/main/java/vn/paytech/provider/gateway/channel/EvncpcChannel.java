package vn.paytech.provider.gateway.channel;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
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
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import xmlparser.XmlParser;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.config.LoggingInterceptor;
import vn.paytech.provider.gateway.io.evncpc.BankRequest;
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
	
	public DataSet getBill(String customerId, String channel) throws JsonProcessingException, JAXBException {
		BankRequest bankRequest = new BankRequest();
		bankRequest.setBankid(bankid);
		bankRequest.setMa_khang(customerId);
		bankRequest.setMadiemthu(channel);
		bankRequest.setPass_conn(pass_conn);
		
		String url = baseUrl + "/bankrequest";
		
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        MultiValueMap<String, String> request = bankRequest.convertToMultiValueMap();
        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<MultiValueMap<String, String>>(request, headers);
        
		String xmlResponse = request(HttpMethod.POST, headers, BankRequest.class, requestEntity, String.class, url, true);
		
		DataSet dataSet = parseXmlToObject2(xmlResponse);
		
		return dataSet;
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

            // Trích xuất thông tin từ Document
            List<Khachhang> listKhachHang = new ArrayList();
            NodeList khachhangList = document.getElementsByTagName("Khachhang");
            for (int i = 0; i < khachhangList.getLength(); i++) {
                Element khachhangElement = (Element) khachhangList.item(i);
                String MAKH = khachhangElement.getElementsByTagName("MAKH").item(0).getTextContent();
                String TENKH = khachhangElement.getElementsByTagName("TENKH").item(0).getTextContent();
                String DIACHIKH = khachhangElement.getElementsByTagName("DIACHIKH").item(0).getTextContent();
                
                Khachhang khachhang = new Khachhang();
                khachhang.setTENKH(TENKH);
                khachhang.setDIACHIKH(DIACHIKH);
                khachhang.setMAKH(MAKH);
                listKhachHang.add(khachhang);
                
                // Trích xuất các thông tin khác cần thiết tại đây
                System.out.println("Khachhang " + (i + 1) + ":");
                System.out.println("MAKH: " + MAKH);
                System.out.println("TENKH: " + TENKH);
                System.out.println("DIACHIKH: " + DIACHIKH);
                System.out.println("-------------------------");
            }

            // Tương tự, bạn có thể trích xuất thông tin từ các phần tử khác như HoaDon và DichVuKhac.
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
            	dichVuKhac.setLOAI_HDON(TEN_LOAI_HDON);
            	dichVuKhac.setTEN_LOAI_HDON(TEN_LOAI_HDON);
            	dichVuKhac.setNGAY_PSINH(NGAY_PSINH);
            	dichVuKhac.setSO_TIEN(SO_TIEN);
            	
            	listDichVuKhac.add(dichVuKhac);
            }
            
            dataSet.setKhachhangs(listKhachHang);
            dataSet.setHoaDons(listHoaDon);
            dataSet.setDichVuKhacs(listDichVuKhac);
            
            
        } catch (Exception e) {
        	log.error(e.getMessage(), e);
            return null;
        }
		
		return dataSet;
    }
}
