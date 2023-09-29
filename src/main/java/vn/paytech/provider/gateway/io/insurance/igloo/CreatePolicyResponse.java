package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class CreatePolicyResponse {

	private String policy_id;
	private String partner_order_id;

}
