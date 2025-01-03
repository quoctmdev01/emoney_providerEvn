package vn.paytech.provider.gateway.schedule;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.entity.ReconcileRequest;
import vn.paytech.provider.gateway.provider.evn.EvnspcProvider;
import vn.paytech.provider.gateway.service.ReconcileRequestService;

@Component
@Slf4j
public class ReconcilationEvnSpcTask {
	
	@Value("${evnspc.schedule.reconcilation.allowPendingProcessor}")
	private int allowPendingProcessor;
	
	@Value("${evnspc.schedule.reconcilation.timeReload}")
	private String timeReload;
	
	@Value("${evnspc.schedule.reconcilation.timeDelayReconcileRequest}")
	private int timeDelayReconcileRequest;
	
	@Value("${evnspc.schedule.reconcilation.maxReconcileRequest}")
	private int maxReconcileRequest;
	
	@Value("${evnspc.schedule.reconcilation.limitNumberPendingPrcessor}")
	private int limitNumberPendingPrcessor;

	@Autowired
	EvnspcProvider evnspcProvider;
	
	@Autowired
	ReconcileRequestService reconcileRequestService;

	@Scheduled(cron = "0 */1 * * * ?") // 2 phút chạy một lần
	public void scheduledRetryReconcile() {
		
		if (allowPendingProcessor!=1) return;
		try {
			Thread.sleep(1000);
			List<ReconcileRequest> reconcileRequests = reconcileRequestService.getReconcileRequests("099", timeDelayReconcileRequest, maxReconcileRequest, limitNumberPendingPrcessor);
			Hashtable<String, String> TEMP = new Hashtable<String, String>();
			
			while (reconcileRequests.size() >0) {
				
				for (ReconcileRequest reconcileRequest : reconcileRequests) {
					if (TEMP.containsKey(reconcileRequest.getId())) continue;
					
					log.info(">>> START retry reconcile: {}", reconcileRequest.getId());
					TEMP.put(reconcileRequest.getId(), "1");
					reconcileRequestService.resetReconcileRequest(reconcileRequest);
					evnspcProvider.reconcile(reconcileRequest);
					log.info(">>> END retry reconcile: {}", reconcileRequest.getId());
				}
				
			}
			
		} catch (Exception e) {
			log.error("Error retry reconcile: {}", e.getMessage());
		}
	}

}
