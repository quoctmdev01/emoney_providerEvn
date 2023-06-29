package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;

import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.Routing;


@Transactional
public interface RoutingRepository  extends PagingAndSortingRepository<Routing, Integer> {

	Routing findByRouter(String router);
	
	Routing findByRouterAndChannel(String router, String channel);
	
	Routing findByRouterAndEcollectTxnIssuer(String router, String ecollectTxnIssuer);
}