package vn.paytech.provider.gateway.io.citywork;

import lombok.Data;

@Data
public class ResponseInquiryBill {
	String code;
	String message;
	ResponseData data;
}
