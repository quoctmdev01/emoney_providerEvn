package vn.paytech.provider.gateway.provider.evn;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.tempuri.BasicHttpBinding_IPaymentServiceStub;
import org.tempuri.GetBillByBankResponseGetBillByBankResult;
import org.tempuri.GetHanMucTienThuResponseGetHanMucTienThuResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.Getter;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.ReconcileRequest;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evnspc.BillInfo;
import vn.paytech.provider.gateway.io.evnspc.BillInfoTransaction;
import vn.paytech.provider.gateway.io.evnspc.CustomerInfo;
import vn.paytech.provider.gateway.io.evnspc.GuaranteeInfo;
import vn.paytech.provider.gateway.io.evnspc.request.ChangePasswordRequest;
import vn.paytech.provider.gateway.io.evnspc.request.GetBillRequest;
import vn.paytech.provider.gateway.io.evnspc.request.GuaranteeRequest;
import vn.paytech.provider.gateway.io.evnspc.request.InquiryBillRequest;
import vn.paytech.provider.gateway.io.evnspc.request.NotifyDebtRequest;
import vn.paytech.provider.gateway.io.evnspc.request.PayBillRequest;
import vn.paytech.provider.gateway.io.evnspc.request.RegisterAccountRequest;
import vn.paytech.provider.gateway.io.evnspc.request.RegisterDebtNotificationRequest;
import vn.paytech.provider.gateway.io.evnspc.request.RevertBillRequest;
import vn.paytech.provider.gateway.io.evnspc.request.UnsubscribeDebtNotificationRequest;
import vn.paytech.provider.gateway.io.evnspc.response.ChangePasswordResponse;
import vn.paytech.provider.gateway.io.evnspc.response.GetBillResponse;
import vn.paytech.provider.gateway.io.evnspc.response.GuaranteeResponse;
import vn.paytech.provider.gateway.io.evnspc.response.InquiryBillResponse;
import vn.paytech.provider.gateway.io.evnspc.response.NotifyDebtResponse;
import vn.paytech.provider.gateway.io.evnspc.response.PayBillResponse;
import vn.paytech.provider.gateway.io.evnspc.response.ReconcilationFileResponse;
import vn.paytech.provider.gateway.io.evnspc.response.RegisterAccountResponse;
import vn.paytech.provider.gateway.io.evnspc.response.RegisterDebtNotificationResponse;
import vn.paytech.provider.gateway.io.evnspc.response.RevertBillResponse;
import vn.paytech.provider.gateway.io.evnspc.response.UnsubscribeDebtNotificationResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.provider.evn.common.EvnspcManager;
import vn.paytech.provider.gateway.service.ReconcileRequestService;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.FTPUtil;
import vn.paytech.provider.gateway.utils.SendNotificationUtilFacade;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
public class EvnspcProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnspcProvider.class.getName());

	@Value("${evnspc.enable}")
	private boolean enable;

	//@Value("${evnspc.url}")
	private String url;

	@Value("${evnspc.bankid}")
	private String bankid;
	
	@Value("${evnspc.timeout}")
	private int timeout;
	
	@Value("${evnspc.deploy}")
	private int deploy;
	
	@Value("${evnspc.api.endpointTraCuuNo}")
	private String endpointTraCuuNo;
	
	@Value("${evnspc.api.endpointThanhToan}")
	private String endpointThanhToan;
	
	@Value("${evnspc.api.endpointHuyGiaoDich}")
	private String endpointHuyGiaoDich;
	
	@Value("${evnspc.api.endpointTraCuuThanhToan}")
	private String endpointTraCuuThanhToan;
	
	@Value("${evnspc.api.endpointGuarantee}")
	private String endpointGuarantee;
	
	@Value("${evnspc.api.endpointRegister}")
	private String endpointRegister;
	
	@Value("${evnspc.api.endpointDangKyTBNo}")
	private String endpointDangKyTBNo;
	
	@Value("${evnspc.api.endpointHuyTBNo}")
	private String endpointHuyTBNo;
	
	@Value("${evnspc.api.endpointThongBaoNo}")
	private String endpointThongBaoNo;
	
	@Value("${evnspc.api.endpointDangKyAcc}")
	private String endpointDangKyAcc;
	
	@Value("${evnspc.api.endpointGotPass}")
	private String endpointGotPass;
	
	@Value("${evnspc.api.endpointResetPass}")
	private String endpointResetPass;
	
	@Value("${evnspc.api.endpointChangePass}")
	private String endpointChangePass;
	
	@Value("${evnspc.api.endpointReconcile}")
	private String endpointReconcile;
	
	@Value("${gateway.routes.notification-paytech.report-bot-id}")
	private int botId;
	
	@Value("${gateway.routes.notification-paytech.report-group-id}")
	private int groupId;
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;

	
	@Autowired
	EvnspcManager evnspcManager;
	
	@Autowired
	ReconcileRequestService reconcileRequestService;
	
	@Autowired
	FTPUtil ftpUtil;
	
	@Autowired
	SendNotificationUtilFacade sendNotificationUtilFacade;

	private BasicHttpBinding_IPaymentServiceStub evnspcService = null;

	OkHttpClient client;
	MediaType mediaType;
	String response;
	String lineSeparator = "\n";
	String transactionCode;
	
	private String GET_PHIEU_THU_TIEN_DIEN = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienDien><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienDien></soapenv:Body></soapenv:Envelope>";
	private String GET_PHIEU_THU_TIEN_CSPK = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienCSPK><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienCSPK></soapenv:Body></soapenv:Envelope>";
	private String GET_PHIEU_THU_TIEN_DV = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetPhieuThuTienDichVu><tem:BankID>BANK_ID</tem:BankID><tem:TransactionCode>TRANSACTION_CODE</tem:TransactionCode><tem:LoaiHDon>LOAI_HOADON</tem:LoaiHDon><tem:LoaiPSinh>LOAI_PS</tem:LoaiPSinh><tem:HoaDonID>HOADON_ID</tem:HoaDonID><tem:SoTien>SO_TIEN</tem:SoTien></tem:GetPhieuThuTienDichVu></soapenv:Body></soapenv:Envelope>";

//	@PostConstruct
//	public void init() throws MalformedURLException, AxisFault {
//		HttpLoggingInterceptor logging = new HttpLoggingInterceptor(
//				new okhttp3.logging.HttpLoggingInterceptor.Logger() {
//
//					@Override
//					public void log(String message) {
//						log.debug(message);
//					}
//
//				});
//
//		logging.setLevel(LEVEL);
//
//		client = new OkHttpClient().newBuilder().connectionPool(new ConnectionPool(30, 5, TimeUnit.MINUTES))
//				.callTimeout(60, TimeUnit.SECONDS).connectTimeout(60, TimeUnit.SECONDS)
//				.readTimeout(60, TimeUnit.SECONDS).addInterceptor(logging).build();
//
//		mediaType = MediaType.parse("text/xml");
//
//		lineSeparator = System.getProperty("line.separator");
//	}

	// xử lý tra cứu nợ cước cho một mã khách hàng
	@Override
	public void authorize() throws Exception {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		String idHoaDon = invoice.getBillId();
		if (Utils.isEmpty(transactionCode) && Utils.isNotEmpty(idHoaDon)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + Utils.formatHoaDonId(idHoaDon);
			invoice.setRefId(transactionCode);
			log.info("transactionCode: " + transactionCode);
		}
		
		// todo check nợ
		GetBillRequest getBillRequest = GetBillRequest.builder()
				.bankid(bankid)
				.maThanhToan(order.getCustomerId())
				.build();
		log.info(">> Execute REQUEST QueryBill SPC: [CustomerId: {} | request: {}]", order.getCustomerId(), mapper.writeValueAsString(getBillRequest));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(getBillRequest, endpointTraCuuNo ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery(order.getCustomerId());
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE QueryBill SPC: [CustomerId: " + order.getCustomerId() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200 && statusCode!= 500) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		// parse dữ liệu
		GetBillResponse getBillResponse = null;
		try {
			getBillResponse = mapper.readValue(jsonResponse, GetBillResponse.class);
		} catch (Exception e) {
			JsonNode rootNode = mapper.readTree(jsonResponse);
			int trangThai = rootNode.get("TRANGTHAI").asInt();
			if (trangThai == 1) {
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
			}else {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi không xác định. StatusCode: " + trangThai);
			}
			
		}
		
		int status = getBillResponse.getTRANGTHAI();
		
		CustomerInfo customerInfo = null;
		if (Utils.isNotEmpty(getBillResponse.getThongTinKhachHang())) {
			customerInfo = getBillResponse.getThongTinKhachHang();
		}
		switch (status) {
		case 0:
			if (customerInfo == null) {
				log.info("customerInfo response null -> Không tìm thấy thông tin mã khách hàng");
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
			}
			
			String customerInfoStr = mapper.writeValueAsString(customerInfo);
			invoice.setRequestAuthorize(getBillRequest.toString());
			invoice.setResponseAuthorize(jsonResponse);
			log.info("getCustomerFeeInfo response -> " + customerInfoStr);

			String address = Utils.isNotEmpty(customerInfo.getAddress()) ? customerInfo.getAddress() : "--";
			invoice.setPayerAddress(address);
			order.setPayerAddress(address);

			String name = Utils.isNotEmpty(customerInfo.getName()) ? customerInfo.getName() : "--";
			String maDvQly = customerInfo.getMaDviQly();
			invoice.setPayerName(name);
			invoice.setPayerId(maDvQly);
			order.setPayerName(name);

			List<BillInfo> billList = customerInfo.getDanhSachHoaDon();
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
							
							lstVO.add(new VO("Mã điện lực", maDvQly, "MADL"));
			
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
						
						lstVO.add(new VO("Mã điện lực", maDvQly, "MADL"));
		
						invoiceDetail.add(lstVO);
					}
				}
			}

			log.info("invoice list response for client: " + mapper.writeValueAsString(invoiceDetail));

			invoice.setAmount(totalAmount);
			
			// check hạn mức
			if(Utils.isNotEmpty(invoice.getId()) && Utils.isProduct(env) && invoiceDetail.size() > 1)
				checkHanMuc();
			
			break;

		case 3:
			// Trạng thái 3: Mã khách hàng bàn giao cho TCT khác
			throw new RestException(MerchantCode.MERCHANT_MADL_INVALID.code, "Mã khách hàng đã được bàn giao cho ĐL khác: " + customerInfo.getMaDviQly());
			
		case 1:
			// Trạng thái 1: Không tồn tại
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		
		case 2:
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code,
					"Không đủ tiền được phép thu / hết hạn mức EVN SPC");
			
		case -1:
			// Trạng thái -1: mã KH sai định dạng/sai valid với điện lực
			throw new RestException(CommonCode.CONFLICT.code, "Lỗi valid. StatusCode: "+status);
			
		default:
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi không xác định. StatusCode: " + status);
		
		}
		
		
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
		log.info(">>Start approve invoice customer_id: " + invoice.getCustomerId());
		
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if(affectedRow < 1) {
			log.info("!! Update Database Failed !!");
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}


		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}

		String billCode = "";
		String idHoaDon = invoice.getBillId();

		log.info("order.getBillData size: " + order.getBillData().size());
		log.info("invoiceDetail size: " + invoiceDetail.size());
		
		// Lấy index chứa hóa đơn hiện tại trong mảng hóa đơn
		List<List<VO>> billData = order.getBillData();
		Integer indexHasBill = null;
		for (int i = 0; i < billData.size(); i++) {
			boolean detected = false;
			List<VO> lstVO = billData.get(i);
			for (VO vo : lstVO) {
				if (vo.getType().equals("BILLID") && vo.getValue().equals(idHoaDon)) {
					detected = true;
					indexHasBill = i;
					break;
				}
			}
			if (detected) {
				break;
			}
		}
		if (indexHasBill == null) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Không lấy được thông tin hóa đơn!");
		}

		List<VO> listVOHasBill = billData.get(indexHasBill);

		// Lấy thông tin loại hóa đơn
		for (VO vo : listVOHasBill) {
			if (vo.getType().equals("BILLCODE")) {
				billCode = vo.getValue();
				break;
			}
		}

		

		transactionCode = invoice.getRefId();
		if (Utils.isEmpty(transactionCode)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + Utils.formatHoaDonId(idHoaDon);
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

		String payDate = DateUtils.formatDateTimeSeperator(new Date());
		
		String[] transactionCodes = new String[] { transactionCode };

		// log lại transactionCode request sang evnspc
		log.info("transactionCode: " + transactionCode);

		String payload = String.format("%s, %s, %s, %s, %s, %s, %s, %s, %s", bankid, invoice.getCustomerId(),
				mapper.writeValueAsString(billCodes), mapper.writeValueAsString(amounts), payDate,
				mapper.writeValueAsString(transactionCodes), kyHieuHoaDon, departCode, daInHD);

		// log lại toàn bộ thông số truyền vào service evnspc
		log.info("payload: " + payload);

		int status = 999;
		String transactionCodeRes = "";
		
		try {
			// todo pay nợ
			PayBillRequest payBillRequest = PayBillRequest.builder()
					.bankid(bankid)
					.maThanhToan(invoice.getCustomerId())
					.kyHieu(billCode)
					.amount(invoice.getAmount())
					.ngayThanhToan(payDate)
					.maGiaoDich(transactionCode)
					.maBoPhanThanhToan(departCode)
					.build();
			log.info(">> Execute REQUEST PayBill SPC: [CustomerId: {} | request: {}]", order.getCustomerId(), mapper.writeValueAsString(payBillRequest));
			
			ResponseEntity<String> responseEntity = evnspcManager.responseEntity(payBillRequest, endpointThanhToan ,HttpMethod.POST);
			String jsonResponse = "";

			// data test
			if (deploy == 1) {
				String emulatorError = TestSpc.emulatorPay(invoice.getCustomerId(), transactionCode, idHoaDon);
				jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

			} else {
				jsonResponse = responseEntity.getBody();
			}

			int statusCode = responseEntity.getStatusCode().value();
			log.info(">> Execute RESPONSE PayBill SPC: [CustomerId: " + order.getCustomerId() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

			if (statusCode != 200) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
			}
			
			PayBillResponse payBillResponse = mapper.readValue(jsonResponse, PayBillResponse.class);
			
			// nếu response về từ evnspc null -> cập nhật pending
			if (payBillResponse == null) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException("099",
						"Nhà cung cấp phản hồi không hợp lệ -> Response from payBillFeesByCustomerCode null");
			}

			status = payBillResponse.getStatus();
			transactionCodeRes = payBillResponse.getMaGiaoDich();
			if (Utils.isEmpty(transactionCodeRes)) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException("099",
						"Nhà cung cấp phản hồi không hợp lệ -> Status hoặc TransactionCode rỗng");
			}

			if (!transactionCodeRes.equals(transactionCode)) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException("099", "Nhà cung cấp phản hồi không hợp lệ -> TransactionCode không khớp");
			}
			
		} catch (Exception e) {
			changeStatus(TransactionStatus.PENDING);
			log.error(e.getMessage(), e);
			throw e;
		}

		switch (status) {
		case 0:
//			if (Utils.isProduct(env))
//				getPhieuThu(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);

			changeStatus(TransactionStatus.APPROVED);
			break;
		case 1:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code,
					"Xóa nợ không thành công, còn hóa đơn của kỳ/tháng trước đó chưa thanh toán");
		case 3:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.INVOICE_PAID);
		case 4:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Xóa nợ không thành công, số tiền thu không đúng với số tiền trên hóa đơn");
		case 5:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code,
					"Xóa nợ không thành công, không đủ tiền được phép thu / hết hạn mức EVN SPC");
		case 7:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Xóa nợ không thành công, Không có quyền thanh toán");
			
		case 6:
		case -1:
		default:
			changeStatus(TransactionStatus.PENDING);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
	}

//	private void getPhieuThu(String transactionCode, String maLoaiDichVu, String idHoaDon, String loaiPS, Long amount)
//			throws IOException {
//		switch (maLoaiDichVu) {
//		case "TD":
//			getPhieuThuTienDien(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
//			break;
//		case "VC":
//			getPhieuThuTienCSPK(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
//			break;
//		default:
//			getPhieuThuTienDichVu(transactionCode, maLoaiDichVu, idHoaDon, loaiPS, amount);
//			break;
//		}
//	}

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
	public void cancel() throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		log.info("Cancel request: " + Utils.getRefundId(invoice.getId()) + " " + invoice.getCustomerId());
		
		String data = invoice.getData();

		JsonNode invoiceDetailNode = mapper.readTree(data);

		String billCode = "";
		int indexHasBill = -1;
		String idHoaDon = invoice.getBillId();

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
		}
		
		String transactionCodeCancel = "CAN" + Utils.uniqueNumeric(10);
		
		RevertBillRequest revertBillRequest = RevertBillRequest.builder()
				.bankid(bankid)
				.maThanhToan(invoice.getCustomerId())
				.kyHieu(billCode)
				.amount(invoice.getAmount())
				.ngayHuyGD(DateUtils.formatDateTimeSeperator(new Date()))
				.maHuyGD(transactionCodeCancel)
				.build();
		log.info(">> Execute REQUEST RevertBill SPC: [CustomerId: {} | request: {}]", invoice.getCustomerId(), mapper.writeValueAsString(revertBillRequest));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(revertBillRequest, endpointHuyGiaoDich ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorCancel(invoice.getCustomerId(), invoice.getBillId(), transactionCodeCancel);
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE RevertBill SPC: [CustomerId: " + invoice.getCustomerId() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		RevertBillResponse revertBillResponse = mapper.readValue(jsonResponse, RevertBillResponse.class);

		if (Objects.isNull(revertBillResponse)) {
			log.info("revertBillResponse response null");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		}
		
		int status = revertBillResponse.getStatus();
		
		int affectedRow = 0;
		switch (status) {
		case 0:
			if (!transactionCodeCancel.equals(revertBillResponse.getMaGiaoDich())) {
				log.info("Không tìm thấy thông tin mã khách hàng");
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
			}
			
			affectedRow = changeStatus(TransactionStatus.REFUNDED);
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			break;
		case 7: // không có quyền hủy 
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Nhà cung cấp response kết quả payment thất bại: (" + status + ") ");
		case 2: // truyền sai số tiền
			throw new RestException(CommonCode.SYSTEM_ERROR.code,
					"Hủy giao dịch thất bại do gateway truyền sai số tiền");
		case 3: // hết thời gian hủy
			throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
		default:
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + status + ") ");
		}
	}

	@Override
	public void inquiry() throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		log.info("Inquiry request OrderId: {}, InvoiceId: {}, CustomerId: {} ", invoice.getOrderId(), invoice.getId(), invoice.getCustomerId());
		if (Utils.isEmpty(invoice.getRefId())) {
			throw new RestException(MerchantCode.INVOICE_NOTFOUND);
		}
		
		InquiryBillRequest inquiryBillRequest = InquiryBillRequest.builder()
				.bankid(bankid)
				.maGiaoDich(invoice.getRefId())
				.MA_DVIQLY(invoice.getPayerId())
				.TU_NGAY(DateUtils.formatDateTimeSeperator(invoice.getCreateDate()))
				//.DEN_NGAY(DateUtils.formatDateTimeSeperator(invoice.getUpdateDate() != null ? invoice.getUpdateDate() : invoice.getCreateDate()))
				.DEN_NGAY(DateUtils.formatDateTimeSeperator(new Date())) 
				.build();
		log.info(">> Execute REQUEST InquiryBill SPC: [CustomerId: {} | request: {}]", order.getCustomerId(), mapper.writeValueAsString(inquiryBillRequest));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(inquiryBillRequest, endpointTraCuuThanhToan ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorInquiry(invoice.getCustomerId(), invoice.getRefId(), invoice.getBillId());
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE InquiryBill SPC: [CustomerId: " + order.getCustomerId() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		InquiryBillResponse inquiryBillResponse = mapper.readValue(jsonResponse, InquiryBillResponse.class);

		if (Objects.isNull(inquiryBillResponse)) {
			log.info("inquiryBillResponse response null | Không tìm thấy thông tin mã khách hàng");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy mã khách hàng");
		}
		
		if (inquiryBillResponse.getTRANGTHAI() != 0) {
			log.info("inquiryBillResponse:  status={}", inquiryBillResponse.getTRANGTHAI());
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Trạng thái != 0");
		}
		
		List<BillInfoTransaction> listPayment = inquiryBillResponse.getLisTransactions();
		
		if(listPayment == null) {
			log.info("listPayment response from EVNSPC null. Verified: " + mapper.writeValueAsString(listPayment));
			changeStatus(TransactionStatus.PENDING);
			return;
		}

		log.info("listPayment response from EVNSPC: " + mapper.writeValueAsString(listPayment));

		if (listPayment.size() < 1) {
			log.info("listPayment response from EVNSPC length = " + listPayment.size() + " -> FAILED");
			changeStatus(TransactionStatus.FAILED);
//			throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND);
			return;
		}
		
		// Cần kiểm tra thêm ngày hủy nữa
		// Chưa kiểm tra đâu
		for (BillInfoTransaction paymentInfo : listPayment) {
			if (String.valueOf(paymentInfo.getIdHdon()).equals(invoice.getBillId()) && invoice.getRefId().equals(paymentInfo.getMaGdich())) {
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
	public void guarantee() throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		
		GuaranteeRequest guaranteeRequest = GuaranteeRequest.builder()
				.bankid(bankid)
				.build();
		
		log.info(">> Execute REQUEST guarantee SPC: [request: {}]", mapper.writeValueAsString(guaranteeRequest));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(guaranteeRequest, endpointGuarantee ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery("");
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE guarantee SPC: [ httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		GuaranteeResponse guaranteeResponse = mapper.readValue(jsonResponse, GuaranteeResponse.class);

		if (Objects.isNull(guaranteeResponse) || guaranteeResponse.getLstGuaranteeInfo().isEmpty()) {
			log.info("revertBillResponse response null");
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Dữ liệu null");
		}
		
		int code = guaranteeResponse.getStatus();
		switch (code) {
		case 0:
			for (GuaranteeInfo guaranteeInfo : guaranteeResponse.getLstGuaranteeInfo()) {
				long tienBaoLanh = guaranteeInfo.getSTIEN_BLANH();
				//long tienDuocThu = guaranteeInfo.getSTIEN_DTH();
				long tienDaThu = guaranteeInfo.getSTIEN_DATHU();
				
				String reportDate = DateUtils.formatDate(new Date(), JConstants.DDMMYYYY);
				
				long percent = (long) (tienDaThu * 100.0 / tienBaoLanh + 0.5);
				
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
				
				GuaranteeData guaranteeData = new GuaranteeData(bankid, "SPC", String.valueOf(tienDaThu), String.valueOf(tienBaoLanh), String.valueOf(percent) + "%", status, reportDate);
				listGuaranteeData.add(guaranteeData);
			}
			break;
			
		default:
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + code + ") ");
		}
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
	
	public RegisterDebtNotificationResponse registerDebtNotification (String customerId) throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		
		// Lấy địa chỉ IP của hệ thống
	    String systemIP = "";
	    try {
	        InetAddress inetAddress = InetAddress.getLocalHost();
	        systemIP = inetAddress.getHostAddress();
	    } catch (UnknownHostException e) {
	        e.printStackTrace();
	    }
		
		RegisterDebtNotificationRequest registerDebtNotificationRequest = RegisterDebtNotificationRequest.builder()
				.bankid(bankid)
				.MA_KHANG(customerId)
				.KHOA_BMAT(customerId)
				.IP(systemIP)
				.build();
		
		log.info(">> Execute REQUEST registerDebtNotification SPC: [CustomerId: {} | request: {}]", customerId, mapper.writeValueAsString(registerDebtNotificationRequest));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(registerDebtNotificationRequest, endpointDangKyTBNo ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorRegister(customerId);
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE registerDebtNotificationRequest SPC: [CustomerId: " + customerId + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		RegisterDebtNotificationResponse registerDebtNotificationResponse = mapper.readValue(jsonResponse, RegisterDebtNotificationResponse.class);

		if (Objects.isNull(registerDebtNotificationResponse) ) {
			log.info("registerDebtNotificationResponse response null");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code);
		}
		
		int status = registerDebtNotificationResponse.getTRANG_THAI();
		
		switch (status) {
		case 0:
			return registerDebtNotificationResponse;
		case 1:
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Customer đã được đăng ký trước đó!!");
		default:
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + status + ") ");
		}
	}
	
	public UnsubscribeDebtNotificationResponse unsubscribeDebtNotification (String customerId) throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		
		// Lấy địa chỉ IP của hệ thống
	    String systemIP = "";
	    try {
	        InetAddress inetAddress = InetAddress.getLocalHost();
	        systemIP = inetAddress.getHostAddress();
	    } catch (UnknownHostException e) {
	        e.printStackTrace();
	    }
		
	    UnsubscribeDebtNotificationRequest unsubscribeDebtNotification = UnsubscribeDebtNotificationRequest.builder()
				.bankid(bankid)
				.MA_KHANG(customerId)
				.KHOA_BMAT(customerId)
				.IP(systemIP)
				.build();
	    
		log.info(">> Execute REQUEST unsubscribeDebtNotification SPC: [CustomerId: {} | request: {}]", customerId, mapper.writeValueAsString(unsubscribeDebtNotification));
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(unsubscribeDebtNotification, endpointHuyTBNo ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery(customerId);
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE unsubscribeDebtNotification SPC: [CustomerId: " + customerId + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		UnsubscribeDebtNotificationResponse unsubscribeDebtNotificationResponse = mapper.readValue(jsonResponse, UnsubscribeDebtNotificationResponse.class);

		if (Objects.isNull(unsubscribeDebtNotificationResponse) ) {
			log.info("registerDebtNotificationResponse response null");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code);
		}
		
		int status = unsubscribeDebtNotificationResponse.getTRANG_THAI();
		
		switch (status) {
		case 0:
			return unsubscribeDebtNotificationResponse;
		case 1:
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Customer đã được hủy trước đó!!");
		default:
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + status + ") ");
		}
	}
	
	public NotifyDebtResponse notifyDebt() throws ProviderPendingResultException, ProviderFailedResultException, RestException, InterruptedException, Exception {
		
	    NotifyDebtRequest notifyDebtRequest = NotifyDebtRequest.builder()
				.bankid(bankid)
				.build();
	    log.info(">> Execute REQUEST notifyDebt SPC: [" + mapper.writeValueAsString(notifyDebtRequest) + "]");
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(notifyDebtRequest, endpointThongBaoNo ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery("");
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE notifyDebt SPC: | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		NotifyDebtResponse notifyDebtResponse = mapper.readValue(jsonResponse, NotifyDebtResponse.class);

		if (Objects.isNull(notifyDebtResponse) ) {
			log.info("notifyDebtResponse response null");
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code);
		}
		
		int status = notifyDebtResponse.getTRANG_THAI();
		
		switch (status) {
		case 0:
			return notifyDebtResponse;
		case 1:
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Customer đã được đăng ký trước đó!!");
		default:
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + status + ") ");
		}
	}
	
	public RegisterAccountResponse registerAccount(RegisterAccountRequest registerAccountRequest) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception {
		
		log.info(">> Execute REQUEST registerAccount SPC: userName: [{}], requestBody: [{}]", registerAccountRequest.getUserName(), mapper.writeValueAsString(registerAccountRequest));
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(registerAccountRequest, endpointDangKyAcc ,HttpMethod.POST);
		
		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery("");
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		log.info(">> Execute RESPONSE registerAccount SPC: [userName: " + registerAccountRequest.getUserName() + " | httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		RegisterAccountResponse notifyDebtResponse = mapper.readValue(jsonResponse, RegisterAccountResponse.class);
		
		// lưu userName & password vào redis
		redisTemplate.opsForValue().set(registerAccountRequest.getUserName(), registerAccountRequest.getPassword());
		
		return notifyDebtResponse;
	}
	
	public ChangePasswordResponse changePass(ChangePasswordRequest changePasswordRequest) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception {
		
		ResponseEntity<String> responseEntity = evnspcManager.responseEntity(changePasswordRequest, endpointChangePass ,HttpMethod.POST);
			
			String jsonResponse = "";

			// data test
			if (deploy == 1) {
				String emulatorError = TestSpc.emulatorQuery("");
				jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

			} else {
				jsonResponse = responseEntity.getBody();
			}

			int statusCode = responseEntity.getStatusCode().value();
			//log.info(">> Execute RESPONSE changePass SPC:  [httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

			if (statusCode != 200) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
			}
			
			ChangePasswordResponse changePasswordResponse = mapper.readValue(jsonResponse, ChangePasswordResponse.class);
			
			return changePasswordResponse;
		}
	
	public ReconcilationFileResponse reconcile(ReconcileRequest reconcileRequest) throws ProviderPendingResultException, ProviderFailedResultException, JsonProcessingException, RestException, InterruptedException, Exception {
		
		// Update pending
		int affectedRow = reconcileRequestService.updateStatus(reconcileRequest.getId(), "099");
		if(affectedRow < 1) {
			log.info("!! Update Database Failed !!");
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		// 1. Lấy file từ FTP
	    byte[] ftpFileBytes = ftpUtil.downloadFromFTP(reconcileRequest.getPathFtp());
	    if (ftpFileBytes == null || ftpFileBytes.length == 0) {
	        throw new FileNotFoundException("Không tải được file từ FTP tại: " + reconcileRequest.getPathFtp());
	    }
	    
	    // 2. Tạo đường dẫn cục bộ giống đường dẫn trên FTP
	    String localFilePath = "/reconcile_spc/" + reconcileRequest.getPathFtp();
	    File localFile = new File(localFilePath);
	    if (!localFile.getParentFile().exists()) {
	        localFile.getParentFile().mkdirs(); // Tạo thư mục nếu chưa tồn tại
	        localFile.createNewFile();
	    }
	    
	    // 3. Lưu file vào đường dẫn tương ứng
	    try (FileOutputStream fos = new FileOutputStream(localFile)) {
	        fos.write(ftpFileBytes);
	    }
		
		ResponseEntity<String> responseEntity = evnspcManager.sendMultipartRequest(localFilePath, bankid, endpointReconcile);

		String jsonResponse = "";

		// data test
		if (deploy == 1) {
			String emulatorError = TestSpc.emulatorQuery("");
			jsonResponse = emulatorError != "" ? emulatorError : responseEntity.getBody();

		} else {
			jsonResponse = responseEntity.getBody();
		}

		int statusCode = responseEntity.getStatusCode().value();
		//log.info(">> Execute RESPONSE changePass SPC:  [httpStatus: " + statusCode + " | " + jsonResponse + "]");	   

		if (statusCode != 200) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + statusCode);
		}
		
		

		ReconcilationFileResponse reconcilationFileResponse = mapper.readValue(jsonResponse, ReconcilationFileResponse.class);
		
		//log.info(">> Thành công: {}, .. Thất bại: {}", reconcilationFileResponse.getTHANHCONG(), reconcilationFileResponse.getTHATBAI().size());
		// cảnh báo telegram
		if (reconcilationFileResponse.getTHATBAI() != null && reconcilationFileResponse.getTHATBAI().size() > 0) {
			
			// Update FAI
			affectedRow = reconcileRequestService.updateStatus(reconcileRequest.getId(), "101");
			if (affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			
			StringBuilder sb = new StringBuilder();
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("⚠️ *Cảnh báo đối soát SPC thất bại ngày:* ⚠️", 30), Utils.getAlignedString(reconcileRequest.getDateReconcilation(), 18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Mã đối soát:",25), Utils.getAlignedString(reconcileRequest.getId(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Điện lực:",25), Utils.getAlignedString(reconcileRequest.getUnit(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Thành công:",25), Utils.getAlignedString(reconcilationFileResponse.getTHANHCONG(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Thất bại:",25), Utils.getAlignedString(String.valueOf(reconcilationFileResponse.getTHATBAI().size()),18)));
			
			sendNotificationUtilFacade.sendTelegramMessage(botId, groupId, sb.toString());
		}
		else if (reconcileRequest.getReloadCount() >= 5) {
			
			StringBuilder sb = new StringBuilder();
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("⚠️ *Cảnh báo đối soát SPC Pending ngày:* ⚠️", 30), Utils.getAlignedString(reconcileRequest.getDateReconcilation(), 18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Mã đối soát:",25), Utils.getAlignedString(reconcileRequest.getId(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Điện lực:",25), Utils.getAlignedString(reconcileRequest.getUnit(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Thành công:",25), Utils.getAlignedString(reconcilationFileResponse.getTHANHCONG(),18)));
			sb.append(String.format("`%s: %s`\n", Utils.getAlignedString("Thất bại:",25), Utils.getAlignedString(String.valueOf(reconcilationFileResponse.getTHATBAI().size()),18)));
			sendNotificationUtilFacade.sendTelegramMessage(botId, groupId, sb.toString());

		}
		else if (reconcilationFileResponse.getTHATBAI() == null || reconcilationFileResponse.getTHATBAI().size() <= 0) {
			// Update Succ
			affectedRow = reconcileRequestService.updateStatus(reconcileRequest.getId(), "100");
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
		}

		return null;
	}
		
	
	
}
