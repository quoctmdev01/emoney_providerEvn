package vn.paytech.provider.gateway.vo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceDetailConfigVO {
	private String type;

	private String key;
	
	private String mapKey;
	
	public InvoiceDetailConfigVO(String type, String key, String mapKey) {
		this.type = type;
		this.key = key;
		this.mapKey = mapKey;
	}
}
