package vn.paytech.provider.gateway.io.citywork;

import lombok.Data;

@Data
public class ResponsePayBill {
	String code;
	String message;
	ResponseData data;
}
