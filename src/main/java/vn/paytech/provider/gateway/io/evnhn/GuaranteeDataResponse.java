package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GuaranteeDataResponse {
	String bankCode;
	String mgrCode;
	String debtAmount;
	String guaranteeAmount;
	String rate;
	String status;
	String reportDate;
}
