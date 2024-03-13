package vn.paytech.provider.gateway.provider;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.InvoiceCancel;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.entity.ServiceCode;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.service.InvoiceCancelService;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.vo.InvoiceVO;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.VO;

@Getter
@Setter
@Component
@Scope("prototype")
public abstract class CoreProvider {
	private static final Logger log = LoggerFactory.getLogger(CoreProvider.class);
	
	@Autowired
	protected ApplicationContext context;
	
	@Autowired
	protected ObjectMapper mapper;
	
	@Autowired
	public I18nService i18n;
	
	protected Invoice invoice;
	
	protected InvoiceCancel invoiceCancel;
	
	@Autowired
	protected InvoiceService invoiceService;
	
	@Autowired
	protected InvoiceCancelService invoiceCancelService;
	
	@Value("${mockup.url-mock-60s:http://localhost:9090/provider-gw/api/mockup/wait-60s}")
	protected String urlMockup60s;
	
	protected OrderVO order;
	
	protected String serviceCode;
	
	protected ServiceCode serviceCodeObj;
	
	protected Provider provider;
	
	protected HashMap<String, String> mappedService = new HashMap<String, String>();
	
	public List<List<VO>> invoiceDetail = new ArrayList<List<VO>>();
	
	@Autowired
	protected Environment env;
	
	public boolean repay = false;
	public boolean useBackup = false;
	public boolean directApprove = false;
	public String providerName;
	protected String failedReason;
	
	public boolean needRetryTask = false;
	
	protected List<GuaranteeData> listGuaranteeData = new ArrayList<>();
	
	public abstract void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception;
	public abstract void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception;
	public abstract void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception;
	public abstract void cancel() throws RemoteException, Exception;
	public abstract void inquiry() throws NoSuchAlgorithmException, IOException, Exception;
	
	public void validate() {
//		invoiceDetail.clear();
	}
	
	public void doAuthorize() throws Exception {
		validate();
		authorize();
		parse();
//		if(invoiceDetail.size() == 0) {
//			VO voAmount = new VO("Số tiền", invoice.getAmount().toString(), "CURRENCY"); 
//			VO voBillId = new VO("Mã hóa đơn", invoice.getBillId(), "BILLID");
//			List<VO> list = new ArrayList<VO>();
//			list.add(voAmount);
//			list.add(voBillId);
//			invoiceDetail.add(list);
//		}
		
//		for(List<VO> listVO: invoiceDetail) {
//			for(VO vo: listVO) {
//				if(vo.getType().equals("BILLID") && vo.getValue().equals(invoice.getBillId())) {
//					invoice.setData(mapper.writeValueAsString(invoiceDetail));
//				}
//			}
//		}
		if(invoiceDetail.size() > 0)
			invoice.setData(mapper.writeValueAsString(invoiceDetail));
	}
	
	public void doCheck() throws Exception {
		validate();
		authorize();
		parse();
//		if(invoiceDetail.size() == 0) {
//			VO voAmount = new VO("Số tiền", invoice.getAmount().toString(), "CURRENCY"); 
//			VO voBillId = new VO("Mã hóa đơn", invoice.getBillId(), "BILLID");
//			List<VO> list = new ArrayList<VO>();
//			list.add(voAmount);
//			list.add(voBillId);
//			invoiceDetail.add(list);
//		}
//		for(List<VO> listVO: invoiceDetail) {
//			for(VO vo: listVO) {
//				if(vo.getType().equals("BILLID") && vo.getValue().equals(invoice.getBillId())) {
//					invoice.setData(mapper.writeValueAsString(invoiceDetail));
//				}
//			}
//		}
		invoice.setData(mapper.writeValueAsString(invoiceDetail)); 
	}

	public void doApprove() throws Exception {
		validate();
		approve();
	}

//	public void doSettle() throws Exception {
//		settle();
//	}

	public void doCancel() throws Exception {
		validate();
		cancel();
	}
	
	public int changeStatus(TransactionStatus status) {
		return changeStatus(status.name());
	}
	public int changeStatus(String status) {
		return changeStatus(TransactionStatus.valueOf(status), invoice.getStatus() + " => " + status);
	}
	public int changeStatus(TransactionStatus status, String message) {
		invoice.setContent(message);
		invoice.setStatus(status.name());
		log.info("changeStatus invoice to: "+status.name()+". invoice id : " + invoice.getId());
		//int affected_row = invoiceService.updateStatus(invoice.getId(), status.name(), message, invoice.getRefId(), invoice.getRequestIdApprove());
		
		int affected_row = invoiceService.updateStatusByInvoice(invoice);
		
		log.info("changeStatus invoice to: "+status.name()+". invoice id : " + invoice.getId() + ", affected_row: " + affected_row);
		
		return affected_row;
	}

	public int changeStatus(String status, String content) {
		return changeStatus(TransactionStatus.valueOf(status), content);
	}
	
	public abstract void guarantee() throws JsonProcessingException, RemoteException;
	public EvnPaymentResponse payments(String fromDate, String toDate, String page) throws JsonMappingException {
		return null;
		
	}
	
	
	public int changeStatusCancel(TransactionStatus status) {
		return changeStatusCancel(status.name());
	}
	public int changeStatusCancel(String status) {
		return changeStatusCancel(TransactionStatus.valueOf(status), invoiceCancel.getStatus() + " => " + status);
	}
	public int changeStatusCancel(TransactionStatus status, String message) {
		invoiceCancel.setContent(message);
		invoiceCancel.setStatus(status.name());
		invoiceCancel.setUpdateDate(new Date());
		log.info("changeStatus invoiceCancel to: "+status.name()+". invoiceCancel id : " + invoice.getId());
		
		int affected_row = invoiceCancelService.updateStatusByInvoiceCancel(invoiceCancel);
		
		log.info("changeStatus invoiceCancel to: "+status.name()+". invoiceCancel id : " + invoiceCancel.getId() + ", affected_row: " + affected_row);
		
		return affected_row;
	}

	public int changeStatusCancel(String status, String content) {
		return changeStatus(TransactionStatus.valueOf(status), content);
	}
	
}