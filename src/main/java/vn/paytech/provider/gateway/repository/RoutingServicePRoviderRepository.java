package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;

import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.RoutingServiceProvider;

@Transactional
public interface RoutingServicePRoviderRepository extends PagingAndSortingRepository<RoutingServiceProvider, Integer> {
	RoutingServiceProvider findByServiceProviderAndChannel(String serviceProvider, String channel);
}
