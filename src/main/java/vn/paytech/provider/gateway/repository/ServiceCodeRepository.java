package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;
import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.ServiceCode;

@Transactional
public interface ServiceCodeRepository  extends PagingAndSortingRepository<ServiceCode, Integer> {

	ServiceCode findByProviderIdAndRouter(int providerId, String router);

}
