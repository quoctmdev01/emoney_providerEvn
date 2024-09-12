package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.DataResponse;

@Setter
@Getter
public class BankResponseTienDatCoc {
	int TIEN_BLANH;
	int TONG_THU;

	public int getRate() {
		if (TIEN_BLANH == 0) {
			return 0;
		}
		return (TONG_THU / TIEN_BLANH) * 100;
	}

	public String getStatus() {
		int percent = this.getRate();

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
