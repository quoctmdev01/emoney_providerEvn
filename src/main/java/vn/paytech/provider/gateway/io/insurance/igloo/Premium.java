package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class Premium {

	private String base_premium;
	private String add_on_premium;
	private String total_premium_include_tax;
	
}
