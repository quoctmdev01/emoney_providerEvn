package vn.paytech.provider.gateway.io;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApproveOrderRequest {
	private String id;
	private String billId;
	private boolean repay;
	
	public String toString() {
		return "id: " + id + ", repay" + (repay ? "true" : "false");
	}
}
