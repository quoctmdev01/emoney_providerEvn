package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class GetPolicyResponse {

	private String product_type;
	private String policy_display_id;
	private String partner_order_id;
	private long end_at;
	private long expire_at;
	private long issued_at;
	private String premium;
	private String product_key;
	private String plan_key;
	private long start_at;
	private String status;
	private String coi_url;
	private String coi_no;
	private CustomerInfo policy_holder;
	private String currency;
	private Extension extension;

}
