package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckTransResponse {
	String code;
	String message;
	String reqid;
	Trans trans;
}
