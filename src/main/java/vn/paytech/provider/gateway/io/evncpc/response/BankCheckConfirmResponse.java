package vn.paytech.provider.gateway.io.evncpc.response;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.Data;

@Getter
@Setter
@NoArgsConstructor
public class BankCheckConfirmResponse {

	private String status;
	private int statuscode = 9999;
	private String message;
	private List<Data> data;

}
