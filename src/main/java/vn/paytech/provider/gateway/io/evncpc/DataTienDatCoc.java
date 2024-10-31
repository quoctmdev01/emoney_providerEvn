package vn.paytech.provider.gateway.io.evncpc;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataTienDatCoc {
	
	@JsonProperty("MA_TCHUC")
	String MA_TCHUC;
	
	@JsonProperty("TIEN_BLANH")
	int TIEN_BLANH;
	
	@JsonProperty("TONG_THU")
	int TONG_THU;
	
	@JsonProperty("TYLE_THU")
	Double TYLE_THU;

	public double getRate() {
		if (TIEN_BLANH == 0) {
			return 0;
		}
		return ((double) TONG_THU / TIEN_BLANH) * 100;
	}

	public String getStatus() {
		if (this.TYLE_THU == null) {
			return "Chưa CB";
		}
		
		double percent = this.TYLE_THU;

		String status = "Chưa CB";

		if (percent >= 80 && percent < 90) {
			status = "Mức 1";
		}
		if (percent >= 90 && percent < 95) {
			status = "Mức 2";
		}
		if (percent >= 95) {
			status = "Mức 3";
		}

		return status;
	}

}
