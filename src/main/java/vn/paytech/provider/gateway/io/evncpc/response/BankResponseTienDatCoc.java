package vn.paytech.provider.gateway.io.evncpc.response;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.DataTienDatCoc;

@Setter
@Getter
public class BankResponseTienDatCoc {
	private int statuscode = 9999;
	private String message;
	private List<DataTienDatCoc> data;
	
}
