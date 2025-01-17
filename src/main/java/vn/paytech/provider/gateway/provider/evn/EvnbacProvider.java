package vn.paytech.provider.gateway.provider.evn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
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
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.NotFoundException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.EvnbacUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.VO;


//@Component
//@Scope("prototype")
public class EvnbacProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnbacProvider.class.getName());

	@Value("${evnbac.enable}")
	private boolean enable;
	@Value("${evnbac.url}")
	private String url;
	@Value("${evnbac.bankid}")
	private String bankid;
	@Value("${evnbac.key}")
	private String keyValue;

	OkHttpClient client;
	MediaType mediaType;
	EvnbacUtils securityTools;
	String response;
	private static String transType = "211201";
	private static final String desMacType = "DESede";
	
	String maDL;
	String IdHD;
	String LoaiDichVuCode;

	private static final Level LEVEL = Level.NONE;
	private String BANK_REQUEST_HOADON_STATUS_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:Bank_Request_HoaDon_StatusRequest><core:message><![CDATA[<MESSAGE><DATA><F02>CUSTOMER_ID</F02><F11>AUDIT_NUMBER</F11><F32>BANK_ID</F32><F37>ID_HD</F37><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:Bank_Request_HoaDon_StatusRequest></soapenv:Body></soapenv:Envelope>";
	private String QUERY_BILL_INFO_DETAILS_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:QueryCustomerInfoDetailsRequest><core:message><![CDATA[<MESSAGE><DATA><F02>CUSTOMER_ID</F02><F11>AUDIT_NUMBER</F11><F22>TRANS_TYPE</F22><F32>BANK_ID</F32><F37>ID_HD</F37><F47>MA_DL</F47><F70>LOAI_DV</F70><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:QueryCustomerInfoDetailsRequest></soapenv:Body></soapenv:Envelope>";
	private String QUERY_CUSTOMER_ADDRESS = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:QueryCustomerAddressRequest><core:message><![CDATA[<MESSAGE><DATA><F01>PHONE_NUMBER</F01><F02>CUSTOMER_ID</F02><F03>CCCD_CMTND</F03><F11>AUDIT_NUMBER</F11><F12>MESSAGE_DATE</F12><F22>TRANS_TYPE</F22><F23>TEN_KH</F23><F29>DIA_CHI_KH</F29><F32>BANK_ID</F32><F47>MA_DL</F47><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:QueryCustomerAddressRequest></soapenv:Body></soapenv:Envelope>";
	private String QUERY_BILL_INFO_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:QueryBillInfoRequest><core:message><![CDATA[<MESSAGE><DATA><F02>CUSTOMER_ID</F02><F11>AUDIT_NUMBER</F11><F12>MESSAGE_DATE</F12><F22>TRANS_TYPE</F22><F32>BANK_ID</F32><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:QueryBillInfoRequest></soapenv:Body></soapenv:Envelope>";
	private String TRANSCONFIRM_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:TransConfirmRequest><core:message><![CDATA[<MESSAGE><DATA><F02>CUSTOMER_ID</F02><F04>PAYMENT_AMOUNT</F04><F11>AUDIT_NUMBER</F11><F12>MESSAGE_DATE</F12><F15>TRANS_DATE</F15><F22>TRANS_TYPE</F22><F32>BANK_ID</F32><F37>ID_HD</F37><F41>POINT_OF_SERVICE</F41><F47>MA_DL</F47><F49>SERI_KYHIEU</F49><F70>LOAI_DICHVU</F70><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:TransConfirmRequest></soapenv:Body></soapenv:Envelope>";
	private String CANCEL_TRANSCONFIRM_PAYLOAD = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:core=\"http://core.wsapi.charging.npc.vn\"><soapenv:Header/><soapenv:Body><core:CancelTransConfirmRequest><core:message><![CDATA[<MESSAGE><DATA><F02>CUSTOMER_ID</F02><F04>PAYMENT_AMOUNT</F04><F05>MA_GIAODICH</F05><F11>AUDIT_NUMBER</F11><F12>MESSAGE_DATE</F12><F22>TRANS_TYPE</F22><F32>BANK_ID</F32><F37>ID_HD</F37><F47>MA_DL</F47><F127>MAC</F127></DATA></MESSAGE>]]></core:message></core:CancelTransConfirmRequest></soapenv:Body></soapenv:Envelope>";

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

		mediaType = MediaType.parse("application/xml");
	}

	/**
	 * query bill info: sử dụng mã khách hàng lấy thông tin hóa đơn nợ cước query
	 * bill info details:
	 */
	@Override
	public void authorize() {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}

		queryBillInfo(order);
		
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
		
		queryCustomerAddress();
	}

	@Override
	public void approve() throws Exception {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		log.info("order.getBillData size: " + order.getBillData().size());
		log.info("invoiceDetail size: " + invoiceDetail.size());
		
//		if(invoiceDetail.size() != order.getBillData().size()) {
//			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
//		}
		transConfirm();
		changeStatus(TransactionStatus.APPROVED);
	}

	@Override
	public void parse() throws DOMException, Exception {
		Document document = parseXmlFromString(response);

		NodeList hiList = document.getElementsByTagName("SOAP-ENV:Envelope");

		Node child = hiList.item(0);
		String name = child.getNodeName();
		String contents = child.getTextContent();

		Document documentBody = parseXmlFromString(contents.trim());
		NodeList dataList = documentBody.getElementsByTagName("DATA");

		boolean hasInvoice = false;
		Long totalAmount = 0L;

		for (int i = 0; i < dataList.getLength(); i++) {
			Node childData = dataList.item(i);
			List<VO> lstVO = new ArrayList<VO>();
			if (childData.getNodeType() == Node.ELEMENT_NODE) {
				Element element = (Element) childData;

				String ResponeCode = element.getElementsByTagName("F39").item(0).getTextContent();

				
				
				if (!ResponeCode.equals("000")) {
					switch (ResponeCode) {
					case "031":
						throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "EVNNPC quá hạn mức (031)");
					case "032":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Cổng thanh toán từ công ty điện lực đến đơn vị chưa mở hoặc đã bị đóng (032)");
					case "033":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Thanh toán, huỷ thanh toán lỗi do không đủ điều kiện thực hiện (033)");
					case "097":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Không tìm thấy đối tác cần thanh toán (097)");
					case "006":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Out Off Service (Ngân hàng không gọi được webservice của NPC) (006)");
					case "012":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVNNPC lỗi: Service not assigned (012)");
					case "017":
						throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng (017)");
					case "025":
						throw new RestException(MerchantCode.INVOICE_PAID.code, "Không tìm thấy nợ của khách hàng, hóa đơn đã được thanh toán trên hệ thống hoặc khách hàng không còn nợ (025)");
					case "001":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi không xác định (001)");
					case "099":
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi không xác định (099)");
					default:
						continue;
					}
					
				}

				hasInvoice = true;

				String CustomersID = EvnbacUtils
						.DecryptBank(element.getElementsByTagName("F02").item(0).getTextContent(), keyValue);
				lstVO.add(new VO("Mã KH", CustomersID, "CustomersID"));

				String TotalAmount = element.getElementsByTagName("F04").item(0).getTextContent();
				totalAmount += Long.parseLong(TotalAmount);

				lstVO.add(new VO("Số tiền", TotalAmount, "CURRENCY"));

				String AuditNumber = EvnbacUtils
						.DecryptBank(element.getElementsByTagName("F11").item(0).getTextContent(), keyValue);
				lstVO.add(new VO("Số tham chiếu", AuditNumber, "AuditNumber"));

				String TenKH = element.getElementsByTagName("F23").item(0).getTextContent();
				lstVO.add(new VO("Tên KH", TenKH, "TENKH"));
				invoice.setPayerName(TenKH);

				String DiaChiKH = element.getElementsByTagName("F29").item(0).getTextContent();
				lstVO.add(new VO("Địa chỉ", DiaChiKH, "DCKH"));
				invoice.setPayerAddress(DiaChiKH);

				String DienGiai = element.getElementsByTagName("F35").item(0).getTextContent();
				lstVO.add(new VO("Diễn giải", DienGiai, "DienGiai"));

				String LoaiHD = element.getElementsByTagName("F36").item(0).getTextContent();
				lstVO.add(new VO("Loại hóa đơn", LoaiHD, "MaLoaiHD"));

				IdHD = EvnbacUtils.DecryptBank(element.getElementsByTagName("F37").item(0).getTextContent(),
						keyValue);
				lstVO.add(new VO("Mã HĐ", IdHD, "BILLID"));

				maDL = EvnbacUtils.DecryptBank(element.getElementsByTagName("F47").item(0).getTextContent(),
						keyValue);
				lstVO.add(new VO("Mã ĐL", maDL, "MaDL"));

				String LoaiDichVu = element.getElementsByTagName("F70").item(0).getTextContent();
				LoaiDichVuCode = LoaiDichVu;
				lstVO.add(new VO("Loại dịch vụ", LoaiDichVu, "MaLoaiDichVu"));
				switch (LoaiDichVu) {
				case "1":
					LoaiDichVu = "Thu tiền điện";
					break;
				case "0":
					LoaiDichVu = "Cấp điện";
					break;
				default:
					break;
				}
				lstVO.add(new VO("Loại dịch vụ", LoaiDichVu, "TenLoaiHD"));

				
				
				String Dot = element.getElementsByTagName("F78").item(0).getTextContent();
				lstVO.add(new VO("Đợt", Dot, "DOT"));

				String Thang = element.getElementsByTagName("F79").item(0).getTextContent();
				if(Integer.parseInt(Thang) < 10) {
					Thang = "0" + Thang;
				}
				lstVO.add(new VO("Tháng", Thang, "Thang"));

				String Nam = element.getElementsByTagName("F80").item(0).getTextContent();
				lstVO.add(new VO("Năm", Nam, "Nam"));
				
				String Ky = Thang + "/" + Nam;
				lstVO.add(new VO("Kỳ", Ky, "KYTT"));

				invoiceDetail.add(lstVO);

				String Mac = element.getElementsByTagName("F127").item(0).getTextContent();
			}
		}

		if (!hasInvoice) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		// cực kỳ quan trọng với các user nhiều hóa đơn
		if (invoice.getAmount() == null) {
			invoice.setAmount(totalAmount);
		}
		
		queryBillInfoDetails(IdHD, LoaiDichVuCode);
		
		bankRequestHoaDonStatus(IdHD);
		
	}

	@Override
	public void cancel() throws Exception {
		String invoiceData = invoice.getData();
		String auditNumberStr = invoice.getId() + "_CANCEL";
		String auditNumberCancelTransconfirm = EvnbacUtils.EncryptBank(auditNumberStr, keyValue);

		log.info("Cancel invoice evnbac: " + invoice.getId() + " - auditNumber encrypt: "
				+ auditNumberCancelTransconfirm);

		String messageDate = DateUtils.toDateDDMMYYYYHHmmss(new Date());

		String data = invoice.getData();
		JsonNode invoiceDetailNode = mapper.readTree(data);
		String maDL = "";
		int indexHasBill = -1;
		for (int i = 0; i < invoiceDetailNode.size(); i++) {
			for (int j = 0; j < invoiceDetailNode.get(i).size(); j++) {
				if (invoiceDetailNode.get(i).get(j).get("type").textValue().equals("BILLID")
						&& invoiceDetailNode.get(i).get(j).get("value").textValue().equals(invoice.getBillId())) {
					indexHasBill = i;
				}
			}
		}

		for (int i = 0; i < invoiceDetailNode.get(indexHasBill).size(); i++) {
			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("MaDL")) {
				maDL = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
			}
		}

		String mac = EvnbacUtils.DESMAC(invoice.getCustomerId() + invoice.getAmount() + invoice.getRefId()
				+ auditNumberStr + messageDate + transType + bankid + invoice.getBillId() + maDL, keyValue, desMacType);

		String payload = CANCEL_TRANSCONFIRM_PAYLOAD
				.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(invoice.getCustomerId(), keyValue))
				.replace("PAYMENT_AMOUNT", String.valueOf(invoice.getAmount()))
				.replace("MA_GIAODICH", EvnbacUtils.EncryptBank(invoice.getRefId(), keyValue))
				.replace("AUDIT_NUMBER", auditNumberCancelTransconfirm).replace("MESSAGE_DATE", messageDate)
				.replace("TRANS_TYPE", transType).replace("BANK_ID", bankid)
				.replace("ID_HD", EvnbacUtils.EncryptBank(invoice.getBillId(), keyValue))
				.replace("MA_DL", EvnbacUtils.EncryptBank(maDL, keyValue)).replace("MAC", mac);

		log.info("cancelTransConfirm payload: " + payload);
		response = requestEvnNPC(payload);
		log.info("response cancelTransConfirm: " + response);

		if (Utils.isEmpty(response)) {
			throw new RestException("099", "Lỗi nhà cung cấp response rỗng");
//			throw new NotFoundInvoiceException(i18n.msg("merchant_customer_not_found"));
		}

		// parse response
		Document document = parseXmlFromString(response);

		NodeList hiList = document.getElementsByTagName("SOAP-ENV:Envelope");

		Node child = hiList.item(0);
		String name = child.getNodeName();
		String contents = child.getTextContent();

		Document documentBody = parseXmlFromString(contents.trim());
		NodeList dataList = documentBody.getElementsByTagName("DATA");

		for (int i = 0; i < dataList.getLength(); i++) {
			Node childData = dataList.item(i);
			List<VO> lstVO = new ArrayList<VO>();
			if (childData.getNodeType() == Node.ELEMENT_NODE) {
				Element element = (Element) childData;

				String ResponeCode = element.getElementsByTagName("F39").item(0).getTextContent();

				if (!ResponeCode.equals("000")) {
					switch (ResponeCode) {
					case "006":
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Out Off Service (Ngân hàng không gọi được webservice của NPC) (006)");
					case "017":
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Nhà cung cấp phản hồi giao dịch không hợp lệ (017)");
					case "025":
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Đã thực hiện hủy giao dịch trước đó (025)");
					case "033":
						throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
					default:
//						throw new NotFoundException(element.getElementsByTagName("F40").item(0).getTextContent());
						throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + ResponeCode + ") ");
					}
//					changeStatus(TransactionStatus.FAILED);
					
				}
			}
		}
		int affectedRow = 0;
		affectedRow = changeStatus(TransactionStatus.REFUNDED);
		if(affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
	}


	public void transConfirm() {
		try {
			String payload = TRANSCONFIRM_PAYLOAD;

			String data = invoice.getData();
			JsonNode invoiceDetailNode = mapper.readTree(data);
			String maDL = "";
			String loaiDichVu = "";
			int indexHasBill = -1;
			for (int i = 0; i < invoiceDetailNode.size(); i++) {
				for (int j = 0; j < invoiceDetailNode.get(i).size(); j++) {
					if (invoiceDetailNode.get(i).get(j).get("type").textValue().equals("BILLID")
							&& invoiceDetailNode.get(i).get(j).get("value").textValue().equals(invoice.getBillId())) {
						indexHasBill = i;
					}
				}
			}

			for (int i = 0; i < invoiceDetailNode.get(indexHasBill).size(); i++) {
				if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("MaDL")) {
					maDL = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
				}
				if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("MaLoaiDichVu")) {
					loaiDichVu = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
				}
			}

			if (Utils.isEmpty(loaiDichVu) || Utils.isEmpty(maDL)) {
				changeStatus(TransactionStatus.FAILED);
				throw new RestException(MerchantCode.MERCHANT_ERROR);
			}

//			log.info(mapper.writeValueAsString(invoiceDetailNode.get(indexHasBill)));

			String customerId = order.getCustomerId();
			String paymentAmount = String.valueOf(invoice.getAmount());
			String auditNumber = invoice.getId();
			String messageDate = DateUtils.toDateDDMMYYYYHHmmss(new Date());
			String transDate = messageDate.replace("/", " ").replace(":", " ");
			String pointOfService = !Utils.isEmpty(order.getChannel()) ? order.getChannel() : "VITAPAY";
			String seriKyHieu = "0|";

			String mac = EvnbacUtils.DESMAC(
					customerId + paymentAmount + auditNumber + messageDate + transDate + transType + bankid
							+ invoice.getBillId() + pointOfService + maDL + seriKyHieu + loaiDichVu,
					keyValue, desMacType);

			payload = payload.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(customerId, keyValue))
					.replace("PAYMENT_AMOUNT", paymentAmount)
					.replace("AUDIT_NUMBER", EvnbacUtils.EncryptBank(auditNumber, keyValue))
					.replace("MESSAGE_DATE", messageDate).replace("TRANS_DATE", transDate)
					.replace("TRANS_TYPE", transType).replace("BANK_ID", bankid)
					.replace("ID_HD", EvnbacUtils.EncryptBank(invoice.getBillId(), keyValue))
					.replace("POINT_OF_SERVICE", pointOfService)
					.replace("MA_DL", EvnbacUtils.EncryptBank(maDL, keyValue))
					.replace("SERI_KYHIEU", EvnbacUtils.EncryptBank(seriKyHieu, keyValue))
					.replace("LOAI_DICHVU", loaiDichVu).replace("MAC", mac);

			log.info("transConfirm payload: " + payload);
//			url = "https://1b239186c4936ee0febefc701a804ab5.m.pipedream.net"; // for testing
			
			if(Utils.isNotProduct(env)) {
				changeStatus(TransactionStatus.APPROVED);
				return;
			}
			
			response = requestEvnNPC(payload);
			log.info("response transConfirm: " + response);
			invoice.setResponseData(response);
			invoice.setResponseDate(new Date());
			if (Utils.isEmpty(response)) {
				changeStatus(TransactionStatus.FAILED);
				throw new NotFoundInvoiceException(i18n.msg("merchant_customer_not_found"));
			}

			// parse response
			Document document = parseXmlFromString(response);

			NodeList hiList = document.getElementsByTagName("SOAP-ENV:Envelope");

			Node child = hiList.item(0);
			String name = child.getNodeName();
			String contents = child.getTextContent();

			Document documentBody = parseXmlFromString(contents.trim());
			NodeList dataList = documentBody.getElementsByTagName("DATA");

			for (int i = 0; i < dataList.getLength(); i++) {
				Node childData = dataList.item(i);
				List<VO> lstVO = new ArrayList<VO>();
				if (childData.getNodeType() == Node.ELEMENT_NODE) {
					Element element = (Element) childData;

					String ResponeCode = element.getElementsByTagName("F39").item(0).getTextContent();

					if (!ResponeCode.equals("000")) {
						changeStatus(TransactionStatus.FAILED);
						throw new NotFoundException(element.getElementsByTagName("F40").item(0).getTextContent());
					}
					String auditNumberResponse = EvnbacUtils
							.DecryptBank(element.getElementsByTagName("F11").item(0).getTextContent(), keyValue);
					invoice.setRefId(auditNumberResponse);
					changeStatus(TransactionStatus.APPROVED);
				}
			}
		} catch(IOException e) {
			// timeout
			log.info(e.getMessage(), e);
			changeStatus(TransactionStatus.PENDING);
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}

	public void queryCustomerAddress() {
		String payload = QUERY_CUSTOMER_ADDRESS;
		
		try {
			String customerId = order.getCustomerId();
			String auditNumber = order.getKey();
			invoice.setRefId(auditNumber);

			String messageDate = DateUtils.toDateDDMMYYYYHHmmss(new Date());
			String mac = EvnbacUtils.DESMAC(customerId + auditNumber + messageDate + transType + bankid, keyValue,
					desMacType);

			payload = payload
					.replace("PHONE_NUMBER", "")
					.replace("CCCD_CMTND", "")
					.replace("TEN_KH", "")
					.replace("DIA_CHI_KH", "")
					.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(customerId, keyValue))
					.replace("AUDIT_NUMBER", EvnbacUtils.EncryptBank(auditNumber, keyValue))
					.replace("MESSAGE_DATE", messageDate)
					.replace("TRANS_TYPE", transType)
					.replace("BANK_ID", bankid)
					.replace("MA_DL", EvnbacUtils.EncryptBank(maDL, keyValue))
					.replace("MAC", mac);

			log.info("queryCustomerAddress payload: " + payload);

			String resp = requestEvnNPC(payload);
//			invoice.setResponseData(response);

			log.info("response queryCustomerAddress: " + resp);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}
	
	public void queryBillInfo(OrderVO order) {
		String payload = QUERY_BILL_INFO_PAYLOAD;

		try {
			String customerId = order.getCustomerId();
			String auditNumber = order.getKey();
			invoice.setRefId(auditNumber);

			String messageDate = DateUtils.toDateDDMMYYYYHHmmss(new Date());
			String mac = EvnbacUtils.DESMAC(customerId + auditNumber + messageDate + transType + bankid, keyValue,
					desMacType);

			payload = payload.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(customerId, keyValue))
					.replace("AUDIT_NUMBER", EvnbacUtils.EncryptBank(auditNumber, keyValue))
					.replace("MESSAGE_DATE", messageDate).replace("TRANS_TYPE", transType).replace("BANK_ID", bankid)
					.replace("MAC", mac);

			log.info("queryBillInfo payload: " + payload);
			if(Utils.isNotProduct(env)) {
				switch (customerId) {
				case "PA02LTLT40629":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>" + 
							"<MESSAGE>" + 
							"    <DATA>" + 
							"        <F02>EA25C0A709C16A65EAF8AE7847638C64</F02>" + 
							"        <F04>417552</F04>" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>" + 
							"        <F23>Vũ Văn Trường</F23>" + 
							"        <F29> Khu Tân Trung-TTLT-H.Lâm Thao-T.Phú Thọ</F29>" + 
							"        <F35>Tiền điện</F35>" + 
							"        <F36>TD</F36>" + 
							"        <F37>A4DD9607605A75A4C66F4EC661500C89</F37>" + 
							"        <F39>000</F39>" + 
							"        <F47>F60FF92D577CD0FC</F47>" + 
							"        <F70>1</F70>" + 
							"        <F78>1</F78>" + 
							"        <F79>2</F79>" + 
							"        <F80>2023</F80>" + 
							"        <F127>915C34FA68BA604028C8DF6B4A4C29B56874F728FBB2BC79B273FC83028F7273</F127>" + 
							"    </DATA>" + 
							"</MESSAGE>" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA13CL0039826":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>95ED3A85258AC7B2F69758E06FC88EE0</F02>\r\n" + 
							"        <F04>534732</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Nguyễn Văn Chinh</F23>\r\n" + 
							"        <F29>Cột 9A, Xóm Thái Hưng, Xã Nghi Thái, Nghi Lộc</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>04C40E742B03906CD2E9C662F1626939</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>48104A79F72612AA</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>2D70039788F931DC5117470F37442916AD808B44754308FEB273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA17LS0002683":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>C8A813AB85640AB3AB6907D7F3EACBF4</F02>\r\n" + 
							"        <F04>115179</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Ngô Quang Thành</F23>\r\n" + 
							"        <F29> Tiểu khu 4  -  TT Lương sơn</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>E934FDFB0DD614C7401535B856156B3C</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>1A334361B8A096B5</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>21419CB069D726493A0EA47BCEC13D605D9322799988EE9FB273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA20BQ0023725":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>FD855D05EA82523BC7416F925CC1B750</F02>\r\n" + 
							"        <F04>212890</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Ma Văn Hội</F23>\r\n" + 
							"        <F29> Thôn Thia Xã Vô Điếm HBQ</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>E1FDDD544B81E73B4EF4174CF43456EA</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>41B4DBDE24121996</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>4212AADFC18B183C9B90C6EBC93437136AC0A09D50628E2CB273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA22010146106":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>B4CBEBE941CBB7873A283614EC9C9373</F02>\r\n" + 
							"        <F04>16612</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Vũ Xuân Dũng</F23>\r\n" + 
							"        <F29> Đạo Chân-Kim Chân-BN </F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>4A7E39B0F48311C5B643384593DF4369</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>A36ED14F7659302D</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>1E1A565342B28F2673173495F63466ED2094CBB63A75FE11B273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA23AT0049198":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>AE7CEC39A83DDF8B1B229E40386B7DAA</F02>\r\n" + 
							"        <F04>5537</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Vũ Đình Diện</F23>\r\n" + 
							"        <F29>Thôn Đỗ Mỹ Thôn Đỗ Mỹ - Bãi Sậy - Ân Thi - Hưng Yên</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>C8CAFBF3B62432F512BC48C5F95C5DAA</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>20F9AB3862E52D52</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>3763D966026112BAE877D7DCED6F9F98D1CCF07B2E4C4458B273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA24LN4002814":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>CB5D5DB468B1E0C31882DF30639BB51F</F02>\r\n" + 
							"        <F04>713099</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Trần Đình Chọt</F23>\r\n" + 
							"        <F29>   Thôn 2 Nhân Thắng - Xã Tiến Thắng - Huyện Lý Nhân - Tỉnh Hà Nam</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>3E7FCE738909B1312AC648AA189D6443</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>829A320BA928322A</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>674D1EABA5B65C13E271303E3BACE298A509B916F97FD594B273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA25VY0061621":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>C9037751BB5C915BB92968AE934F7E3B</F02>\r\n" + 
							"        <F04>734921</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Dương Thị Hồng Hiệp</F23>\r\n" + 
							"        <F29> Phường Khai Quang, TP Vĩnh Yên, Tỉnh Vĩnh Phúc -Tủ TC 2.4 - TBA Khai Quang 8</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>55B4348BD007648C5CCBE1CCB9CC3296</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>814BAA6A140E00EE</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>27196121D624F908C25E3B2915BE4D60BACF3954485D6E70B273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				case "PA18CD0014011":
					response = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + 
							"<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"><SOAP-ENV:Header/><SOAP-ENV:Body><ns2:QueryBillInfoResponse xmlns:ns2=\"http://core.wsapi.charging.npc.vn\"><ns2:QueryBillInfoReturn><![CDATA[<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\r\n" + 
							"<MESSAGE>\r\n" + 
							"    <DATA>\r\n" + 
							"        <F02>D20D8E6DB84D4C3DADA027D704FAEDA2</F02>\r\n" + 
							"        <F04>996783</F04>\r\n" + 
							"        <F11>FCF06E88CD59B3CB876AE56009F66B86B273FC83028F7273</F11>\r\n" + 
							"        <F23>Bùi Bậc Ba</F23>\r\n" + 
							"        <F29> (C10-Vật Liệu)Tổ 30 -Pom Hán</F29>\r\n" + 
							"        <F35>Tiền điện</F35>\r\n" + 
							"        <F36>TD</F36>\r\n" + 
							"        <F37>B9F37AA98E1269F3C66F4EC661500C89</F37>\r\n" + 
							"        <F39>000</F39>\r\n" + 
							"        <F47>E1413A626E6D2322</F47>\r\n" + 
							"        <F70>1</F70>\r\n" + 
							"        <F78>1</F78>\r\n" + 
							"        <F79>2</F79>\r\n" + 
							"        <F80>2023</F80>\r\n" + 
							"        <F127>A010A351BAB298FC11C3F81969AD242BCDE4C2EBC1DC232AB273FC83028F7273</F127>\r\n" + 
							"    </DATA>\r\n" + 
							"</MESSAGE>\r\n" + 
							"]]></ns2:QueryBillInfoReturn></ns2:QueryBillInfoResponse></SOAP-ENV:Body></SOAP-ENV:Envelope>";
					break;
				default:
					break;
				}
			} else {
				response = requestEvnNPC(payload);
			}
			
			invoice.setResponseData(response);

			log.info("response queryBillInfo: " + response);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}
	
	public void bankRequestHoaDonStatus(String idHoaDon) {
		String payload = BANK_REQUEST_HOADON_STATUS_PAYLOAD;
		
		try {
			String customerId = order.getCustomerId();
			String auditNumber = order.getKey();
			invoice.setRefId(auditNumber);

			String mac = EvnbacUtils.DESMAC(customerId + auditNumber + bankid + idHoaDon, keyValue,
					desMacType);

			payload = payload.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(customerId, keyValue))
					.replace("AUDIT_NUMBER", EvnbacUtils.EncryptBank(auditNumber, keyValue))
					.replace("BANK_ID", bankid)
					.replace("ID_HD", EvnbacUtils.EncryptBank(idHoaDon, keyValue))
					.replace("MAC", mac);

			log.debug("bankRequestHoaDonStatus payload: " + payload);

			String resp = requestEvnNPC(payload);
//			invoice.setResponseData(resp);

			log.info("response bankRequestHoaDonStatus: " + response);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
//			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}
	
	public void queryBillInfoDetails(String idHoaDon, String loaiDichVu) {
		String payload = QUERY_BILL_INFO_DETAILS_PAYLOAD;

		try {
			String customerId = order.getCustomerId();
			String auditNumber = order.getKey();
			invoice.setRefId(auditNumber);

			String mac = EvnbacUtils.DESMAC(customerId + auditNumber + transType + bankid + idHoaDon, keyValue,
					desMacType);

			payload = payload.replace("CUSTOMER_ID", EvnbacUtils.EncryptBank(customerId, keyValue))
					.replace("AUDIT_NUMBER", EvnbacUtils.EncryptBank(auditNumber, keyValue))
					.replace("TRANS_TYPE", transType)
					.replace("BANK_ID", bankid)
					.replace("ID_HD", EvnbacUtils.EncryptBank(idHoaDon, keyValue))
					.replace("MA_DL", EvnbacUtils.EncryptBank(maDL, keyValue))
					.replace("LOAI_DV", loaiDichVu)
					.replace("MAC", mac);

			log.debug("queryBillInfoDetails payload: " + payload);

			String resp = requestEvnNPC(payload);
//			invoice.setResponseData(response);

			log.info("response queryBillInfoDetails: " + resp);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}

	private String requestEvnNPC(String payload) throws IOException {
		RequestBody body = RequestBody.create(payload, mediaType);
		Request request = new Request.Builder().url(url).method("POST", body)
				.addHeader("Content-Type", "application/xml").build();

		Response response = client.newCall(request).execute();

		return response.body().string();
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
	public void inquiry() throws RemoteException, JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void guarantee() {
		// TODO Auto-generated method stub
		
	}
}
