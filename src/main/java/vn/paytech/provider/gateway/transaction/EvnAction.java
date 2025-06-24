package vn.paytech.provider.gateway.transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.ChannelType;
import vn.paytech.provider.gateway.common.JConstants.Status;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Routing;
import vn.paytech.provider.gateway.entity.RoutingServiceProvider;
import vn.paytech.provider.gateway.exception.InvalidDataException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
public class EvnAction extends CoreInvoice {
	static Logger log = LoggerFactory.getLogger(EvnAction.class.getName());
	@Autowired
    I18nService i18n;
	
	@Value("${evncpc.sub_plus}")
	private String sub_plus;
	
	@Override
	public void loadProvider() {
		if(Utils.isEmpty(bean.getOrder().getServiceProviderRequest())) {
			String customerId = bean.getOrder().getCustomerId().toUpperCase();
			bean.getOrder().setCustomerId(customerId);
			
			// Cập nhật đầu mã PB18 về CPC quản lý
			String subCustomerId = customerId.substring(0, 4);
			if (!sub_plus.contains(subCustomerId)) {
				subCustomerId = customerId.substring(0, 2);
			}
			
			Routing routing = routingService.findByRouting(subCustomerId);
			if (routing == null) {
				throw new NotFoundInvoiceException(i18n.msg("evnhcm_customer_invalid_format"));
			}
			provider = routing.getProvider();
		} else {

		
			String channel = Utils.isNotEmpty(bean.getOrder().getChannel()) ? bean.getOrder().getChannel().toUpperCase() : ChannelType.DEFAULT.value;
			
			// load mapping service provider
			RoutingServiceProvider routingServiceProvider = routingServiceProviderService.findByServiceProviderAndChannel(bean.getOrder().getServiceProvider(), channel);
			if(routingServiceProvider == null || routingServiceProvider.getProvider() == null) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			if(!routingServiceProvider.getStatus().equals(Status.ACTIVE.name())) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			provider = routingServiceProvider.getProvider();
			
			String customerId = bean.getOrder().getCustomerId().toUpperCase();
			bean.getOrder().setCustomerId(customerId);
			
			// Cập nhật đầu mã PB18 về CPC quản lý
			String subCustomerId = customerId.substring(0, 4);
			if (!sub_plus.contains(subCustomerId)) {
				subCustomerId = customerId.substring(0, 2);
			}

			Routing routing = routingService.findByRouting(subCustomerId);
			
			if(routing.getProvider()==null) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			bean.getOrder().setServiceCode(routing.getProvider().getName());
		}
		
	}
	
	@Override
	public void check() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setProvider(provider);
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("EVN");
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
		serviceProvider.setServiceCode("EVN");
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
		serviceProvider.setServiceCode("EVN");
		serviceProvider.setDirectApprove(directApprove);
		serviceProvider.setInvoiceDetail(invoiceDetail);
		log.info("customerId " + bean.getOrder().getCustomerId() + " start approve invoice: " + invoice);
		serviceProvider.doApprove();
		log.info("customerId " + bean.getOrder().getCustomerId() + " end approve invoice: " + invoice);
		this.setInvoice(serviceProvider.getInvoice());
	}

	@Override
	public void cancel() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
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
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getServiceProvider()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("EVN");
		serviceProvider.inquiry();
		invoice = serviceProvider.getInvoice();
	}

}
