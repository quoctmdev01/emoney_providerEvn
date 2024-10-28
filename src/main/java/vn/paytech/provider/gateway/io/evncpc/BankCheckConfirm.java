package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankCheckConfirm extends BaseRequest {
	String ma_khang;
	String ma_gd;
	
	String ma_hd; // không sử dụng để request mà chỉ để phục vụ test thời điểm hiện tại
	String so_tien; // không sử dụng để request mà chỉ để phục vụ test thời điểm hiện tại
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        
        map.add("ma_khang", this.ma_khang);
        map.add("ma_gd", this.ma_gd);
        
        map.add("bankid", String.valueOf(this.pbankid));
        map.add("pass_conn", this.pass_conn);
        
        return map;
    }
}
