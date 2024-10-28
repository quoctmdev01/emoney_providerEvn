package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankRequestTienDatCoc extends BaseRequest {
	String ma_dviqly;
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        
        map.add("ma_dviqly", this.ma_dviqly);
        
        map.add("bankid", String.valueOf(this.pbankid));
//        map.add("pass_conn", this.pass_conn);
        
        return map;
    }
}
