package vn.paytech.provider.gateway.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;
import vn.paytech.provider.gateway.entity.InsurancePremium;

public interface InsurancePremiumRepository extends JpaRepository<InsurancePremium, Integer> {

	// @formatter:off
	@Query(value = 
			"SELECT i FROM InsurancePremium i " + 
			"WHERE (:issuer IS NULL OR i.issuer = :issuer) AND " + 
			"(:vehicleType IS NULL OR i.vehicleType = :vehicleType) AND " + 
			"(:period IS NULL OR i.period = :period) AND " + 
			"(:seatsNumber IS NULL OR i.seatsNumber = :seatsNumber) AND " + 
			"(:tonnageMin IS false OR i.tonnageMin <= :tonnage) AND " + 
			"(:tonnageMax IS false OR i.tonnageMax >= :tonnage) AND " + 
			"(:status IS NULL OR i.status = :status)")
	Optional<InsurancePremium> findInsurancePremium(InsuranceIssuer issuer, String vehicleType, String period, Integer seatsNumber, Integer tonnage, boolean tonnageMin, boolean tonnageMax, String status);
	// @formatter:on

}
