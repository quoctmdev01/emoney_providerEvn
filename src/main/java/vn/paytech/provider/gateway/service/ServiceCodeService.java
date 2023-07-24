package vn.paytech.provider.gateway.service;

import org.springframework.beans.factory.annotation.Autowired;
import vn.paytech.provider.gateway.entity.ServiceCode;
import vn.paytech.provider.gateway.repository.ServiceCodeRepository;
import org.springframework.stereotype.Service;

@Service
public class ServiceCodeService {
	
	@Autowired
	private ServiceCodeRepository serviceCodeRepository;
	
	public ServiceCodeService() {
		
	}
	
	public ServiceCode findByProviderIdAndRouter(int providerId, String router) {
		return serviceCodeRepository.findByProviderIdAndRouter(providerId,router);
	}
	
}
