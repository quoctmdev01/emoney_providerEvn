package vn.paytech.provider.gateway.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import vn.paytech.provider.gateway.entity.Invoice;

@Transactional
public interface InvoiceRepository extends PagingAndSortingRepository<Invoice, String> {

	List<Invoice> findByOrderId(String orderId);

	@Query(value="select * from provider_gw_schema.invoice where order_id=? and request_id_approve is not null and request_id_approve != ''", nativeQuery=true)
	List<Invoice> findByOrderIdAndRequestIdNotNull(String orderId);

}
