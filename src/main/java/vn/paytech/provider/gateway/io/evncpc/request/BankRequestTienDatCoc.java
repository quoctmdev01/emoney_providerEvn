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
public class BankRequestTienDatCoc {
	
	String pma_dviqly;
	String pbankid;

}
