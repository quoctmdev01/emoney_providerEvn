package vn.paytech.provider.gateway.repository;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import vn.paytech.provider.gateway.entity.Invoice;

@Transactional
public interface InvoiceRepository extends PagingAndSortingRepository<Invoice, String> {

	List<Invoice> findByOrderId(String orderId);

	@Modifying
	@Query(value = "update provider_gw_schema.invoice set status = :status, content = :content, ref_id = :refId, request_id_approve = :requestIdApprove where id = :id", nativeQuery = true)
	int updateStatus(@Param("id") String id, @Param("status") String status, @Param("content") String content, @Param("refId") String refId, @Param("requestIdApprove") String requestIdApprove);

	@Modifying
	@Query(value = "UPDATE Invoice i SET i.status = :status, i.updateDate = :updateDate WHERE i.id = :id AND i.status != :status")
	int updateInvoiceStatus(String id, String status, Date updateDate);

	@Modifying
	@Query(value = "UPDATE Invoice i SET i.status = :status, i.updateDate = :updateDate WHERE i.id = :id AND i.status = :currentStatus")
	int updateInvoiceStatus(String id, String status, String currentStatus, Date updateDate);
	
}
