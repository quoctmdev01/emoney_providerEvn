package vn.paytech.provider.gateway.io.evnhn;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DoPaymentDataResponse {
	String transId;
	String paymentDate;
}
