package vn.paytech.provider.gateway.io.evnhn;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BaseResponse {
	long time;
	String code;
	String message;
	String signature;
}
