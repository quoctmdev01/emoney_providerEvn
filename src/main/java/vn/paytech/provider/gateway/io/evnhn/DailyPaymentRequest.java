package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DailyPaymentRequest extends BaseRequest {
	String dateFrom;
    String dateTo;
    String bankCode;
    String custCode;
    String billId;
        
    public DailyPaymentRequest(String dateFrom, String dateTo, String bankCode, String custCode, String billId, long time, int apiAccId, String signature) {
        super(time, apiAccId, signature);
    	this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.bankCode = bankCode;
        this.custCode = custCode;
        this.billId = billId;
    }
}
