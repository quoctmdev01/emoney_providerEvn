package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class BaseRequest {
	int bankid;
	String pass_conn;

	public abstract MultiValueMap <String, String> convertToMultiValueMap();
}
