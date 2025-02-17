package vn.paytech.provider.gateway.io.evnspc.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import vn.paytech.provider.gateway.io.evnspc.BillInfoNotify;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NotifyDebtResponse {
	
	@JsonProperty("DANHSACH_NO")
	List<BillInfoNotify> DANHSACH_NO;
	
	@JsonProperty("TRANG_THAI")
	Integer TRANG_THAI;
}
