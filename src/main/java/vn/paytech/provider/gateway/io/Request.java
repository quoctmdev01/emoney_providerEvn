package vn.paytech.provider.gateway.io;

import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Request {
	private Map<String, Object> data;

	public void putData(Object object) {
		this.data = new ObjectMapper().convertValue(object, Map.class);
	}
}
