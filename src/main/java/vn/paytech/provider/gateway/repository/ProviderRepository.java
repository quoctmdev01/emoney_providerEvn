package vn.paytech.provider.gateway.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.Provider;

@Transactional
public interface ProviderRepository  extends PagingAndSortingRepository<Provider, Integer> {

	Provider findByName(String name);

	List<Provider> findByType(String name);

	List<Provider> findByIsTopupTrue();
	
	List<Provider> findByIsTopupDataTrue();
}
