package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SearchCustomerRequest extends BaseRequest {
	String custName;
	String custCode;
	String custAddress;
	String custSogcs;
	int maxResult = 50;
}
