package vn.paytech.provider.gateway.io;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuaranteeData implements Comparable<GuaranteeData> {
	String bankCode;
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

	@Override
	public int compareTo(GuaranteeData other) {
		return this.mgrCode.compareTo(other.mgrCode);
	}
}
