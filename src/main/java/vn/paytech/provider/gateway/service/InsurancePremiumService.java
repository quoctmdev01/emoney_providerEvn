package vn.paytech.provider.gateway.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.common.JConstants.InsuranceIssuer;
import vn.paytech.provider.gateway.entity.InsurancePremium;
import vn.paytech.provider.gateway.repository.InsurancePremiumRepository;

@Service
public class InsurancePremiumService {

	@Autowired
	private InsurancePremiumRepository insurancePremiumRepository;

	// @formatter:off
	public Optional<InsurancePremium> findInsurancePremium(InsuranceIssuer issuer, String vehicleType, String period, Integer seatsNumber, Integer tonnage, boolean tonnageMin, boolean tonnageMax, String status) {
		return insurancePremiumRepository.findInsurancePremium(issuer, vehicleType, period, seatsNumber, tonnage, tonnageMin, tonnageMax, status);
	}
	// @formatter:on

}
