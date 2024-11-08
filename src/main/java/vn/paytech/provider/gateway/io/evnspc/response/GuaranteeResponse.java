package vn.paytech.provider.gateway.io.evnspc.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GuaranteeResponse {
	@JsonProperty("MA_DVIQLY")
	String maDvQly;

	@JsonProperty("TEN_DONVI")
	String tenDonVi;

	@JsonProperty("STIEN_BLANH")
	int STIEN_BLANH;

	@JsonProperty("STIEN_DTH")
	int STIEN_DTH;

	@JsonProperty("STIEN_DATHU")
	int STIEN_DATHU;

	@JsonProperty("TRANGTHAI")
	int status;
}
