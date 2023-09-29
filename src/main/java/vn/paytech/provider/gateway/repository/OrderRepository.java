package vn.paytech.provider.gateway.repository;

import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import vn.paytech.provider.gateway.entity.Order;


@Repository
public interface OrderRepository  extends PagingAndSortingRepository<Order, String> {

	Optional<Order> findByIdAndChannel(String id, String channel);

	@Transactional
	@Modifying
	@Query(value = "UPDATE Order o set more_info =:moreInfo  where o.id = :id")
	public void updateMoreInfo(@Param("moreInfo") String more_info, @Param("id") String id);

	Optional<Order> findByRefIdAndChannel(String refId, String channel);
	
	@Modifying
	@Query(value = "UPDATE Order o SET o.status = :status, o.updateDate = :updateDate WHERE o.id = :id AND o.status != :status")
	int updateOrderStatus(String id, String status, Date updateDate);
	
	@Modifying
	@Query(value = "UPDATE Order o SET o.status = :status, o.updateDate = :updateDate WHERE o.id = :id AND o.status = :currentStatus")
	int updateOrderStatus(String id, String status, String currentStatus,  Date updateDate);

}
