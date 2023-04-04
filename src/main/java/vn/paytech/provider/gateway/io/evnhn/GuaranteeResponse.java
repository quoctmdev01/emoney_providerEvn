package vn.paytech.provider.gateway.io.evnhn;

import lombok.Setter;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class GuaranteeResponse extends BaseResponse {
	List<GuaranteeDataResponse> data;
}
