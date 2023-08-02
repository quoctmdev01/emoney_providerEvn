package vn.paytech.provider.gateway.io.evncpc;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseRequest {
	int bankid;
	String pass_conn;
}
