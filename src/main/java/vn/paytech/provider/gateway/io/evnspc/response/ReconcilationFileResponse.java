package vn.paytech.provider.gateway.io.evnspc.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ReconcilationFileResponse {
	
	@JsonProperty("THANHCONG")
	String THANHCONG;
	
	@JsonProperty("TRANG_THAI")
	int TRANG_THAI;

	@JsonProperty("message")
	String message;

}
