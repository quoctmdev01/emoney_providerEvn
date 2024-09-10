package vn.paytech.provider.gateway.io.evncpc.request;

import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.BaseRequest;

@Getter
@Setter
@NoArgsConstructor
public class BankRequest extends BaseRequest {
	String ma_khang;
	String madiemthu;
	String ploai_khang;
	
	
	@Override
	public MultiValueMap<String, String> convertToMultiValueMap() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
