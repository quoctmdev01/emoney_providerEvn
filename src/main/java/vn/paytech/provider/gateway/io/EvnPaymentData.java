package vn.paytech.provider.gateway.io;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvnPaymentData {
	String transId;
	String billId;
	String customerId;
	String amount;
	
	public EvnPaymentData(String transId, String billId, String customerId, String amount) {
        this.transId = transId;
        this.billId = billId;
        this.customerId = customerId;
        this.amount = amount;
    }
}
