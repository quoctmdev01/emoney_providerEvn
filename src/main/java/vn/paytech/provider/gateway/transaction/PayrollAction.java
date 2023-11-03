package vn.paytech.provider.gateway.transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Routing;
import vn.paytech.provider.gateway.exception.InvalidDataException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
public class PayrollAction extends CoreInvoice {

	static Logger log = LoggerFactory.getLogger(FinanceAction.class.getName());
	@Autowired
    I18nService i18n;
	
	@Override
	public void loadProvider() {

		// Check table [Router]
		String router = bean.getOrder().getServiceCode().toUpperCase();
		if (!Utils.isNotEmpty(router))
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));

		Routing routing = routingService.findByRouting(router);
		if (routing == null) {
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
		}

		// Check table [Provider]
		String providerName = bean.getOrder().getServiceProvider();
		if (!Utils.isNotEmpty(router))
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));

		provider = providerService.findByName(providerName);
		if (provider == null) {
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
		}

		// Check table [SeraviceCode]
		serviceCode = serviceCodeService.findByProviderIdAndRouter(provider.getId(), router);
		if (serviceCode == null) {
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
		}
		
	}
	
	@Override
	public void check() throws Exception {
		//CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(mapperProvider(bean.getOrder().getType())));
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setProvider(provider);
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode(serviceCode.getServiceId());
		serviceProvider.doAuthorize();
		invoice = serviceProvider.getInvoice();
		log.debug("invoice " + invoice);
	}
	
	@Override
	public void authorize() throws Exception {
		log.info("authorize " + invoice);
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		//serviceProvider.setServiceCode("FINANCE");
		serviceProvider.setServiceCode(serviceCode.getServiceId());
		switch (status) {
		case CREATED:
			serviceProvider.doAuthorize();
			invoiceDetail = serviceProvider.getInvoiceDetail();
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
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		bean.getOrder().setCustomerId(bean.getOrder().getCustomerId().toUpperCase());
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		//serviceProvider.setServiceCode("FINANCE");
		serviceProvider.setDirectApprove(directApprove);
		serviceProvider.setInvoiceDetail(invoiceDetail);
		serviceProvider.setServiceCode(serviceCode.getServiceId());
		log.info("customerId " + bean.getOrder().getCustomerId() + " start approve invoice: " + invoice);
		serviceProvider.doApprove();
		log.info("customerId " + bean.getOrder().getCustomerId() + " end approve invoice: " + invoice);
		this.setInvoice(serviceProvider.getInvoice());
	}

	@Override
	public void cancel() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.guarantee();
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
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getServiceProvider()));
		
		// Check table [SeraviceCode]
		serviceCode = serviceCodeService.findByProviderIdAndRouter(invoice.getProvider().getId(), order.getServiceCode());
		if (serviceCode == null) {
			throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
		}
		serviceProvider.setServiceCode(serviceCode.getServiceId());
		
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		//serviceProvider.setServiceCode("FINANCE");
		serviceProvider.inquiry();
		invoice = serviceProvider.getInvoice();
	}
	
	public void guarantee() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.guarantee();
		BeanUtils.copyProperties(serviceProvider.getOrder(), order);
	}

}
