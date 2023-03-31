package vn.paytech.provider.gateway.io.evnhn;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class DailyPaymentResponse extends BaseResponse {
	List<DailyPaymentDataResponse> data;
}
