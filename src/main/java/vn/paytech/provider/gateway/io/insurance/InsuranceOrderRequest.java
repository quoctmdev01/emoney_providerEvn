package vn.paytech.provider.gateway.io.insurance;

import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CreateCarPolicy;
import vn.paytech.provider.gateway.io.insurance.igloo.ValidateGroup.CreatePolicy;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(Include.NON_NULL)
public class InsuranceOrderRequest {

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

}
