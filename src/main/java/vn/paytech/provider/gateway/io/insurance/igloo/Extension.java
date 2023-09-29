package vn.paytech.provider.gateway.io.insurance.igloo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;

@Data
@JsonInclude(Include.NON_NULL)
public class Extension {
	
	private AddOns add_ons;
	private String period;
	private int seats_number;
	private int tonnage;
	private String vehicle_type;

}