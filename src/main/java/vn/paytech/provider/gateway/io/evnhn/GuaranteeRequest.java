package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GuaranteeRequest extends BaseRequest {
	String bankCode;
	String mgrCode;
	String dateFrom;
	String dateTo;
}
