package vn.paytech.provider.gateway.io.evncpc;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataResponse {
	
	@JsonProperty("KhachHang")
	private Khachhang khachhangs;
	
	@JsonProperty("HoaDon")
	private List<HoaDon> hoaDons;
	
	@JsonProperty("TienDichVu")
	private List<DichVuKhac> dichVuKhacs;

}
