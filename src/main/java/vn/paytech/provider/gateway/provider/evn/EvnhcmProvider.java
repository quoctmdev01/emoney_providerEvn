package vn.paytech.provider.gateway.provider.evn;

import java.rmi.RemoteException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;
import javax.xml.rpc.holders.StringHolder;
import javax.xml.soap.Node;

import org.apache.axis.message.MessageElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.tempuri.BankCheckConfirmResponseBankCheckConfirmResult;
import org.tempuri.BankRequestResponseBankRequestResult;
import org.tempuri.PaytechServiceLocator;
import org.tempuri.PaytechServiceSoap;
import org.w3c.dom.NodeList;

import com.fasterxml.jackson.core.JsonProcessingException;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.InvoiceDetailConfig;
import vn.paytech.provider.gateway.exception.InvoiceProcessingException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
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
		
		if (Utils.isNotEmpty(invoice.getId())) 
			changeStatus(TransactionStatus.AUTHORIZED);
		// log.debug(mapper.writeValueAsString(evnData));
	}

	@Override
	public void approve() throws Exception {
		customerId = order.getCustomerId();
		try {
			this.loadData();
			String billID = invoice.getBillId();
			
			log.info("order.getBillData size: " + order.getBillData().size());
			log.info("invoiceDetail size: " + invoiceDetail.size());
			
//			if(invoiceDetail.size() != order.getBillData().size()) {
//				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
//			}

			// for testing
			// if(customerId.equals("PE15000250218") || customerId.equals("PE15000306837"))
			// {
			// changeStatus(TransactionStatus.APPROVED);//190310
			// return;
			// }

//			if (Utils.isNotProduct(env)) {
//				changeStatus(TransactionStatus.APPROVED);
//				return;
//			}

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(new Date());
			calendar.add(Calendar.HOUR_OF_DAY, 7);
			log.info("EVN HCM approve() begin:" + "customerId:=" + customerId + "; " + "billID:=" + billID + "; amount:= " + invoice.getAmount());
			int result = soaphcm.bankConfirm(customerId, billID, invoice.getAmount(), calendar, invoice.getId(),
					invoice.getId(), diemthu, 28, new StringHolder(""), bankid, token);
			invoice.setResponseDate(new Date());
			invoice.setResponseData(String.valueOf(result));
			if (result == 2 || result == 3) {
				BankCheckConfirmResponseBankCheckConfirmResult bankCheck = soaphcm.bankCheckConfirm(bankid, customerId,
						invoice.getId(), token);
				log.info(mapper.writeValueAsString(bankCheck));
//				changeStatus(TransactionStatus.PROCESSING);
//				throw new InvoiceProcessingException(i18n.msg("merchant_transaction_pending"));
				
				changeStatus(TransactionStatus.PENDING);
//				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT);
				throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
			} else if (result == 1) {
				changeStatus(TransactionStatus.FAILED);
				throw new NotFoundInvoiceException(i18n.msg("merchant_error"));
			}
			changeStatus(TransactionStatus.APPROVED);
			log.info("EVN HCM approve() end:" + "customerId:=" + customerId + "; " + "billID:=" + billID);
			return;
		} catch (RemoteException ex) {
			log.info(ex.getMessage(), ex);
			changeStatus(TransactionStatus.PENDING);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, 9999));
		} catch (Exception ex) {
			log.info("EVN HCM approve() Exception " + customerId + ": " + ex.getMessage(), ex);
			throw new Exception();
		}
	}

	@Override
	public void cancel() throws RemoteException {
		log.info("EVN HCM refund() begin:" + "customerId:=" + invoice.getCustomerId() + "; " + "billID:="
				+ invoice.getBillId() + "; amount:= " + invoice.getAmount() + "; invoiceId:=" + invoice.getId()+ "; bankid:=" + bankid);
		
		int result = soaphcm.bankCancel(invoice.getCustomerId(), invoice.getBillId(), invoice.getAmount(),
				invoice.getId(), bankid, token);
		
		log.info("EVN HCM refund() status:" + result);
		if (result != 0)
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Lỗi nhà cung cấp trả kết quả hủy giao dịch thất bại. Mã lỗi: " + String.valueOf(result));
		
		changeStatus(TransactionStatus.REFUNDED);
	}

	private void loadData() throws RemoteException, JsonProcessingException {
		log.info("loading Data " + customerId);
//		evnData.clear();
		evnData = new ArrayList<Map<String, Object>>();
		if (customerId.length() != 13) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code,
					i18n.msg("evnhcm_customer_must_equal_to_13_characters"));
		}

//		if (!customerId.startsWith("PE")) {
//			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code,
//					i18n.msg("evnhcm_customer_invalid_format"));
//		}

		BankRequestResponseBankRequestResult response = soaphcm.bankRequest(customerId, diemthu, bankid, token);

		log.info("response soaphcm: " + mapper.writeValueAsString(response));

		MessageElement me = response.get_any()[1];
		if (!me.hasChildNodes()) {
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
//			throw new RestException(MerchantCode.INVOICE_PAID);
//			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_paid"));
		}
		NodeList nodeList = ((Node) me.getChildElements().next()).getChildNodes();
		long amount = 0;
//		if (nodeList.getLength() <= 1) {
//			throw new RestException(MerchantCode.INVOICE_PAID);
////			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_paid", customerId));
//		}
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
		}
		
		if (nodeList.getLength() <= 1) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}


		blockIfWrongMaKh();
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
		// TODO Auto-generated method stub
		VO detail;
		String maDL = "";

		for (int i = 0; i < evnData.size(); i++) {
			if (i == 0) // pass customer info
			{
				MaKh = (String) evnData.get(i).getOrDefault("MaKh", "");
				maDL = (String) evnData.get(i).getOrDefault("MaDL", "");
				invoice.setPayerAddress((String) evnData.get(i).getOrDefault("DiaChiKH", ""));
				invoice.setPayerName((String) evnData.get(i).getOrDefault("TenKH", ""));
				invoice.setPayerId(maDL);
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
				
				if(type.equals("KYTT")) {
					String tuNgay = (String) evnData.get(i).getOrDefault("TuNgay", "");
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern(JConstants.yyyyMMddTHHmmssXXX);
					LocalDateTime dateTime = LocalDateTime.parse(tuNgay, formatter);
//					String nam = String.valueOf(dateTime.getYear());
					

//					String nam = (String) evnData.get(i).getOrDefault("Nam", "");


					String nam = (String) evnData.get(i).getOrDefault("Nam", "");
					if(nam.length() < 3) {
						nam = "20" + nam;
					}

					
					String thang = (String) evnData.get(i).getOrDefault("Thang", "");
					
					if(thang.length() < 2) {
						thang = "0" + thang;
					}
					
					data = thang + "/" + nam;
				}
				
				if(type.equals("MADL")) {
					data = maDL;
				}
				
				detail = new VO(key, data, type); // Mã hóa đơn
				invoice.add(detail);
			}
			invoiceDetail.add(invoice);
		}

	}

	@Override
	public void inquiry() throws Exception {
		
		try {
			log.info("EVN HCM inquiry() begin: customerId:={}, customerId:={}, customerId:={}, customerId:={}", bankid, invoice.getCustomerId(), invoice.getId(), token );

			BankCheckConfirmResponseBankCheckConfirmResult response = soaphcm.bankCheckConfirm(bankid, invoice.getCustomerId(), invoice.getId(), token);

			log.info("response soaphcm: " + mapper.writeValueAsString(response));

			MessageElement me = response.get_any()[1];
			if (!me.hasChildNodes()) {
				changeStatus(TransactionStatus.FAILED);
				log.info("EVN HCM inquiry RESPONSE orderId: {} Giao dịch thất bại", invoice.getOrderId());
				return;
			}
			NodeList nodeList = ((Node) me.getChildElements().next()).getChildNodes();
			long amount = 0;
			String maKh = "";
			String maGiaoDich = "";
			String maHoaDon = "";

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
						if (nodeDetail.getNodeName().equalsIgnoreCase("MaKH")) {
							maKh = nodeDetail.getValue();
						}
						if (nodeDetail.getNodeName().equalsIgnoreCase("MaGiaoDich")) {
							maGiaoDich = nodeDetail.getValue();
						}
						if (nodeDetail.getNodeName().equalsIgnoreCase("HoaDonID")) {
							maHoaDon = nodeDetail.getValue();
						}
					}
				}
			}
			
			if (maKh.equalsIgnoreCase(invoice.getCustomerId()) 
					&& maGiaoDich.equalsIgnoreCase(invoice.getId())
					&& maHoaDon.equalsIgnoreCase(invoice.getBillId()) 
					&& amount == invoice.getAmount()) {
				
				changeStatus(TransactionStatus.APPROVED);
			} else {
				log.info("EVN HCM inquiry() ordierId {} Dữ liệu trả về không chính xác ", invoice.getOrderId());
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			return;
			
		} catch (RemoteException ex) {
			log.info(ex.getMessage(), ex);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, 9999));
		} catch (Exception ex) {
			log.info("EVN HCM inquiry() Exception " + customerId + ": " + ex.getMessage(), ex);
			throw new Exception();
		}

	}

}
