package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class CustomerInfo {

	private String customer_id;
	private String full_name;
	private String gender;
	private String occupation;
	private String date_of_birth;
	private String phone_area_code;
	private String phone_number;
	private String email;
	private Address Address;

}