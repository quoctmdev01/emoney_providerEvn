package vn.paytech.provider.gateway.io.evnhn;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(Include.NON_NULL)
public class GetBillDataResponse {
	private String mgrCode;
    private String custCode;
    private String billId;
    private String totalAmount;
    private String custName;
    private String custAddress;
    private String custSogcs;
    private String custType;
    private String custPeriodDate;
    private String month;
    private String year;
    private String period;
    
    private String firstDatePeriod;
    private String lastDatePeriod;
    private String meterNumber;
    private String hoNumber;
    private String consumeElectricity;
    private String firstIndexPeriod;
    private String lastIndexPeriod;
    private String detailPrice;
    private String detailConsumeElectricity;
    private String detailAmount;
    private String custPhone;

    public GetBillDataResponse(String mgrCode, String custCode, String billId, String totalAmount, String custName, String custAddress, String custSogcs, String custType, String custPeriodDate, String month, String year, String period) {
        this.mgrCode = mgrCode;
        this.custCode = custCode;
        this.billId = billId;
        this.totalAmount = totalAmount;
        this.custName = custName;
        this.custAddress = custAddress;
        this.custSogcs = custSogcs;
        this.custType = custType;
        this.custPeriodDate = custPeriodDate;
        this.month = month;
        this.year = year;
        this.period = period;
    }
	
}
