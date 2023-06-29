package vn.paytech.provider.gateway.io.sawaco;

import java.util.List;

import lombok.Data;

@Data
public class ResponseGetCongNo {
	String code;
	List<BillInfo> data;
	String datadetail;
	String message;
	String description;
	
}
