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
public class BankCancelRequest {

	String pma_dviqly;
	String pma_khang;
	String pid_hdon;
	String pso_tien;
	String pmagiaodich;
	String pmagiaodich_canhuy;
	String bankid;

}
