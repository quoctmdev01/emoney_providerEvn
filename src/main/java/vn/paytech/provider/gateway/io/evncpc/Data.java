package vn.paytech.provider.gateway.io.evncpc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Data {
	
	@JsonProperty("MA_KHANG")
	private String customerId;

	@JsonProperty("MA_HD")
	private long maHD;

	@JsonProperty("SOTIEN")
	private int amount;

	@JsonProperty("SOTIENEnc")
	private String encryptedAmount;

	@JsonProperty("NGAYNGANHANG")
	private String bankDate;

	@JsonProperty("DAINHD")
	private int dainhd;
}
