package vn.paytech.provider.gateway.transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JCode.AreaCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Routing;
import vn.paytech.provider.gateway.exception.InvalidDataException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
public class FinvietinternetAction extends CoreInvoice {
	static Logger log = LoggerFactory.getLogger(FinvietinternetAction.class);
	@Autowired
	I18nService i18n;
	
	@Autowired
	ObjectMapper mapper;

	@Override
	public void loadProvider() {
		String customerId = bean.getOrder().getCustomerId().toUpperCase();
		bean.getOrder().setCustomerId(customerId);
		
		Routing routingArea = routingService.findByRouting(bean.getOrder().getAreaCode());
		Routing routing = routingService.findByRouting(bean.getOrder().getServiceCode());
		if (routingArea == null || routing == null) {
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
		}
		
		provider = routing.getProvider();
		if (provider == null) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		
		area = areaService.findByRoutingId(routingArea.getId());
		if (area == null) {
			throw new RestException(AreaCode.AREA_NOT_FOUND);
		}
		
	}

	@Override
	public void check() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(JConstants.FINVIET_INTERNET));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setProvider(provider);
		serviceProvider.setInvoice(invoice);
		serviceProvider.setArea(area);
		serviceProvider.setServiceCode("INTERNET");
		serviceProvider.doAuthorize();
		invoice = serviceProvider.getInvoice();
		log.debug("invoice " + invoice);
	}

	@Override
	public void authorize() throws Exception {
		log.info("authorize " + invoice);
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(JConstants.FINVIET_INTERNET));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		serviceProvider.setArea(area);
		serviceProvider.setServiceCode("INTERNET");
		switch (status) {
		case CREATED:
			serviceProvider.doAuthorize();
			invoice = serviceProvider.getInvoice();
			invoice.setStatus(TransactionStatus.AUTHORIZED.name());
			save(invoice);
			break;
		case AUTHORIZED:

			break;
		default:
			throw new InvalidDataException("Trạng thái giao dịch không hợp lệ");

		}
	}

	@Override
	public void approve() throws Exception {
		log.info("customerId " + bean.getOrder().getCustomerId() + " init approve invoice: " + invoice);
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(JConstants.FINVIET_INTERNET));
		bean.getOrder().setCustomerId(bean.getOrder().getCustomerId().toUpperCase());
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		serviceProvider.setArea(area);
		serviceProvider.setServiceCode("INTERNET");
		serviceProvider.setDirectApprove(directApprove);
		log.info("customerId " + bean.getOrder().getCustomerId() + " start approve invoice: " + invoice);
		serviceProvider.doApprove();
		log.info("customerId " + bean.getOrder().getCustomerId() + " end approve invoice: " + invoice);
		this.setInvoice(serviceProvider.getInvoice());
	}

	@Override
	public void cancel() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(JConstants.FINVIET_INTERNET));
		serviceProvider.setInvoice(invoice);
		serviceProvider.cancel();
	}

	@Override
	public void extend() {
		// TODO Auto-generated method stub

	}

	@Override
	public void settle() {
		// TODO Auto-generated method stub

	}

	@Override
	public void inquiry() throws Exception {
		log.info("Invoice 2 : " + mapper.writeValueAsString(invoice));
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getProviderCode()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		log.info("Invoice 2 customerId: " + invoice.getCustomerId());
		serviceProvider.setServiceCode("INTERNET");
		serviceProvider.inquiry();
	}

}
