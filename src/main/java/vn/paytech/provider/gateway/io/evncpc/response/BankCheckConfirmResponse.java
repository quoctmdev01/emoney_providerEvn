package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.DataResponse;

@Getter
@Setter
@NoArgsConstructor
public class BankCheckConfirmResponse {

	private String status;
	private int statuscode;
	private String message;
	private DataResponse data;

}
