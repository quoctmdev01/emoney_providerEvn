package vn.paytech.provider.gateway.provider.evn;

import java.io.IOException;
import java.io.StringReader;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;
import javax.xml.rpc.holders.StringHolder;
import javax.xml.soap.Node;

import org.apache.axis.message.MessageElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpServerErrorException;
import org.tempuri.BankCheckConfirmResponseBankCheckConfirmResult;
import org.tempuri.BankRequestResponseBankRequestResult;
import org.tempuri.PaytechServiceLocator;
import org.tempuri.PaytechServiceSoap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.InvoiceDetailConfig;
import vn.paytech.provider.gateway.exception.InvoiceProcessingException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

//@Component
//@Scope("prototype")
public class EvnhcmProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnhcmProvider.class.getName());

	@Value("${evnhcm.token}")
	private String token;

	@Value("${evnhcm.diemthu}")
	private String diemthu;

	@Value("${evnhcm.bankid}")
	private int bankid;

	@Value("${evnhcm.baseUrl}")
	private String baseUrl;

	private PaytechServiceSoap soaphcm;

	String MaKh = "";
	String customerId = "";

	private List<Map<String, Object>> evnData = new ArrayList<Map<String, Object>>();

	@PostConstruct
	private void connectEVNHCMService() throws ServiceException {
		PaytechServiceLocator connectToEVNHCMService = new PaytechServiceLocator();
		connectToEVNHCMService.setPaytechServiceSoapEndpointAddress(baseUrl);
		soaphcm = connectToEVNHCMService.getPaytechServiceSoap();
	}

	@Override
	public void authorize() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		customerId = order.getCustomerId();
		this.loadData();
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
		// log.debug(mapper.writeValueAsString(evnData));
	}

	@Override
	public void approve() throws Exception {
		customerId = order.getCustomerId();
		try {
//			this.loadData();
			String billID = invoice.getBillId();

			log.info("order.getBillData size: " + order.getBillData().size());
			log.info("invoiceDetail size: " + invoiceDetail.size());

//			if(invoiceDetail.size() != order.getBillData().size()) {
//				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
//			}

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(new Date());
			calendar.add(Calendar.HOUR_OF_DAY, 7);
			log.info("EVN HCM approve() begin:" + "customerId:=" + customerId + "; " + "billID:=" + billID
					+ "; amount:= " + invoice.getAmount());

			int result = 99;

			if (Utils.isProduct(env)) {
				result = soaphcm.bankConfirm(customerId, billID, invoice.getAmount(), calendar, invoice.getId(),
						invoice.getId(), diemthu, 28, new StringHolder(""), bankid, token);
			} else {
				switch (customerId) {
				case "PE15000250254":
					result = 0;
					break;
				case "PE15000250266":
					result = 1;
					break;
				case "PE15000250228":
					result = 2;
					break;
				case "PE15000250218":
					result = 3;
					break;
				case "PE15000172472": // case timeout exception
					throw new RemoteException("timeout");

				case "PE07000188471": // case trả mã không xác định
				default:
					break;
				}
			}

			invoice.setResponseDate(new Date());
			invoice.setResponseData(String.valueOf(result));

			switch (result) {
			case 0:
				changeStatus(TransactionStatus.APPROVED);
				log.info("EVN HCM approve() end:" + "customerId:=" + customerId + "; " + "billID:=" + billID);
				break;

			case 1:
				changeStatus(TransactionStatus.FAILED);
				throw new ProviderFailedResultException(i18n.msg("merchant_error"));

			case 2:
			case 3:
				changeStatus(TransactionStatus.PENDING);
				throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code,
						i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));

			default:
				changeStatus(TransactionStatus.PENDING);
				throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code,
						i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
			}
		} catch (RestException e) {
			log.info(e.getMessage(), e);
			throw e;
		} catch (RemoteException ex) {
			log.info(ex.getMessage(), ex);
			changeStatus(TransactionStatus.PENDING);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code,
					"Lỗi nhà cung cấp: " + ex.getMessage());
		} catch (Exception ex) {
			log.info("EVN HCM approve() Exception " + customerId + ": " + ex.getMessage(), ex);
			throw new Exception();
		}
	}

	@Override
	public void cancel() throws RemoteException {
		int result = soaphcm.bankCancel(invoice.getCustomerId(), invoice.getBillId(), invoice.getAmount(),
				invoice.getId(), bankid, token);
		if (result != 0)
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Lỗi nhà cung cấp trả kết quả hủy giao dịch thất bại. Mã lỗi: " + result);

		changeStatus(TransactionStatus.REFUNDED);
	}

	private MessageElement parseXml(String xmlString) {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document;
			document = builder.parse(new InputSource(new StringReader(xmlString)));
			Element root = document.getDocumentElement();

			MessageElement messageElement = new MessageElement(root);

			return messageElement;
		} catch (SAXException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ParserConfigurationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	private void loadData() throws RemoteException, JsonProcessingException {
		log.info("loading Data " + customerId);
//		evnData.clear();
		evnData = new ArrayList<Map<String, Object>>();
		if (customerId.length() != 13) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code,
					i18n.msg("evnhcm_customer_must_equal_to_13_characters"));
		}

		if (!customerId.startsWith("PE")) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code,
					i18n.msg("evnhcm_customer_invalid_format"));
		}

		long amount = 0;
		BankRequestResponseBankRequestResult response = null;
		MessageElement me = null;
		if (Utils.isProduct(env) || customerId.equals("PE12000255864")) {
			response = soaphcm.bankRequest(customerId, diemthu, bankid, token);
			log.info("response soaphcm: " + mapper.writeValueAsString(response));
			me = response.get_any()[1];
		} else {
			me = parseXml(
					"<diffgr:diffgram xmlns:diffgr=\"urn:schemas-microsoft-com:xml-diffgram-v1\"><NewDataSet><KhachHang diffgr:id=\"KhachHang1\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" msdata:rowOrder=\"0\"><MaKh>"+customerId+"</MaKh><TenKH>NGUYEN THI BACH HUE</TenKH><DiaChiKH>F7/19B AP 6 Xa Le Minh Xuan, Huyen Binh Chanh</DiaChiKH><MaDL>K</MaDL><MaSoThueKH xml:space=\"preserve\"/><Phien>19</Phien><LoTrinh>135200</LoTrinh><SoGhiCSCMis>19KA115-A</SoGhiCSCMis><DanhSo>J29FK442D</DanhSo><SoCongTo>2124106493</SoCongTo><NganhNghe>4401</NganhNghe><DienThoai>0902188273</DienThoai><SoHo>17.25</SoHo><TyLeGia>100%SHBT</TyLeGia><TenKH_UTF>NGUYỄN THỊ BẠCH HUỆ</TenKH_UTF><DiaChiKH_UTF>F7/19B ẤP 6 Xã Lê Minh Xuân, Huyện Bình Chánh</DiaChiKH_UTF></KhachHang><HoaDon diffgr:id=\"HoaDon1\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" msdata:rowOrder=\"0\"><LoaiHD>2</LoaiHD><MaLoaiHD>CD</MaLoaiHD><TenLoaiHD>Chi phí cắt điện</TenLoaiHD><MaHD>230312</MaHD><Nam>2023</Nam><Thang>2</Thang><Dot>1</Dot><MoTa>03/23(1): 107800;</MoTa><GiaBieu>0</GiaBieu><HoaDonID>230312</HoaDonID><SoHo>0</SoHo><DNTT>0</DNTT><TienDien>98000</TienDien><TienThue>9800</TienThue><SoTien>107800</SoTien><ThueSuat>0.1</ThueSuat><HDDT>1</HDDT><NgayPH>2023-03-16T00:00:00+07:00</NgayPH></HoaDon><HoaDon diffgr:id=\"HoaDon2\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" msdata:rowOrder=\"1\"><LoaiHD>0</LoaiHD><MaLoaiHD>TD</MaLoaiHD><TenLoaiHD>Hoá đơn tiền điện</TenLoaiHD><MaHD>230310</MaHD><Nam>2023</Nam><Thang>2</Thang><Dot>1</Dot><MoTa>03/23(1): 3199566;</MoTa><TuNgay>2023-01-26T00:00:00+07:00</TuNgay><DenNgay>2023-02-28T00:00:00+07:00</DenNgay><GiaBieu>SHBT*100</GiaBieu><HoaDonID>571482803</HoaDonID><SoHo>17</SoHo><DNTT>1708</DNTT><TienDien>2908696</TienDien><TienThue>290870</TienThue><SoTien>3199566</SoTien><ThueSuat>0.1</ThueSuat><HDDT>1</HDDT><NgayPH>2023-03-01T00:00:00+07:00</NgayPH></HoaDon><HoaDon diffgr:id=\"HoaDon3\" xmlns:msdata=\"urn:schemas-microsoft-com:xml-msdata\" msdata:rowOrder=\"1\"><LoaiHD>0</LoaiHD><MaLoaiHD>TD</MaLoaiHD><TenLoaiHD>Hoá đơn tiền điện</TenLoaiHD><MaHD>230311</MaHD><Nam>2023</Nam><Thang>3</Thang><Dot>1</Dot><MoTa>03/23(1): 3199566;</MoTa><TuNgay>2023-01-26T00:00:00+07:00</TuNgay><DenNgay>2023-02-28T00:00:00+07:00</DenNgay><GiaBieu>SHBT*100</GiaBieu><HoaDonID>571482803</HoaDonID><SoHo>17</SoHo><DNTT>1708</DNTT><TienDien>2908696</TienDien><TienThue>290870</TienThue><SoTien>3199566</SoTien><ThueSuat>0.1</ThueSuat><HDDT>1</HDDT><NgayPH>2023-03-01T00:00:00+07:00</NgayPH></HoaDon></NewDataSet></diffgr:diffgram>");
		}

		log.info("me: " + mapper.writeValueAsString(me));
		if (!me.hasChildNodes()) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
			// throw new RestException(MerchantCode.INVOICE_PAID);
			// throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_paid"));
		}
		NodeList nodeList = ((Node) me.getChildElements().next()).getChildNodes();

		// if (nodeList.getLength() <= 1) {
		// throw new RestException(MerchantCode.INVOICE_PAID);
		//// throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_paid",
		// customerId));
		// }
		for (int i = 0; i < nodeList.getLength(); i++) {
			Node node = (Node) nodeList.item(i);
			Map<String, Object> map = new HashMap<String, Object>();
			if (node.hasChildNodes()) {
				NodeList nodeListDetail = node.getChildNodes();
				for (int j = 0; j < nodeListDetail.getLength(); j++) {
					Node nodeDetail = (Node) nodeListDetail.item(j);
					map.put(nodeDetail.getNodeName(), nodeDetail.getValue());
					if (nodeDetail.getNodeName().equalsIgnoreCase("SoTien")) {
						amount += Long.parseLong(nodeDetail.getValue());
					}
				}
				evnData.add(map);
			}
		}

		// update khi so tien dang chua xac dinh
		if (invoice.getAmount() == null) {
			invoice.setAmount(amount);
			log.info("amount: " + amount);
		}

		if (nodeList.getLength() <= 1) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}

		blockIfWrongMaKh();
		log.info(mapper.writeValueAsString(evnData));
	}

	public void blockIfWrongMaKh() throws JsonProcessingException {
		for (int i = 0; i < evnData.size(); i++) {
			if (i == 0) // pass customer info
			{
				MaKh = (String) evnData.get(i).getOrDefault("MaKh", "");
				invoice.setPayerAddress((String) evnData.get(i).getOrDefault("DiaChiKH", ""));
				invoice.setPayerName((String) evnData.get(i).getOrDefault("TenKH", ""));
				if (!MaKh.equalsIgnoreCase(customerId)) {
//					log.info("evnData: " + mapper.writeValueAsString(evnData));
					log.info("MaKh: " + MaKh + ", customerId: " + customerId);
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
			}
		}
	}

	@Override
	public void parse() {
		if (!Utils.isProduct(env)) {
			VO detail;

			for (int i = 0; i < evnData.size(); i++) {
				if (i == 0) // pass customer info
				{
					MaKh = (String) evnData.get(i).getOrDefault("MaKh", "");
					invoice.setPayerAddress((String) evnData.get(i).getOrDefault("DiaChiKH", ""));
					invoice.setPayerName((String) evnData.get(i).getOrDefault("TenKH", ""));
					continue;
				}
				List<VO> invoice = new ArrayList<VO>();

				for (InvoiceDetailConfig item : provider.getInvoiceDetailConfig()) {
					String type = item.getType();
					String key = item.getKey();
					String data = (String) evnData.get(i).getOrDefault(item.getMapKey(), "");
					if (type.equals("DATE") && data.contains("T00:00:00+07:00")) {
						// 2019-02-08T00:00:00+07:00
						data = data.replace("T00:00:00+07:00", "");
						Date date = DateUtils.toDate(data, JConstants.YYYY_MM_DD);
						data = DateUtils.toString(date, JConstants.DDMMYYYY);
					}

					if (type.equals("KYTT")) {
						String nam = (String) evnData.get(i).getOrDefault("Nam", "");
						String thang = (String) evnData.get(i).getOrDefault("Thang", "");

						data = thang + "/" + nam;
					}

					detail = new VO(key, data, type); // Mã hóa đơn
					invoice.add(detail);
				}
				invoiceDetail.add(invoice);
			}
		} else {
			List<VO> invoice = new ArrayList<VO>();
			switch (customerId) {
			case "PE15000250254":
				VO item1 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item1);

				VO item2 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item2);

				VO item3 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item3);

				VO item4 = new VO("Tháng", "12/2017", "KYTT");
				invoice.add(item4);

				VO item5 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item5);

				VO item6 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item6);

				VO item7 = new VO("Đợt", "1", "DOT");
				invoice.add(item7);

				VO item8 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item8);

				invoiceDetail.add(invoice);

				VO item9 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item9);

				VO item10 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item10);

				VO item11 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item11);

				VO item12 = new VO("Tháng", "01/2018", "KYTT");
				invoice.add(item12);

				VO item13 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item13);

				VO item14 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item14);

				VO item15 = new VO("Đợt", "1", "DOT");
				invoice.add(item15);

				VO item16 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item16);

				invoiceDetail.add(invoice);

				this.invoice.setAmount(178200L);
				break;

			case "PE15000250266":
				item1 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item1);

				item2 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item2);

				item3 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item3);

				item4 = new VO("Tháng", "12/2017", "KYTT");
				invoice.add(item4);

				item5 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item5);

				item6 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item6);

				item7 = new VO("Đợt", "1", "DOT");
				invoice.add(item7);

				item8 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item8);

				invoiceDetail.add(invoice);
				break;

			case "PE15000250228":
				item1 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item1);

				item2 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item2);

				item3 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item3);

				item4 = new VO("Tháng", "12/2017", "KYTT");
				invoice.add(item4);

				item5 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item5);

				item6 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item6);

				item7 = new VO("Đợt", "1", "DOT");
				invoice.add(item7);

				item8 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item8);

				invoiceDetail.add(invoice);
				break;
			case "PE15000250218":
				item1 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item1);

				item2 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item2);

				item3 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item3);

				item4 = new VO("Tháng", "12/2017", "KYTT");
				invoice.add(item4);

				item5 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item5);

				item6 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item6);

				item7 = new VO("Đợt", "1", "DOT");
				invoice.add(item7);

				item8 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item8);

				invoiceDetail.add(invoice);
				break;
			case "PE15000172472": // case timeout exception
				item1 = new VO("Mã hóa đơn", "180112", "BILLID");
				invoice.add(item1);

				item2 = new VO("Số tiền", "89100", "CURRENCY");
				invoice.add(item2);

				item3 = new VO("Ngày phát hành", "2018-03-31T17:35:00+07:00", "DATE");
				invoice.add(item3);

				item4 = new VO("Tháng", "12/2017", "KYTT");
				invoice.add(item4);

				item5 = new VO("Mã loại HĐ", "CD", "MaLoaiHD");
				invoice.add(item5);

				item6 = new VO("Tên loại HĐ", "Chi phí cắt điện", "TenLoaiHD");
				invoice.add(item6);

				item7 = new VO("Đợt", "1", "DOT");
				invoice.add(item7);

				item8 = new VO("Mô tả", "01/18(1): 89100;", "MoTa");
				invoice.add(item8);

				invoiceDetail.add(invoice);

			case "PE07000188471": // case trả mã không xác định

				break;

			default:
				break;
			}

		}
	}

	@Override
	public void inquiry() throws RemoteException, JsonProcessingException {
		if(!invoice.getCustomerId().equals(order.getCustomerId())) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		BankCheckConfirmResponseBankCheckConfirmResult result = soaphcm.bankCheckConfirm(bankid, order.getCustomerId(), invoice.getId(), token);
		
//		result.get_any()
	}

	@Override
	public void guarantee() throws JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

}
