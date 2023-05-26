package vn.paytech.provider.gateway.io;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EvnPaymentData {
	String transId;
	String billId;
	String customerId;
	String amount;
	String maDviQly;
	String bankId;
	String transCancelId;
	String transDate;
	String transCancelDate;
	String customerName;
	String customerAddress;
	String period;
	String month;
	String year;
	String billType;
	
	public EvnPaymentData() {
		
	}
	
	public EvnPaymentData(String transId, String billId, String customerId, String amount) {
        this.transId = transId;
        this.billId = billId;
        this.customerId = customerId;
        this.amount = amount;
    }
}
