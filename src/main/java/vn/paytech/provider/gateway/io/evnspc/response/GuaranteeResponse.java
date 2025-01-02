package vn.paytech.provider.gateway.io.evnspc.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import vn.paytech.provider.gateway.io.evnspc.GuaranteeInfo;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GuaranteeResponse {
	
	@JsonProperty("BAOLANH")
	List<GuaranteeInfo> lstGuaranteeInfo;

	@JsonProperty("TRANG_THAI")
	Integer status;
}
