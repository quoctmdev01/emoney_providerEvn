package vn.paytech.provider.gateway.repository;

import java.util.Optional;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import vn.paytech.provider.gateway.entity.Order;

@Transactional
public interface OrderRepository  extends PagingAndSortingRepository<Order, String> {

	Optional<Order> findByIdAndChannel(String id, String channel);

}
