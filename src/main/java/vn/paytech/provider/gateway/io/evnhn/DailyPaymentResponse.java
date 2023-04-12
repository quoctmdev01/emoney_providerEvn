package vn.paytech.provider.gateway.io.evnhn;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DailyPaymentResponse extends BaseResponse {
	String totalRecord;
	String totalPage;
	List<DailyPaymentDataResponse> data;
}
