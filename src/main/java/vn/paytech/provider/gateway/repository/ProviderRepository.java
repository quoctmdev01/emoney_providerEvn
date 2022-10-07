package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;

import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.Provider;

@Transactional
public interface ProviderRepository  extends PagingAndSortingRepository<Provider, Integer> {

	Provider findByName(String name);
}
