package vn.paytech.provider.gateway.io.imedia;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SoftpinObject implements Serializable{
	private int softpinId;
	private String softpinSerial;
	private String softpinPinCode;
	private String expiryDate;
	
	@Override
	public String toString() {
		return "SoftpinObject [softpinId=" + softpinId + ", softpinSerial="
				+ softpinSerial + ", expiryDate=" + expiryDate + "]";
	}
	 
}
