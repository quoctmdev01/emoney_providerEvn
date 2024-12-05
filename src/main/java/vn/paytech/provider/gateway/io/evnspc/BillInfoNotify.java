package vn.paytech.provider.gateway.io.evnspc;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BillInfoNotify {
	@JsonProperty("MA_DVIQLY")
	String maDviQly;

	@JsonProperty("MA_KHANG")
	String MA_KHANG;

	@JsonProperty("SO_TIEN")
	Integer SO_TIEN;

}
