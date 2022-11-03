package vn.paytech.provider.gateway.transaction;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.ChannelType;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.imedia.MaintainDataTopup;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
public class TopupdataAction extends CoreInvoice {
	@Override
	public void loadProvider() throws Exception {
		String channel = Utils.isNotEmpty(bean.getOrder().getChannel()) ? bean.getOrder().getChannel().toUpperCase()
				: ChannelType.DEFAULT.value;

		// lấy provider là TOPUP
		List<Provider> listTopupDataProvider = providerService.findByType(JConstants.TOPUP_DATA);
		if (listTopupDataProvider.size() == 0) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}

		// check service provider do client truyền lên có khớp với provider TOPUP ko
		Optional<Provider> findProvider = listTopupDataProvider.stream()
				.filter(
						// filter các item Provider có name == serviceProvider mà client truyền lên
						o -> o.getName().equalsIgnoreCase(bean.getOrder().getServiceProvider())
						).findFirst();
		if (!findProvider.isPresent()) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}

		provider = findProvider.get();

		// serviceCode: Vinaphone_POSTPAID, Viettel_PREPAID
		routing = routingService.findByRoutingAndChannel(bean.getOrder().getServiceCode(), channel);

		if (routing == null) {
			throw new RestException(ProviderCode.PROVIDER_NOT_FOUND);
		}

		checkRoutingStatus();

	}

	//kiểm tra trạng thái của routing, kiểm tra thời gian bảo trì nếu có
	private void checkRoutingStatus() {
		switch (routing.getStatus()) {
		case ACTIVE:
			// check khoảng thời gian bảo trì
			List<MaintainDataTopup> maintainData = routing.getMaintainData();
			if (maintainData != null && maintainData.size() > 0) {
				for (int i = 0; i < maintainData.size(); i++) {
					MaintainDataTopup oneDataMaintain = maintainData.get(i);
					try {
						log.info(new ObjectMapper().writeValueAsString(oneDataMaintain));
					} catch (JsonProcessingException e1) {
						log.error(e1.getMessage());
					}
					String fromStr = oneDataMaintain.getFrom();
					String toStr = oneDataMaintain.getTo();
					if (Utils.isNotEmpty(fromStr) && Utils.isNotEmpty(toStr)) {
						Date from = DateUtils.toDate(fromStr, JConstants.YYYY_MM_DD_HH_mm_ss);
						Date to = DateUtils.toDate(toStr, JConstants.YYYY_MM_DD_HH_mm_ss);

						if (DateUtils.checkDate(from, to, new Date())) {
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
	public void check() throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void inquiry() throws Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void authorize() throws ProviderPendingResultException, ProviderFailedResultException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void approve()
			throws ProviderPendingResultException, ProviderFailedResultException, RestException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	public void cancel() throws Exception {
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

}
