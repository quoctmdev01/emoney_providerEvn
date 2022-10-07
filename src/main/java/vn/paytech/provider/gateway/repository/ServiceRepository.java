package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;

import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.service.Service;


@Transactional
public interface ServiceRepository  extends PagingAndSortingRepository<Service, Integer> {
	Service findByCode(String code);
}
