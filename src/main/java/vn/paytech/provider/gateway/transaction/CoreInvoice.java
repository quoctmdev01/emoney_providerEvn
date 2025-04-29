package vn.paytech.provider.gateway.transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.entity.Routing;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.InvoiceDetailConfig;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.InvoiceRequest;
import vn.paytech.provider.gateway.service.InvoiceService;
import vn.paytech.provider.gateway.service.ProviderService;
import vn.paytech.provider.gateway.service.RoutingService;
import vn.paytech.provider.gateway.service.RoutingServiceProviderService;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;


@Getter
@Setter
@Component
@Scope("prototype")
public abstract class CoreInvoice {
	private static final Logger log = LoggerFactory.getLogger(CoreInvoice.class);
	
	protected Invoice invoice;
	protected Order order;
	Long amount;
	
	@Autowired
	Environment env;
	
	@Autowired
	ObjectMapper mapper;
	
	@Autowired
	protected InvoiceService invoiceService;
	
	@Autowired
	protected RoutingService routingService;
	
	@Autowired
	protected RoutingServiceProviderService routingServiceProviderService;
	
	@Autowired
	protected ProviderService providerService;
	
	protected InvoiceRequest bean;
	
	protected Provider provider;
	protected Routing routing;
	
	protected boolean repay = false;
	protected boolean useBackup = false;
	protected boolean directApprove = false;
	protected boolean kyXaNhat = false;
	
	public List<List<VO>> invoiceDetail = new ArrayList<List<VO>>();
	
	@Autowired
	protected ApplicationContext context;
	
	
	@PostConstruct
	public void init() {
	}

	public CoreInvoice() {

	}

	public void validate() {
	}

	public void loadInvoice() {
		String id = bean.getId();
		invoice = invoiceService.findOne(id);
		if(invoice.getStatus().equals(TransactionStatus.APPROVED.name())) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
		// bean.setAmount(invoice.getAmount());
	}

	public void createInvoice() throws Exception {
		validate();
		doLoadProvider();
		create();
	}
	
	public void doApprove() throws ImediaTopupException, ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
//		loadInvoice();
		validate();
		doLoadProvider();
		approve();
	}
	
	private void create() throws InterruptedException {
		try {
			this.invoice = new Invoice(bean);
			invoice.setBillId(bean.getBillId());
			invoice.setProvider(provider);
			invoice.setStatus(TransactionStatus.CREATED.name());
			invoice.setType(Utils.getTransactionType(this.getClass()));
			save(invoice);
		} catch (DataIntegrityViolationException ex) {
			throw new ProviderFailedResultException("Lỗi trùng key Invoice: Failed");
		}

	}
	
	public Invoice save(Invoice invoice) {
		invoice = invoiceService.save(invoice);
		String id = invoice.getId();
		log.debug("saved " + id);
		return invoice;
	}
	
	public void doCheck() throws Exception {
		log.info("doLoadProvider ====== [" + provider + "]");
		doLoadProvider();
		log.info("check ====== [" + provider + "]");
		check();
	}
	
	public void doCancel() throws Exception {
		doLoadProvider();
		cancel();
	}
	
	public void doLoadProvider() throws Exception {
		loadProvider();
		provider.getInvoiceDetailConfig().stream().distinct().collect(Collectors.toList())
				.sort(Comparator.comparing(InvoiceDetailConfig::getOrders));
	}
	
	public abstract void loadProvider() throws Exception;

	public abstract void check() throws Exception;
	
	public abstract void inquiry() throws Exception;

	public abstract void authorize() throws ProviderPendingResultException, ProviderFailedResultException, Exception;

	public abstract void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, Exception;

	public abstract void cancel() throws Exception;

	public abstract void extend();

	public abstract void settle();

//	public void doTransformByPaymentCycle() throws JsonMappingException, JsonProcessingException {
//		if(Utils.isEmpty(bean.getOrder().getPaymentCycle())) {
//			return;
//		}
//		
//		List<List<VO>> dataTransformed = new ArrayList<List<VO>>();
//		
//		List<List<VO>> data = mapper.readValue(invoice.getData(), new TypeReference<List<List<VO>>>() {});
//		
//		List<List<VO>> dataOrg = new ArrayList(data);
//		
//		String paymentCycle = bean.getOrder().getPaymentCycle();
//		
//		Long amountTransformed = 0L;
//		
////		log.info(mapper.writeValueAsString(data));
//		
//		// reverse list invoice
//		Collections.reverse(data);
//		
////		log.info(mapper.writeValueAsString(data));
//		
//		// tìm phần tử đầu tiên
//		int flag = 0;
//		for(List<VO> billItem: data) {
//			boolean needBreak = false;
//			for(VO item: billItem) {
//				if(item.getType().equals("KYTT") && item.getValue().equals(paymentCycle)) {
//					needBreak = true;
//					break;
//				}
//			}
//			if(needBreak) break;
//			flag++;
//		}
//		
//		// vị trí của item cuối trong list đầu cần lấy dữ liệu đến
//		int index = data.size() - 1 - flag;
//		
//		for(int i = 0; i < dataOrg.size() ; i++) {
//			if(i > index) {
//				break;
//			}
//			dataTransformed.add(dataOrg.get(i));
//		}
//		
//		for(List<VO> billItem: dataTransformed) {
//			for(VO item: billItem) {
//				if(item.getType().equals("CURRENCY")) {
//					amountTransformed += Long.parseLong(item.getValue());
//				}
//			}
//		}
//		
//		log.info(mapper.writeValueAsString(dataTransformed));
//		
//		invoice.setData(mapper.writeValueAsString(dataTransformed));
//		invoice.setAmount(amountTransformed);
//	}
	
	public void doTransformByPaymentCycle() throws JsonMappingException, JsonProcessingException {
	    String paymentCycle = bean.getOrder().getPaymentCycle();
	    if (Utils.isEmpty(paymentCycle)) {
	        return;
	    }

	    // Tách chuỗi "MM/YYYY" ra month và year
	    String[] parts = paymentCycle.split("/");
	    int targetMonth = Integer.parseInt(parts[0]);
	    int targetYear  = Integer.parseInt(parts[1]);

	    // Đọc dữ liệu gốc
	    List<List<VO>> dataOrg = mapper.readValue(
	        invoice.getData(),
	        new TypeReference<List<List<VO>>>() {}
	    );

	    List<List<VO>> dataTransformed = new ArrayList<>();
	    long amountTransformedAcc = 0L;

	    // Lọc các kỳ nhỏ hơn
	    for (List<VO> billItem : dataOrg) {
	        VO cycleVO = null;
	        for (VO v : billItem) {
	            if ("KYTT".equals(v.getType())) {
	                cycleVO = v;
	                break;
	            }
	        }
	        if (cycleVO == null) {
	            continue; // không có trường KYTT, bỏ qua
	        }

	        String[] cparts = cycleVO.getValue().split("/");
	        int month = Integer.parseInt(cparts[0]);
	        int year  = Integer.parseInt(cparts[1]);

	        // Giữ nếu trước kỳ target
	        if (year < targetYear || (year == targetYear && month <= targetMonth)) {
	            dataTransformed.add(billItem);
	        }
	    }

	    // Tính tổng CURRENCY
	    for (List<VO> billItem : dataTransformed) {
	        for (VO v : billItem) {
	            if ("CURRENCY".equals(v.getType())) {
	                amountTransformedAcc += Long.parseLong(v.getValue());
	            }
	        }
	    }

	    // Cập nhật lại invoice
	    invoice.setData(mapper.writeValueAsString(dataTransformed));
	    invoice.setAmount(amountTransformedAcc);

	    log.info("Filtered data (cycles < {}): {}", paymentCycle,
	             mapper.writeValueAsString(dataTransformed));
	}


}
