package vn.paytech.provider.gateway.io.evnhn;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SearchCustomerDataResponse {
	String custCode;
	String custName;
	String custAddress;
	String custSogcs;
}
