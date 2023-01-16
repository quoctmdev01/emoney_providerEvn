package vn.paytech.provider.gateway.transaction;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.ChannelType;
import vn.paytech.provider.gateway.common.JConstants.Status;
import vn.paytech.provider.gateway.common.JConstants.Telco;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.entity.RoutingServiceProvider;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.InvalidDataException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.imedia.MaintainDataTopup;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.*;


@Component
@Scope("prototype")
@Slf4j
public class TopupAction extends CoreInvoice {
	@Override
	public void loadProvider() {
		
		String channel = Utils.isNotEmpty(bean.getOrder().getChannel()) ? bean.getOrder().getChannel().toUpperCase() : ChannelType.DEFAULT.value;
		
		// load mapping service provider
		RoutingServiceProvider routingServiceProvider = routingServiceProviderService.findByServiceProviderAndChannel(bean.getOrder().getServiceProvider(), channel);
		if(routingServiceProvider == null || routingServiceProvider.getProvider() == null) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
		if(!routingServiceProvider.getStatus().equals(Status.ACTIVE.name())) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}
//		String providerNameRouted = routingServiceProvider.getProvider().getName();
		provider = routingServiceProvider.getProvider();
		
		if(provider != null) {
			
			// lấy provider là TOPUP
//			List<Provider> listTopupProvider = providerService.findByIsTopupTrue();
//			if(listTopupProvider.size() == 0) {
//				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
//			}
//			
//			// check service provider do client truyền lên có khớp với provider TOPUP ko
//			Optional<Provider> findProvider = listTopupProvider.stream().filter(o -> o.getName().equalsIgnoreCase(providerNameRouted)).findFirst();
//			if(!findProvider.isPresent()) {
//				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
//			}
//			
//			provider = findProvider.get();
			
//			routing = routingService.findByRoutingAndChannel(bean.getOrder().getServiceCode(), channel);
//			
//			if (routing == null) {
//				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
//			}
//			
//			checkRoutingStatus();
			
		} else {
			// gán theo co theo đầu số
			Telco telco = PhoneUtils.GetTelcoNameBrPrefix(bean.getOrder().getCustomerId());
			
			try {
				// nếu client truyền lên service code thì gán lại telco theo client
				if(Utils.isNotEmpty(bean.getOrder().getServiceCode())) {
					telco = Telco.valueOf(bean.getOrder().getServiceCode());
				}
			} catch (Exception e) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			
			routing = routingService.findByRoutingAndChannel(telco.name(), channel);
			
			if(routing == null && !channel.equalsIgnoreCase(ChannelType.DEFAULT.value)) {
				channel = ChannelType.DEFAULT.value;
				routing = routingService.findByRoutingAndChannel(telco.name(), channel);
			}
			
			if (routing == null) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
			
			checkRoutingStatus();
			
			provider = routing.getProvider();
			if(useBackup) {
				provider = providerService.findOne(12);
			}
			
			if(provider == null) {
				throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
			}
		}
	}
	
	// kiểm tra trạng thái của routing, kiểm tra thời gian bảo trì nếu có
	private void checkRoutingStatus() {
		switch (routing.getStatus()) {
		case ACTIVE:
			// check khoảng thời gian bảo trì
			List<MaintainDataTopup> maintainData = routing.getMaintainData();
			if(maintainData!=null 
					&& maintainData.size() > 0) {
				for (int i = 0; i < maintainData.size(); i++) {
					MaintainDataTopup oneDataMaintain = maintainData.get(i);
					try {
						log.info(new ObjectMapper().writeValueAsString(oneDataMaintain));
					} catch (JsonProcessingException e1) {
						log.error(e1.getMessage());
					}
					String fromStr = oneDataMaintain.getFrom();
					String toStr = oneDataMaintain.getTo();
					if(Utils.isNotEmpty(fromStr) && Utils.isNotEmpty(toStr)) {
						Date from = DateUtils.toDate(fromStr, JConstants.YYYY_MM_DD_HH_mm_ss);
						Date to = DateUtils.toDate(toStr, JConstants.YYYY_MM_DD_HH_mm_ss);
						
						if(DateUtils.checkDate(from, to, new Date())) {
							throw new RestException(MerchantCode.TELCO_MAINTAIN);
						}
					}
				}
			}
			
			break;
		case INACTIVE:
			throw new RestException(MerchantCode.SYSTEM_MAINTAIN);
		case MAINTAIN:
			throw new RestException(MerchantCode.TELCO_MAINTAIN);
		default: // == ACTIVE
			break;
		}
	}
	
	@Override
	public void authorize() throws Exception {
		// TODO Auto-generated method stub
		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());

		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		
		switch (status) {
		case CREATED:
			serviceProvider.doAuthorize();
			invoice = serviceProvider.getInvoice();
			save(invoice);
			break;
		case AUTHORIZED:
			
			break;
		default:
			throw new InvalidDataException("Trạng thái giao dịch không hợp lệ");

		}
	}

	@Override
	public void approve() throws ImediaTopupException, ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
		// TODO Auto-generated method stub
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setRepay(repay);
		serviceProvider.setUseBackup(useBackup);
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setProvider(provider);
		serviceProvider.approve();
		this.setInvoice(serviceProvider.getInvoice());
	}


	@Override
	public void cancel() {
		// TODO Auto-generated method stub
		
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
	public void check() throws Exception {
		// TODO Auto-generated method stub
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(provider.getName()));
		serviceProvider.setOrder(bean.getOrder());
		serviceProvider.setProvider(provider);
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode(JConstants.TOPUP);
		serviceProvider.authorize();

	}

	@Override
	public void inquiry() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getServiceProvider()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("TOPUP");
		serviceProvider.inquiry();
		this.setInvoice(serviceProvider.getInvoice());
	}
}
