package vn.paytech.provider.gateway.io.evnspc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GuaranteeInfo {
	
	@JsonProperty("MA_DVIQLY")
	String maDvQly;
	
	@JsonProperty("BANK_ID")
	String BANK_ID;

	@JsonProperty("TEN_DONVI")
	String tenDonVi;

	@JsonProperty("STIEN_BLANH")
	Long STIEN_BLANH;

	@JsonProperty("STIEN_DTHU")
	Long STIEN_DTH;

	@JsonProperty("STIEN_DATHU")
	Long STIEN_DATHU;

}
