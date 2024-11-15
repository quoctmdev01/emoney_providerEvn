package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DailyPaymentRequest extends BaseRequest {
	
    String bankCode;
    String custCode;
    String billId;
    String transCode;
    String page;
    String dateFrom;
    String dateTo;
        
    public DailyPaymentRequest(String dateFrom, String dateTo, String bankCode, String custCode, String billId, String transCode, String page, long time, int apiAccId, String signature) {
        super(time, apiAccId, signature);
    	this.dateFrom = dateFrom;
        this.bankCode = bankCode;
        this.custCode = custCode;
        this.billId = billId;
        this.transCode = transCode;
        this.page = page;
        this.dateTo = dateTo;
    }
}
