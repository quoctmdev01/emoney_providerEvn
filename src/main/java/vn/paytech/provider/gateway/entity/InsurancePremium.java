package vn.paytech.provider.gateway.entity;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(schema = "merchant_schema", name = "insurance_premium")
public class InsurancePremium {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Enumerated(EnumType.STRING)
	private InsuranceIssuer issuer;

	private String vehicleType;

	private String period;

	private int seatsNumber;

	private int tonnage;
	
	private int tonnageMin;
	
	private int tonnageMax;

	private long premium;
	
	private String status;

}
