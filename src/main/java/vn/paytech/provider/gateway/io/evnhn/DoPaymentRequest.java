package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DoPaymentRequest extends BaseRequest {
	String mgrCode;
    String custCode;
    String bankCode;
    String transCode;
    String amount;
    String paymentDate;
    String postType;
    String billId;

    public DoPaymentRequest(String mgrCode, String custCode, String bankCode, String transCode, String amount, String paymentDate, String postType, String billId, long time, int apiAccId, String signature) {
    	super(time, apiAccId, signature);
    	this.mgrCode = mgrCode;
        this.custCode = custCode;
        this.bankCode = bankCode;
        this.transCode = transCode;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.postType = postType;
        this.billId = billId;
    }
}
