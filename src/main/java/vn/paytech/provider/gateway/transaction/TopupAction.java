package vn.paytech.provider.gateway.transaction;

import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.ChannelType;
import vn.paytech.provider.gateway.common.JConstants.Telco;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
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
		Telco telco = PhoneUtils.GetTelcoNameBrPrefix(bean.getOrder().getCustomerId());
		
		String channel = Utils.isNotEmpty(bean.getOrder().getChannel()) ? bean.getOrder().getChannel().toUpperCase() : ChannelType.DEFAULT.value;
		
		routing = routingService.findByRoutingAndChannel(telco.name(), channel);
		
		if(routing == null && !channel.equalsIgnoreCase(ChannelType.DEFAULT.value)) {
			channel = ChannelType.DEFAULT.value;
			routing = routingService.findByRoutingAndChannel(telco.name(), channel);
		}
		
		if (routing == null) {
			throw new RestException(MerchantCode.MERCHANT_CODE_INVALID);
		}
		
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
		
		provider = routing.getProvider();
		if(useBackup) {
			provider = providerService.findOne(12);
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
		serviceProvider.setServiceCode("TOPUP");
		serviceProvider.authorize();

	}

	@Override
	public void inquiry() throws Exception {
		CoreProvider serviceProvider = (CoreProvider) context.getBean(Utils.getBeanProvider(order.getServiceProvider()));
		serviceProvider.setOrder(order.getVO());
		serviceProvider.setInvoice(invoice);
		serviceProvider.setServiceCode("TOPUP");
		serviceProvider.inquiry();
	}
}
