package vn.paytech.provider.gateway.io;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvnRevertRequest {
	private String id;
	
	public String toString() {
		return "id: " + id;
	}
}
