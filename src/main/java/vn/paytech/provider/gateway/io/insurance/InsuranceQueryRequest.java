package vn.paytech.provider.gateway.io.insurance;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.PositiveOrZero;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;
import vn.paytech.provider.gateway.common.JConstants.InsuranceProduct;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CalculatePremium;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(Include.NON_NULL)
public class InsuranceQueryRequest {
	
	@NotBlank(groups = CalculatePremium.class, message = "requestId không hợp lệ.")
	private String requestId;

	@NotBlank(groups = CalculatePremium.class, message = "customerId không hợp lệ.")
	private String customerId;

	@NotBlank(groups = CalculatePremium.class, message = "serviceProvider không hợp lệ.")
	private String serviceProvider;

	@NotBlank(groups = CalculatePremium.class, message = "serviceCode không hợp lệ.")
	private String serviceCode;

	@NotBlank(groups = CalculatePremium.class, message = "period không hợp lệ.")
	private String period;

	@NotBlank(groups = CalculatePremium.class, message = "policyStartDate không hợp lệ.")
	private String policyStartDate;

	@PositiveOrZero(groups = CalculatePremium.class, message = "seatsNumber không hợp lệ.")
	private int seatsNumber;

	@PositiveOrZero(groups = CalculatePremium.class, message = "tonnage không hợp lệ.")
	private int tonnage;

	@PositiveOrZero(groups = CalculatePremium.class, message = "paPersonNumber không hợp lệ.")
	private int paPersonNumber;

	@PositiveOrZero(groups = CalculatePremium.class, message = "paPersonAmount không hợp lệ.")
	private long paPersonAmount;

	@NotBlank(groups = CalculatePremium.class, message = "vehicleType không hợp lệ.")
	private String vehicleType;
	
	private long insurancePremium;
	
	private long paPersonPremium;

	@JsonIgnore
	public InsuranceIssuer getInsuranceIssuer() {
		try {
			return InsuranceIssuer.valueOf(serviceProvider);
		} catch (Exception e) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Không tìm thấy nhà cung cấp.");
		}
	}

	@JsonIgnore
	public InsuranceProduct getInsuranceProduct() {
		try {
			return InsuranceProduct.valueOf(serviceCode);
		} catch (Exception e) {
			throw new RestException(CommonCode.REQUEST_INVALID.code, "Không tìm thấy sản phẩm.");
		}
	}

}
