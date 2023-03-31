package vn.paytech.provider.gateway.io.evnhn;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SearchCustomerResponse extends BaseResponse {
	List<SearchCustomerDataResponse> data;
}
