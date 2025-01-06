package vn.paytech.provider.gateway.io.evnspc.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReconcilationFileResponse {
	
	@JsonProperty("THANHCONG")
	String THANHCONG;
	
	@JsonProperty("TRANG_THAI")
	int TRANG_THAI;

	@JsonProperty("message")
	String message;
	
	@JsonProperty("THATBAI")
	List<Object> THATBAI;
	

}

