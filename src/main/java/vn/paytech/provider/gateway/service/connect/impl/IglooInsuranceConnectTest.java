package vn.paytech.provider.gateway.service.connect.impl;

import java.util.Optional;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.exception.result.FailedResultRestException;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyRequest;
import vn.paytech.provider.gateway.io.insurance.igloo.CreatePolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.Extension;
import vn.paytech.provider.gateway.io.insurance.igloo.GetPolicyResponse;
import vn.paytech.provider.gateway.io.insurance.igloo.IglooResponse;

@Primary
@Component
public class IglooInsuranceConnectTest extends IglooInsuranceConnect {

	boolean check123004;
	boolean check123005;
	boolean check123006;

	@Override
	protected void preCreatePolicy(CreatePolicyRequest requestDto, Invoice invoice) {
		switch (requestDto.getCustomer_info().getPhone_number()) {
		case "355948001":
			requestDto.setCoverage_period(null);
			break;
		case "355948003":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		case "355948004":
			check123004 = !check123004;
			if (check123004) {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY);
			}
			break;
		case "355948005":
			check123005 = !check123005;
			if (check123005) {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY);
			} else {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_RESULT);
			}
		case "355948006":
			check123006 = !check123006;
			if (check123006) {
				throw new FailedResultRestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY);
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
		case "355948002":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		case "355948009":
			response.setCode("12345");
			break;
		default:
			break;
		}
	}

	@Override
	protected void postInquiryPolicy(IglooResponse<GetPolicyResponse> response, Invoice invoice) {
		switch (response != null && response.getData() != null
				? Optional.ofNullable(response.getData().getPolicy_holder().getPhone_number()).orElse("")
				: "") {
		case "355948006":
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		case "355948007":
			response.getData().setPremium("9990999.00");
			break;
		case "355948009":
			response.setCode("12345");
			break;
		default:
			break;
		}
	}

	@Override
	protected void preCalculatePremium(Extension requestDto) {
		switch (requestDto.getSeats_number()) {
		case 33:
			throw new RestException(ProviderCode.PROVIDER_CONNECT_TIMEOUT);
		default:
			break;
		}
	}

}
