package vn.paytech.provider.gateway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.entity.RoutingServiceProvider;
import vn.paytech.provider.gateway.repository.RoutingServicePRoviderRepository;

@Service
public class RoutingServiceProviderService {
	@Autowired
	RoutingServicePRoviderRepository routingServiceProviderService;
	
	public RoutingServiceProviderService() {
		
	}
	
	public RoutingServiceProvider findByServiceProviderAndChannel(String serviceProvider, String channel) {
		return routingServiceProviderService.findByServiceProviderAndChannel(serviceProvider, channel);
	}
}
