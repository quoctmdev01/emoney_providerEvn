package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class Address {
	
	private String AddressLine;
	private String District;
	private String Ward;
	private String City;
	private String Postcode;
	
}