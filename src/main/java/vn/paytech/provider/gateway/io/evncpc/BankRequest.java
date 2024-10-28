package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankRequest extends BaseRequest {
	String ma_khang;
	String madiemthu;
	String ploai_khang;
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        
        map.add("ma_khang", this.ma_khang);
        map.add("madiemthu", this.madiemthu);
        map.add("bankid", String.valueOf(this.pbankid));
        map.add("pass_conn", this.pass_conn);
        
        return map;
    }
}
