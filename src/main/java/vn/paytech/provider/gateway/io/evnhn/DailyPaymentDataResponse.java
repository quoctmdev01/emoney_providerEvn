package vn.paytech.provider.gateway.io.evnhn;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DailyPaymentDataResponse {
	private String number;
    private String transId;
    private String billId;
    private String custCode;
    private String custAddress;
    private String totalDebt;
    private String status;

    public DailyPaymentDataResponse(String number, String transId, String billId, String custCode, String custAddress, String totalDebt, String status) {
        this.number = number;
        this.transId = transId;
        this.billId = billId;
        this.custCode = custCode;
        this.custAddress = custAddress;
        this.totalDebt = totalDebt;
        this.status = status;
    }
}
