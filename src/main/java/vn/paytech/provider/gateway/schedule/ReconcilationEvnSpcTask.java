package vn.paytech.provider.gateway.schedule;

import java.util.ArrayList;
import java.util.Hashtable;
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

	//@Scheduled(cron = "0 */2 * * * ?") // 2 phút chạy một lần
	//@Scheduled(cron = "${evnspc.schedule.reconcilation.timeReload}") // 1 phút chạy một lần
	public void scheduledRetryReconcile() {
		
		if (allowPendingProcessor!=1) return;
		try {
			List<ReconcileRequest> reconcileRequests = reconcileRequestService.getReconcileRequests("099", timeDelayReconcileRequest, maxReconcileRequest, limitNumberPendingPrcessor);
			Hashtable<String, String> TEMP = new Hashtable<String, String>();
			
			int number_rounds = 0;
					
			while (reconcileRequests.size() >0) {
				if (number_rounds >= 5) {
					reconcileRequests.clear();
		            break;
		        } else {
		            number_rounds++;
		        }
				
				// Tạo danh sách xử lý đa luồng nếu cần
		        List<Thread> threads = new ArrayList<>();
		        int i = 0;
				
				for (ReconcileRequest reconcileRequest : reconcileRequests) {
					if (i >= 5) break; // Giới hạn số luồng
					if (TEMP.containsKey(reconcileRequest.getId())) continue;
					
					log.info(">>> START retry reconcile: {}", reconcileRequest.getId());
					TEMP.put(reconcileRequest.getId(), "1");
					
					Thread thread = new Thread(() -> {
						try {
							reconcileRequestService.resetReconcileRequest(reconcileRequest);
							evnspcProvider.reconcile(reconcileRequest);
							log.info(">>> END retry reconcile: {}", reconcileRequest.getId());
						} catch (Exception e) {
							log.error("Error processing transaction ID: {}", reconcileRequest.getId(), e);
						}
					});
					
					threads.add(thread);
		            i++;
				}
				
				// Start tất cả các luồng
		        for (Thread thread : threads) {
		            thread.start();
		        }

		        // Chờ tất cả các luồng hoàn thành
		        for (Thread thread : threads) {
		            try {
		                thread.join();
		            } catch (InterruptedException e) {
		                log.error("Thread interrupted: {}", e.getMessage());
		            }
		        }

		        // Nếu không có giao dịch nào được xử lý, dừng vòng lặp
		        if (threads.isEmpty()) reconcileRequests.clear();
				
			}
			
		} catch (Exception e) {
			log.error("Error retry reconcile: {}", e.getMessage());
		}
	}

}
