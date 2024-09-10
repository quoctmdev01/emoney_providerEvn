package vn.paytech.provider.gateway.io.evncpc.request;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BankConfirmRequest {

	String pma_dviqly;
	String pma_khang;
	String pid_hdon;
	String pso_tien;
	String pngaygio;
	String pmagiaodich;
	String pmacn;
	String pkieuthu;
	String pbankid;

}
