package vn.paytech.provider.gateway.provider.evn;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import vn.paytech.provider.gateway.channel.EvncpcChannel;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.config.ResponseWrapper;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evncpc.DataSet;
import vn.paytech.provider.gateway.io.evncpc.HoaDon;
import vn.paytech.provider.gateway.io.evncpc.Khachhang;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceDetailConfigVO;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
public class EvncpcProvider extends CoreProvider {
	@Autowired
	EvncpcChannel evncpcChannel;
	
	static Logger log = LoggerFactory.getLogger(EvncpcProvider.class.getName());
	
	String transactionCode;
	
	private List<InvoiceDetailConfigVO> invoiceDetailConfig = new ArrayList<InvoiceDetailConfigVO>();
	
	@PostConstruct
	private void init() throws ServiceException {
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("BILLID", "Mã hóa đơn", "HOADONID"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("CURRENCY", "Số tiền", "SOTIEN"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("KYTT", "Kỳ thanh toán", "KYTT"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MaLoaiHD", "Loại hóa đơn", "LOAI_HDON"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("TENKH", "Tên khách hàng", "TENKH"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DCKH", "Địa chỉ khách hàng", "DIACHIKH"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MADL", "Mã điện lực", "MADL"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("PHIEN", "Phiên", "PHIEN"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("SOGHICS", "Số ghi chỉ số", "SOGHICSCMIS"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DANHSO", "Danh số", "DANHSO"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("SOCONGTO", "Số công tơ", "SOCONGTO"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("PHONE", "SĐT", "DIENTHOAI"));
	}

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		String idHoaDon = invoice.getBillId();
		if (Utils.isEmpty(transactionCode) && Utils.isNotEmpty(idHoaDon)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			invoice.setRefId(transactionCode);
			log.info("transactionCode: " + transactionCode);
		}

//		EvncpcChannel evncpcChannel = (EvncpcChannel) coreChannelFactory.createCoreChannel("EVNCPC");
		ResponseWrapper<String> response = evncpcChannel.getBill(order.getCustomerId(), order.getChannel());
		
		DataSet dataSet = null;
		if(response.getStatusCode() == 200) {
			dataSet = evncpcChannel.parseXmlToObject2(response.getBody());
		} else {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN CPC thông báo lỗi: " + response.getBody());
		}
		
		/**
		 * Validate
		 */
		if(dataSet == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Không lấy được dữ liệu từ EVN CPC");
		}
		
		List<Khachhang> khachHangs = dataSet.getKhachhangs();
		
		if(khachHangs == null || khachHangs.size() < 1) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không lấy được thông tin khách hàng");
		}
		
		if(khachHangs.size() > 1) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Thông tin khách hàng trả về không đồng nhất, cần kiểm tra lại với EVN CPC");
		}
		
		for(Khachhang khachHang: khachHangs) {
			if(!khachHang.getMAKH().equals(order.getCustomerId())) {
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Mã khách hàng không khớp, vui lòng kiểm tra lại");
			}
		}
		
		long totalAmount = 0L;
		
		String payerName = khachHangs.get(0).getTENKH();
		String payerAddress = khachHangs.get(0).getDIACHIKH();
		order.setPayerName(payerName);
		order.setPayerAddress(payerAddress);
		invoice.setPayerName(payerName);
		invoice.setPayerAddress(payerAddress);
		
		
		List<HoaDon> hoaDons = dataSet.getHoaDons();
		if(hoaDons == null || hoaDons.size() < 1) {
			throw new RestException(MerchantCode.INVOICE_PAID, order);
		}
		
		/**
		 * Cập nhật dữ liệu hóa đơn 
		 */
		HoaDon hoaDonXaNhat 	= hoaDons.get(hoaDons.size() - 1);
		String MAHD_XaNhat 		= hoaDonXaNhat.getMAHD();
		String Nam_XaNhat 		= MAHD_XaNhat.substring(0, 2);
        String Thang_XaNhat 	= MAHD_XaNhat.substring(2, 4);
        String Ky_XaNhat 		= MAHD_XaNhat.substring(4);
		
		for(HoaDon hoaDon: hoaDons) {
			Calendar calendar = Calendar.getInstance();
			String namCalendar = String.valueOf(calendar.get(Calendar.YEAR));
			String MAHD 	= hoaDon.getMAHD();
			String Nam 		= MAHD.substring(0, 2);
	        String Thang 	= MAHD.substring(2, 4);
	        String Ky 		= MAHD.substring(4);
			
	        List<VO> lstVO = new ArrayList<VO>();
			if(order.isKyXaNhat()) {
				if (Thang.equals(Thang_XaNhat) && Nam.equals(Nam)) {
					if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(hoaDon.getHOADONID()))) {
						totalAmount += Long.parseLong(hoaDon.getSOTIEN());
						for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
							String type = item.getType();
							String key = item.getKey();
							String data = null;
							
							switch (type) {
							case "KYTT":
								data = Thang + "/" + namCalendar;
								break;
							case "PHONE":
								data = khachHangs.get(0).getDIENTHOAI();
								break;
							case "MADL":
								data = khachHangs.get(0).getMADL();
								break;
							case "PHIEN":
								data = khachHangs.get(0).getPHIEN();
								break;
							default:
								try {
									Field fieldBill = hoaDon.getClass().getDeclaredField(item.getMapKey());
									fieldBill.setAccessible(true);
								    data = (String) fieldBill.get(hoaDon);
								} catch (Exception e) {
//									log.warn(e.getMessage(), e);
									continue;
								}
								break;
							}
							
							VO detail = new VO(key, data, type);
							if(Utils.isNotEmpty(data))
								lstVO.add(detail);
						}
					
						invoiceDetail.add(lstVO);
					}
				}
			} else {
				if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(hoaDon.getHOADONID()))) {
					totalAmount += Long.parseLong(hoaDon.getSOTIEN());
					for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
						String type = item.getType();
						String key = item.getKey();
						String data = null;
						switch (type) {
						case "KYTT":
							data = Thang + "/" + namCalendar;
							break;
						case "PHONE":
							data = khachHangs.get(0).getDIENTHOAI();
							break;
						case "MADL":
							data = khachHangs.get(0).getMADL();
							break;
						case "PHIEN":
							data = khachHangs.get(0).getPHIEN();
							break;
						default:
							try {
								Field fieldBill = hoaDon.getClass().getDeclaredField(item.getMapKey());
								fieldBill.setAccessible(true);
							    data = (String) fieldBill.get(hoaDon);
							} catch (Exception e) {
//								log.warn(e.getMessage(), e);
								continue;
							}
							break;
						}
						
						
						VO detail = new VO(key, data, type);
						if(Utils.isNotEmpty(data))
							lstVO.add(detail);
					}
				
					invoiceDetail.add(lstVO);
				}
			}
		}
		
		invoice.setAmount(totalAmount);
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {		
		String hoadon_id = invoice.getBillId();
		
		String ma_khang = order.getCustomerId();
		
		String dainhd = "1";
		
		String kieuthu = "COUNTER";
		
		String macn = order.getChannel();
		
		String magiaodich = invoice.getId();
		
		String ngaygio = DateUtils.formatDate(new Date(), JConstants.MMddyyyy_hhmmss_a);
		
		String sotien = String.valueOf(invoice.getAmount());
		
		transactionCode = invoice.getRefId();
		if (Utils.isEmpty(transactionCode)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + hoadon_id;
		}
		
		invoice.setRefId(transactionCode);
		invoice.setRequestIdApprove(transactionCode);
		
		ResponseWrapper<String> response = evncpcChannel.payBill(dainhd, hoadon_id, kieuthu, ma_khang, macn, magiaodich, ngaygio, sotien);
		
		DataSet dataSet = null;
		if(response.getStatusCode() == 200) {
			dataSet = evncpcChannel.parseXmlToObject2(response.getBody());
		} else {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN CPC thông báo lỗi: " + response.getBody());
		}
		
		
		log.info("dataSet: {}", mapper.writeValueAsString(dataSet));
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		
	}
	
	public static DataSet parseXmlToObject(String xml) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(DataSet.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        StringReader reader = new StringReader(xml);
        return (DataSet) unmarshaller.unmarshal(reader);
    }
}
