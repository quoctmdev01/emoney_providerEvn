package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankRequestHoaDon extends BaseRequest {
	String ma_dviqly;
	String hoadon_id;
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        
        map.add("ma_dviqly", this.ma_dviqly);
        map.add("hoadon_id", this.hoadon_id);
        
        map.add("bankid", String.valueOf(this.pbankid));
        map.add("pass_conn", this.pass_conn);
        
        return map;
    }
}
