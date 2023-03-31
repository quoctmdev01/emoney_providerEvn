package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class RevertRequest extends BaseRequest {
	String custCode;
    String bankCode;
    String transId;
    String transCancelCode;
    String cancelDate;
    
    public RevertRequest(String custCode, String bankCode, String transId, String transCancelCode, String cancelDate, long time, int apiAccId, String signature) {
        super(time, apiAccId, signature);
    	this.custCode = custCode;
        this.bankCode = bankCode;
        this.transId = transId;
        this.transCancelCode = transCancelCode;
        this.cancelDate = cancelDate;
    }
}
