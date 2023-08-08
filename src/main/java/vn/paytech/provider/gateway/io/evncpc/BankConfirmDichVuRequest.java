package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankConfirmDichVuRequest extends BankConfirmRequest {
	String ma_dviqly;
	String loai_hdon;
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = super.convertToMultiValueMap();
        
        map.add("ma_dviqly", this.ma_dviqly);
        map.add("loai_hdon", this.loai_hdon);
        
        return map;
    }
}
