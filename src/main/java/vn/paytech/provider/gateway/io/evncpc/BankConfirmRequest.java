package vn.paytech.provider.gateway.io.evncpc;

import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankConfirmRequest extends BaseRequest {
	String ma_khang;
	String hoadon_id;
	String sotien;
	String ngaygio;
	String magiaodich;
	String macn;
	String kieuthu;
	String dainhd;
	
	public MultiValueMap <String, String> convertToMultiValueMap() {
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        
        map.add("ma_khang", this.ma_khang);
        map.add("hoadon_id", this.hoadon_id);
        map.add("sotien", this.sotien);
        map.add("ngaygio", this.ngaygio);
        map.add("magiaodich", this.magiaodich);
        map.add("macn", this.macn);
        map.add("kieuthu", this.kieuthu);
        map.add("dainhd", this.dainhd);
        
        map.add("bankid", String.valueOf(this.pbankid));
        map.add("pass_conn", this.pass_conn);
        
        return map;
    }
}
