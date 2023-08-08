package vn.paytech.provider.gateway.io;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GuaranteeData {
	String bankCode;
	String name;
	String mgrCode;
	String debtAmount;
	String guaranteeAmount;
	String rate;
	String status;
	String reportDate;
	
	public GuaranteeData(String bankCode, String mgrCode, String debtAmount, String guaranteeAmount, String rate, String status, String reportDate) {
		this.mgrCode = mgrCode;
		this.bankCode = bankCode;
		this.debtAmount = debtAmount;
		this.guaranteeAmount = guaranteeAmount;
		this.rate = rate;
		this.status = status;
		this.reportDate = reportDate;
	}
}
