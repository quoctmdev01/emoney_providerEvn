package vn.paytech.provider.gateway.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import vn.paytech.provider.gateway.entity.ReconcileRequest;


@Repository
public interface ReconcileRequestRepository extends JpaRepository<ReconcileRequest, String> {
	
	@Modifying
	@Query(value = "update provider_gw_schema.reconcile_request set reload_time = now(), reload_count = reload_count + 1 where id = :id", nativeQuery = true)
	int resetReconcile(@Param("id") String id);
	
	@Modifying
	@Query(value = "update provider_gw_schema.reconcile_request set updated_date = now(), status =:status where id = :id", nativeQuery = true)
	int updateStatus(@Param("id") String id, @Param("status") String status);

	@Query(value = "update provider_gw_schema.reconcile_request set updated_date = now(), status =:status where id = :id", nativeQuery = true)
	List<ReconcileRequest> getReconcileRequests(@Param("status") String status, @Param("timeDelayReconcileRequest") int timeDelayReconcileRequest, @Param("maxReconcileRequest") int maxReconcileRequest, @Param("limitNumberPendingPrcessor") int limitNumberPendingPrcessor);

}
