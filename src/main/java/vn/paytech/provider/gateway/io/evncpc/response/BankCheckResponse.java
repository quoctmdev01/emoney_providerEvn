package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankCheckResponse {

	private String status;
	private int statuscode;
	private String message;

}
