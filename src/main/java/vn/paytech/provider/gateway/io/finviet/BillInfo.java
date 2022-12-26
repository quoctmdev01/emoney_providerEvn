package vn.paytech.provider.gateway.io.finviet;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BillInfo {
	String billId;
	String billName;
	Long amount;
	String period;
}
