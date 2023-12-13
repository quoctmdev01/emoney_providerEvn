package vn.paytech.provider.gateway.service.connect.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.exception.result.FailedResultRestException;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyRequest;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.GetPolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.IglooResponse;

@Primary
@Component
public class IglooInsuranceConnectTest extends IglooInsuranceConnect {

	boolean check123004;
	boolean check123006;

	@Override
	protected void preCreatePolicy(CreatePolicyRequest requestDto, Invoice invoice) {
		switch (requestDto.getCustomer_info().getPhone_number()) {
		case "123010":
			requestDto.setCoverage_period(null);
			break;
		case "123001":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		case "123004":
			check123004 = !check123004;
			if (check123004) {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT);
			}
			break;
		case "123005":
			throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT);
		case "123006":
			check123006 = !check123006;
			if (check123006) {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT);
			}
			break;
		default:
			break;
		}
	}

	@Override
	protected void postCreatePolicy(CreatePolicyRequest requestDto, Invoice invoice,
			IglooResponse<CreatePolicyResponse> response) {
		switch (requestDto.getCustomer_info().getPhone_number()) {
		case "123002":
		case "123003":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		default:
			break;
		}
	}

	@Override
	protected void postInquiryPolicy(IglooResponse<GetPolicyResponse> response, Invoice invoice) {
		switch (response.getData().getPolicy_holder().getPhone_number()) {
		case "123006":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		case "123007":
			response.getData().setPremium("9990999.00");
			break;
		default:
			break;
		}
	}

}
