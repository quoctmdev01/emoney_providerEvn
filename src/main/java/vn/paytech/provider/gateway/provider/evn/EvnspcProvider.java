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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;

import org.apache.axis.AxisFault;
import org.apache.axis.EngineConfiguration;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.BillInfo;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo;
import org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.PaymentInfo;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;
import org.junit.BeforeClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.tempuri.BasicHttpBinding_IPaymentServiceStub;
import org.tempuri.IPaymentService;
import org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult;
import org.tempuri.PaymentService;
import org.tempuri.PaymentServiceLocator;
import org.tempuri.PaytechServiceLocator;
import org.tempuri.PaytechServiceSoap;
import org.tempuri.PaytechServiceSoapStub;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;

import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class EvnspcProvider extends CoreProvider {

	@Value("${evnspc.enable}")
	private boolean enable;
	
	@Value("${evnspc.url}")
	private String url;
	
	@Value("${evnspc.bankid}")
	private String bankid;

	String response;
	
	private BasicHttpBinding_IPaymentServiceStub evnspcService = null;		
	
	@PostConstruct
	public void init() throws Exception {
		// try soap by webservice client
		if (evnspcService == null) {
			URL oUrl = new URL(url);
			evnspcService = new BasicHttpBinding_IPaymentServiceStub(oUrl, null);
			evnspcService.setTimeout(60000);
		}	
	}

	// hàm tra cứu nợ cước cho một mã khách hàng -> hàm này đã ok với cái soap gen bằng webservice client
	@Override
	public void authorize() {
		if (!enable) {
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
		try {
			log.info("start authorize customerId: " + order.getCustomerId());
			
			// bắt đầu gọi sang evnspc truy vấn thông tin khách hàng và các bills còn nợ
			CustomerInfo customerInfo = evnspcService.getCustomerFeeInfo(bankid, order.getCustomerId());
			
			log.info("response authorize: " + mapper.writeValueAsString(customerInfo));
			
			invoice.setResponseData(mapper.writeValueAsString(customerInfo));
			
			// nếu không có thông tin khác hàng -> throw
			if(customerInfo==null) {
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tìm thấy thông tin mã khách hàng");
			}
			
			// lấy thông tin tên , địa chỉ
			invoice.setPayerName(customerInfo.getName());
			invoice.setPayerAddress(customerInfo.getAddress());
			
			order.setPayerName(customerInfo.getName());
			order.setPayerAddress(customerInfo.getAddress());
			
			// lấy bills
			// nếu ko có bill -> hết nợ
			if(customerInfo.getBills().length < 1) {
				throw new RestException(MerchantCode.INVOICE_PAID, order);
			}
			
			Long totalAmount = 0L;
			
			for(BillInfo billInfo: customerInfo.getBills()) {
				List<VO> lstVO = new ArrayList<VO>();
				totalAmount += billInfo.getAmount();
				lstVO.add(new VO("Số tiền", String.valueOf(billInfo.getAmount()), "CURRENCY"));
				
				String billID = String.valueOf(billInfo.getHoaDonID());
				lstVO.add(new VO("ID HĐ", billID, "BILLID"));
				
				String billCode = billInfo.getBillCode();
				lstVO.add(new VO("Mã HĐ", billCode, "BILLCODE"));
				
				String thang = String.valueOf(billInfo.getMonth());
				String nam = String.valueOf(billInfo.getYear());
				lstVO.add(new VO("Tháng", thang, "Thang"));
				lstVO.add(new VO("Năm", nam, "Nam"));
				
				String dot = billCode.substring(4, 5);
				lstVO.add(new VO("Đợt", dot, "DOT"));
				
				lstVO.add(new VO("Kỳ", billCode.substring(2, 4) + "/" + nam, "KYTT"));
				
				String maLoaiHoaDon = billCode.substring(5, 6);
				lstVO.add(new VO("Loại phát sinh", maLoaiHoaDon, "LoaiPS"));
				
				String maLoaiDichVu = billCode.substring(6, 8);
				lstVO.add(new VO("Loại hóa đơn", maLoaiDichVu, "MaLoaiHD"));
				
				invoiceDetail.add(lstVO);
			}
			
			// xử lý lấy các bill kỳ xa nhất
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
			
			invoice.setStatus(TransactionStatus.AUTHORIZED.name());
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
	}

	// hàm gạch nợ
	@Override
	public void approve() throws Exception {
		log.info("start approve invoice customer_id: " + invoice.getCustomerId());
		
		
		// test
//		String billCodesTest[] = new String[] {"220110TD"};
//		long amountsTest[] = new long[] {123123L};
//		
//		String transactionCodeTest = "IN" + Utils.uniqueNumeric(10) + "123123123";
//		String transactionCodesTest[] = new String[] {transactionCodeTest};
//		
//		Calendar payDateTest = Calendar.getInstance();
//		PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payResult1 =  evnspcService.payBillFeesByCustomerCode(bankid, order.getCustomerId(), billCodesTest, amountsTest, payDateTest, transactionCodesTest, "", order.getChannel().toUpperCase(), "1");
//		
//		String xmlResult = payResult1.get_any()[0].getElementsByTagName("Status").toString();
//		log.info(mapper.writeValueAsString(payResult1.get_any()[0]));
//		log.info(xmlResult);
		
		Calendar tuNgay = Calendar.getInstance();
		tuNgay.add(Calendar.DATE, -1);
		tuNgay.set(Calendar.HOUR, 0);
		tuNgay.set(Calendar.MINUTE, 0);
		tuNgay.set(Calendar.SECOND, 1);
		
		Calendar denNgay = Calendar.getInstance();
		denNgay.add(Calendar.DATE, -1);
		denNgay.set(Calendar.HOUR, 23);
		denNgay.set(Calendar.MINUTE, 59);
		denNgay.set(Calendar.SECOND, 59);
		
		// IN13566868711208703648 - failed
		// IN10693529611208759279 - success
		PaymentInfo[] listPayment = evnspcService.getPaymentInfos(bankid, tuNgay, denNgay, "IN13566868711208703648");
		
		log.info(mapper.writeValueAsString(listPayment));
		
		return;
		
		
//		if (!enable) {
//			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
//		}
//		
//		String data = invoice.getData();
//		log.info(data);
//		
//		String idHoaDon = invoice.getBillId();
//		log.info(idHoaDon);
//		
//		String billCode = null;
//		for(List<VO> invoiceDetailItem: invoiceDetail) {
//			for(VO item: invoiceDetailItem) {
//				if(item.getType().equals("BILLCODE")) {
//					billCode = item.getValue();
//				}
//			}
//		}
//		
//		if(billCode==null) {
//			changeStatus(TransactionStatus.FAILED);
//			throw new RestException(CommonCode.SYSTEM_ERROR);
//		}
//		
//		String transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
//				
//		String billCodes[] = new String[] {billCode};
//		long amounts[] = new long[] {invoice.getAmount()};
//		
//		Calendar payDate = Calendar.getInstance();
//		
//		String transactionCodes[] = new String[] {transactionCode};
//		PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payResult = null;
//		try {
//			// bắt đầu gạch sang evnspc
//			payResult =  evnspcService.payBillFeesByCustomerCode(bankid, order.getCustomerId(), billCodes, amounts, payDate, transactionCodes, "", order.getChannel().toUpperCase(), "1");
//		} catch (Exception e) {
//			// exception này 
//			payResult = null;
//			log.error(e.getMessage(), e);
//		}
//		
//		if(payResult==null) {
//			changeStatus(TransactionStatus.FAILED);
//			throw new RestException(CommonCode.SYSTEM_ERROR); // mã 099 -> pending
//		}
//		
//		log.info(mapper.writeValueAsString(payResult.get_any()));
//		log.info(mapper.writeValueAsString(payResult.get_any2()));
//		
//		changeStatus(TransactionStatus.FAILED);
//		throw new RestException(MerchantCode.MERCHANT_ERROR);
		
		
	}

	
	@Override
	public void parse() throws DOMException, Exception {
		
	}
	
	@Override
	public void cancel() throws IOException, ParseException {
		
		
		
		
//		log.info(response);
	}

	@Override
	public void inquiry() throws IOException {
		
	}
}
