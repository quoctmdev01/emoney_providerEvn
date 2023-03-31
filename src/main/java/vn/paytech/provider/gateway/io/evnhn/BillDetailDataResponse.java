package vn.paytech.provider.gateway.io.evnhn;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BillDetailDataResponse {
	private String mgrCode;
    private String billId;
    private String typeBill;
    private String typePS;
    private String custCode;
    private String custName;
    private String custAddr;
    private String year;
    private String month;
    private String period;
    private String serial;
    private String firstDatePeriod;
    private String lastDatePeriod;
    private String debt;
    private String debtTax;
    private String meterNumber;
    private String hoNumber;
    private String consumeElectricity;
    private String firstIndexPeriod;
    private String lastIndexPeriod;
    private String detailPrice;
    private String detailConsumeElectricity;
    private String detailAmount;
    private String paymentMethod;
    private String custPhone;
    private String custSogcs;
}
