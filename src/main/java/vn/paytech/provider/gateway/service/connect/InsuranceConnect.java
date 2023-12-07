package vn.paytech.provider.gateway.service.connect;

import java.util.List;

import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderRequest;
import vn.paytech.provider.gateway.io.insurance.InsuranceOrderResponse;
import vn.paytech.provider.gateway.vo.VO;

public interface InsuranceConnect {

	Provider getProvider();

	Long calculatePremium(InsuranceOrderRequest request);

	InsuranceOrderResponse createPolicy(InsuranceOrderRequest request, Invoice invoice);

	List<VO> getPolicyData(Invoice invoice);

}
