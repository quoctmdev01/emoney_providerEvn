package vn.paytech.provider.gateway.io.evnspc.request;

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
public class InquiryBillRequest {
	
	@JsonProperty("BANK_ID")
	String bankid;
	
	@JsonProperty("MA_GIAODICH")
	String maGiaoDich;
	
	@JsonProperty("MA_DVIQLY")
	String MA_DVIQLY;
	
	@JsonProperty("TUNGAY")
	String TU_NGAY;
	
	@JsonProperty("DENNGAY")
	String DEN_NGAY;
}
