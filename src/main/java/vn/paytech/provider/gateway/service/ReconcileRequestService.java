package vn.paytech.provider.gateway.service;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.entity.ReconcileRequest;
import vn.paytech.provider.gateway.repository.ReconcileRequestRepository;

@Service
@Slf4j
public class ReconcileRequestService {

	@Autowired
	ReconcileRequestRepository reconcileRequestRepository;
	
	public ReconcileRequest save(ReconcileRequest reconcileRequest) {
		reconcileRequest = reconcileRequestRepository.save(reconcileRequest);
		return reconcileRequest;
	}
	
	public ReconcileRequest create(vn.paytech.provider.gateway.io.evnspc.request.ReconcileRequest request) {
		String uuid = UUID.randomUUID().toString().replaceAll("-", "");
		ReconcileRequest reconcileRequest = new ReconcileRequest();
		reconcileRequest.setId(uuid);
		reconcileRequest.setUnit(request.getUnit());
		reconcileRequest.setType(request.getType());
		reconcileRequest.setDateReconcilation(request.getDateReconcile());
		reconcileRequest.setPathFtp(request.getFilePath());
		reconcileRequest.setStatus("000");
		reconcileRequest.setReloadCount(0);
		reconcileRequest.setReloadTime(new Date());
		reconcileRequest.setCreatedDate(new Date());
		reconcileRequest.setUpdatedDate(new Date());

		this.save(reconcileRequest);
		log.debug("Create ReconcileRequest " + reconcileRequest.getId());
		return reconcileRequest;
	}

}
