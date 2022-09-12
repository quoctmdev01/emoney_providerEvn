package vn.paytech.provider.gateway.vo;

import java.io.Serializable;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceDetailVO implements Serializable{
	private String customerId;
	private String payerPhone;
	private String payerName;
	private String payerAddress;
	private List<List<VO>> detail;
	
	public String toString() {
		return "customerId [" + this.customerId + "] [" + this.payerPhone + ", " + this.payerName + ", "
				+ this.payerAddress + "[" + detail + "]";
	}

	
}
