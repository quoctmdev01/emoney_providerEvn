package vn.paytech.provider.gateway.io.evnhn;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BillDetailRequest extends BaseRequest {
	String mgrCode;
	String custCode;
	String billId;
	String bankCode;
}
