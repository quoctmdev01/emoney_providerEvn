package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseResponse {
	String code;
	String message;
	String reqid;
}
