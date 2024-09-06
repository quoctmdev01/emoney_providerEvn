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
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.PaymentInfo;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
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
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evnspc.BillInfo;
import vn.paytech.provider.gateway.io.evnspc.CustomerInfo;
import vn.paytech.provider.gateway.io.evnspc.request.GetBillRequest;
import vn.paytech.provider.gateway.io.evnspc.request.PayBillRequest;
import vn.paytech.provider.gateway.io.evnspc.response.GetBillResponse;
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
	
	@Value("${evnspc.timeout}")
	private int timeout;
	
	@Value("${evnspc.deploy}")
	private int deploy;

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
		
		// todo check nợ
		GetBillRequest getBillRequest = GetBillRequest.builder()
				.bankid(idHoaDon)
				.maThanhToan(order.getCustomerId())
				.build();
		
		ResponseEntity<String> responseEntity = responseEntity(getBillRequest, url ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery(order.getCustomerId());
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE QueryBill PVCB: [CustomerId: " + order.getCustomerId() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		GetBillResponse getBillResponse = mapper.readValue(jsonResponse, GetBillResponse.class);
		CustomerInfo customerInfo = getBillResponse.getThongTinKhachHang();
		
		if (customerInfo == null) {
			log.info("customerInfo response null -> Không tìm thấy thông tin mã khách hàng");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		}
		
		String customerInfoStr = mapper.writeValueAsString(customerInfo);
		invoice.setRequestAuthorize(getBillRequest.toString());
		invoice.setResponseAuthorize(jsonResponse);
		log.info("getCustomerFeeInfo response -> " + customerInfoStr);

		String address = customerInfo.getAddress();
		invoice.setPayerAddress(address);
		order.setPayerAddress(address);

		String name = customerInfo.getName();
		invoice.setPayerName(name);
		order.setPayerName(name);

		List<BillInfo> billList = getBillResponse.getDanhSachHoaDon();
		if (!Utils.isNotEmpty(billList) || billList.size() < 1) {
			throw new RestException(MerchantCode.INVOICE_PAID, order);
		}
		log.info("billList: " + mapper.writeValueAsString(billList));

		Long totalAmount = 0L;

		// hóa đơn xa nhất là hóa đơn đầu tiên trong danh sách
		BillInfo billInfoXaNhat = billList.get(0);

		// lấy toàn bộ hóa đơn cùng tháng và năm với hóa đơn xa nhất
		for (BillInfo billInfo : billList) {

			List<VO> lstVO = new ArrayList<VO>();
			
			if(order.isKyXaNhat()) {
				if (billInfo.getMonth().equals(billInfoXaNhat.getMonth())
						&& billInfo.getYear().equals(billInfoXaNhat.getYear())
				) {
					if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(billInfo.getHoaDonID()))) {
						totalAmount += billInfo.getAmount();
						lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
		
						lstVO.add(new VO("ID HĐ", String.valueOf(billInfo.getHoaDonID()), "BILLID"));
		
						lstVO.add(new VO("Mã HĐ", billInfo.getKyHieu(), "BILLCODE"));
		
						lstVO.add(new VO("Tháng", String.valueOf(billInfo.getMonth()), "Thang"));
						lstVO.add(new VO("Năm", String.valueOf(billInfo.getYear()), "Nam"));
		
						String dot = billInfo.getKyHieu().substring(4, 5);
						lstVO.add(new VO("Đợt", dot, "DOT"));
		
						lstVO.add(new VO("Kỳ", billInfo.getKyHieu().substring(2, 4) + "/" + billInfo.getYear(), "KYTT"));
		
						String maLoaiHoaDon = billInfo.getKyHieu().substring(5, 6);
						lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
		
						String maLoaiDichVu = billInfo.getKyHieu().substring(6, 8);
						lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
		
						invoiceDetail.add(lstVO);
					}
				}
			} else {
				if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(billInfo.getHoaDonID()))) {
					totalAmount += billInfo.getAmount();
					lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
	
					lstVO.add(new VO("ID HĐ", String.valueOf(billInfo.getHoaDonID()), "BILLID"));
	
					lstVO.add(new VO("Mã HĐ", billInfo.getKyHieu(), "BILLCODE"));
	
					lstVO.add(new VO("Tháng", String.valueOf(billInfo.getMonth()), "Thang"));
					lstVO.add(new VO("Năm", String.valueOf(billInfo.getYear()), "Nam"));
	
					String dot = billInfo.getKyHieu().substring(4, 5);
					lstVO.add(new VO("Đợt", dot, "DOT"));
	
					lstVO.add(new VO("Kỳ", billInfo.getKyHieu().substring(2, 4) + "/" + billInfo.getYear(), "KYTT"));
	
					String maLoaiHoaDon = billInfo.getKyHieu().substring(5, 6);
					lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
	
					String maLoaiDichVu = billInfo.getKyHieu().substring(6, 8);
					lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
	
					invoiceDetail.add(lstVO);
				}
			}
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
		String loaiPS = "";

		Long amount = 0L;

		log.info("order.getBillData size: " + order.getBillData().size());
		log.info("invoiceDetail size: " + invoiceDetail.size());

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

			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("CURRENCY")) {
				amount = Long.parseLong(invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue());
			}

			if (invoiceDetailNode.get(indexHasBill).get(i).get("type").textValue().equals("LoaiPS")) {
				loaiPS = invoiceDetailNode.get(indexHasBill).get(i).get("value").textValue();
			}
		}

		transactionCode = invoice.getRefId();
		if (Utils.isEmpty(transactionCode)) {
			transactionCode = "IN" + idHoaDon + Utils.uniqueNumeric(10);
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
		payDate.add(Calendar.HOUR_OF_DAY, 7);
		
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
		
		PayBillRequest payBillRequest = PayBillRequest.builder()
				.bankid(bankid)
				.maThanhToan(invoice.getCustomerId())
				.kyHieu(kyHieuHoaDon)
				.build();
		
		PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult checkBillResponse = null;
		try {

			checkBillResponse = evnspcService.payBillFeesByCustomerCode(bankid, invoice.getCustomerId(), billCodes,
					amounts, payDate, transactionCodes, kyHieuHoaDon, departCode, daInHD);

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
	
	private <T> ResponseEntity<String> responseEntity(T requestObj, String url, HttpMethod httpMethod) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception{
		String token = "";
		
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", 	"Bearer "+token);
		headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);

		// Tạo HttpEntity (nếu cần)
		HttpEntity<?> entity = new HttpEntity<>(requestObj,headers);

		// Thực hiện yêu cầu POST
		ResponseEntity<String> responseEntity = null;
		
		try {
			RestTemplate rest = new RestTemplate(getClientHttpRequestFactory());
			
			responseEntity = rest.exchange(url, httpMethod, entity, String.class);

		} catch (HttpClientErrorException e) {
			//responseEntity = null;
			responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
			log.error("HTTP client error: {}", e.getMessage());
		} catch (HttpServerErrorException e) {
			//responseEntity = null;
			 responseEntity = new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
			log.error("HTTP server error: {}", e.getMessage());
		} catch (ResourceAccessException e) {

			// Xử lý khi gặp lỗi timeout
			//HttpStatus statusCode = HttpStatus.REQUEST_TIMEOUT;
			// Xử lý khi gặp trạng thái timeout
			if (e.getMessage().contains("ConnectTimeoutException")) {
				throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT.code, "Connect timout NCC");
			} else {
				responseEntity = null;
			}
			log.error("Resource access error: {}", e.getMessage());
		} catch (HttpMessageNotReadableException e) {

			responseEntity = null;
			log.error("Message not readable error: {}", e.getMessage());
		} catch (Exception e) {

			responseEntity = null;
			log.error(e.getMessage(), e);
		}
		return responseEntity;
	}
	
	private ClientHttpRequestFactory getClientHttpRequestFactory() {
	    int timeoutConnect = timeout * 1000; // Thời gian timeout (đơn vị: mili giây)
		
		//Test timeout
		//int timeoutConnect = timeout;
		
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

}
