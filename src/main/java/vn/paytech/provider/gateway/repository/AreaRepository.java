package vn.paytech.provider.gateway.repository;

import javax.transaction.Transactional;
import org.springframework.data.repository.PagingAndSortingRepository;
import vn.paytech.provider.gateway.entity.Area;


@Transactional
public interface AreaRepository  extends PagingAndSortingRepository<Area, Integer> {

	Area findByRoutingId(int routingId);
	
}