package vn.paytech.provider.gateway.io.insurance.igloo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class Address {
	
	@JsonProperty("AddressLine")
	private String AddressLine;
	
	@JsonProperty("District")
	private String District;
	
	@JsonProperty("Ward")
	private String Ward;
	
	@JsonProperty("City")
	private String City;
	
	@JsonProperty("Postcode")
	private String Postcode;
	
}