package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class IglooResponse<T> {
	
	private String message;
	private String code;
	private T data;
	
}
