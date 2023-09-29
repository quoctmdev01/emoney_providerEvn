package vn.paytech.provider.gateway.io.insurance.igloo;

import lombok.Data;

@Data
public class Insured {

	private String brand;
	private String chassis_number;
	private String engine_number;
	private String model;
	private String origin;
	private String plate_number;

}