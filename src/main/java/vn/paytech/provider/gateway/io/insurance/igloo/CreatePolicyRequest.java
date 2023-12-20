package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class CreatePolicyRequest {
	
	private String product_type;
	private String product_key;
	private String plan_key;
	private String partner_order_id;
	private String coverage_period;
	private String policy_start_date;
	private String partner_order_time;
	private CustomerInfo customer_info;
	private Insured insured;
	private Extension extension;
	
}