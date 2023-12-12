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
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CreateCarPolicy;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CreatePolicy;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(Include.NON_NULL)
public class InsuranceOrderRequest {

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

	// ----------------------------------------
	
	@NotBlank(groups = CreatePolicy.class, message = "requestId không hợp lệ")
	@NotBlank(groups = CalculatePremium.class, message = "requestId không hợp lệ.")
	private String requestId;
	
	@NotBlank(groups = CreatePolicy.class, message = "customerName không hợp lệ")
	private String customerName;

	@NotBlank(groups = CreatePolicy.class, message = "address không hợp lệ")
	private String address;

	@NotBlank(groups = CreatePolicy.class, message = "phoneNumber không hợp lệ")
	private String phoneNumber;

	@NotBlank(groups = CreatePolicy.class, message = "email không hợp lệ")
	private String email;

	private String gender;
	
	private String dateOfBirth;
	
	@NotBlank(groups = CreateCarPolicy.class, message = "chassisNumber không hợp lệ")
	private String chassisNumber;

	@NotBlank(groups = CreateCarPolicy.class, message = "engineNumber không hợp lệ")
	private String engineNumber;

	private String plateNumber;

	@NotBlank(groups = CreateCarPolicy.class, message = "origin không hợp lệ")
	private String origin;

	@NotBlank(groups = CreateCarPolicy.class, message = "brand không hợp lệ")
	private String brand;

	@NotBlank(groups = CreateCarPolicy.class, message = "model không hợp lệ")
	private String model;
	
	// ----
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
