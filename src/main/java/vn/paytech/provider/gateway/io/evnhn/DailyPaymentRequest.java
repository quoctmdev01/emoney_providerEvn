package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DailyPaymentRequest extends BaseRequest {
	String dateFind;
    String bankCode;
    String custCode;
    String billId;
    String transCode;
    String page;
        
    public DailyPaymentRequest(String dateFind, String bankCode, String custCode, String billId, String transCode, String page, long time, int apiAccId, String signature) {
        super(time, apiAccId, signature);
    	this.dateFind = dateFind;
        this.bankCode = bankCode;
        this.custCode = custCode;
        this.billId = billId;
        this.transCode = transCode;
        this.page = page;
    }
}
