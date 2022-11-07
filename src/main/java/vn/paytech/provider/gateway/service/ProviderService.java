package vn.paytech.provider.gateway.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import vn.paytech.provider.gateway.entity.Provider;
import vn.paytech.provider.gateway.repository.ProviderRepository;
import vn.paytech.provider.gateway.repository.ServiceRepository;


@org.springframework.stereotype.Service
public class ProviderService {
	private static final Logger log = LoggerFactory.getLogger(ProviderService.class);
	
	@Autowired
	private ProviderRepository providerRepository;
	
	@Autowired
	private ServiceRepository serviceRepository;
	
	public ProviderService() {
		
	}
	
	public Provider findByName(String name) {
		return providerRepository.findByName(name);
	}
	
	public Provider findOne(int id) {
		return providerRepository.findById(id).get();
	}
	
	public Service findServiceByCode(String code) {
		return serviceRepository.findByCode(code);
	}
	
	public Iterable<Provider> findAll(){
		return providerRepository.findAll();
	}

	public List<Provider> findByType(String name) {
		return providerRepository.findByType(name);
	}
	
	public List<Provider> findByIsTopupTrue() {
		return providerRepository.findByIsTopupTrue();
	}
	
	public List<Provider> findByIsTopupDataTrue() {
		return providerRepository.findByIsTopupDataTrue();
	}
}
