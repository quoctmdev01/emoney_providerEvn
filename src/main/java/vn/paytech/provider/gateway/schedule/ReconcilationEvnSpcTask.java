package vn.paytech.provider.gateway.schedule;

import java.util.Hashtable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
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

	@Scheduled(cron = "#{@scheduledTask.cronExpression}") // 2 phút chạy một lần
	public void scheduledRetryReconcile() {
		
		if (allowPendingProcessor!=1) return;
		try {
			Thread.sleep(1000);
			Hashtable<String, String> TEMP = new Hashtable<String, String>();
			
			
		} catch (Exception e) {
			log.error("Error retry reconcile: {}", e.getMessage());
		}
	}

}
