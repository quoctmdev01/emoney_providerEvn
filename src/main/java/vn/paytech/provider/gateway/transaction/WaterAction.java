/**
 * 
 */
package vn.paytech.provider.gateway.transaction;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Routing;
import vn.paytech.provider.gateway.exception.InvalidDataException;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.service.I18nService;
import vn.paytech.provider.gateway.utils.Utils;

/**
 * @author Admin
 *
 */

@Component
@Scope("prototype")
public class WaterAction extends CoreInvoice {
	static Logger log = LoggerFactory.getLogger(WaterAction.class.getName());
	@Autowired
    I18nService i18n;

	@Override
	public void loadProvider() throws Exception {
		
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
		
		
	}

	@Override
	public void check() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setProvider(provider);
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("WATER");
		serviceProvider.doAuthorize();
		invoice = serviceProvider.getInvoice();
		log.debug("invoice " + invoice);
		
	}

	@Override
	public void authorize() throws ProviderPendingResultException, ProviderFailedResultException, Exception {
		log.info("authorize before" + invoice +", amountInvoice: "+invoice.getAmount());
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		serviceProvider.setServiceCode("WATER");
		switch (status) {
		case CREATED:
			serviceProvider.doAuthorize();
			invoiceDetail = serviceProvider.getInvoiceDetail();
			invoice = serviceProvider.getInvoice();
			invoice.setStatus(TransactionStatus.AUTHORIZED.name());
			log.info("authorize after" + invoice +", amountInvoice: "+invoice.getAmount());
			try {
				Thread.sleep(5000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			save(invoice);
			log.info("authorize after insser" + invoice +", amountInvoice: "+invoice.getAmount());
			try {
				Thread.sleep(5000); // Tạm dừng thực thi trong 180 giây (180000 ms)
			} catch (InterruptedException e) {
				// Xử lý ngoại lệ nếu cần
			}
			break;
		case AUTHORIZED:
			
			break;
		default:
			throw new InvalidDataException("Trạng thái giao dịch không hợp lệ");

		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
		log.info("customerId " + bean.getOrder().getCustomerId() + " init approve invoice: " + invoice);
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		bean.getOrder().setCustomerId(bean.getOrder().getCustomerId().toUpperCase());
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		serviceProvider.setServiceCode("WATER");
		serviceProvider.setDirectApprove(directApprove);
		serviceProvider.setInvoiceDetail(invoiceDetail);
		log.info("customerId " + bean.getOrder().getCustomerId() + " start approve invoice: " + invoice);
		serviceProvider.doApprove();
		log.info("customerId " + bean.getOrder().getCustomerId() + " end approve invoice: " + invoice);
		this.setInvoice(serviceProvider.getInvoice());
		
	}
	
	@Override
	public void inquiry() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getServiceProvider()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("WATER");
		serviceProvider.inquiry();
		invoice = serviceProvider.getInvoice();
		
	}

	@Override
	public void cancel() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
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

}
