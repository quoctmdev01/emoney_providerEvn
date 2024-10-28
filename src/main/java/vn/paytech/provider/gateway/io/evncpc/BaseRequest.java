package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class BaseRequest {
	String pbankid;
	String pass_conn;

	public abstract MultiValueMap <String, String> convertToMultiValueMap();
}
