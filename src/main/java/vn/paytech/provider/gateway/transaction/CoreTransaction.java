package vn.paytech.provider.gateway.transaction;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.entity.Order;

@Getter
@Setter
@Component
@Scope("prototype")
public abstract class CoreTransaction {
	private static final Logger log = LoggerFactory.getLogger(CoreTransaction.class);
		
	protected Long amount;
	
	protected Order order;
	
	protected String billId;
	protected boolean directApprove;
	
	protected boolean repay = false;
	protected boolean useBackup = false;
			
	public abstract void authorize() throws Exception;
	public abstract void approve() throws Exception;
	
	protected String month;
	protected String year;
	protected  List<Long> lstBillIds;
}
