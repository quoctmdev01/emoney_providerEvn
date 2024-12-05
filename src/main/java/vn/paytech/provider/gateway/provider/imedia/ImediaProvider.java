package vn.paytech.provider.gateway.provider.imedia;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.channel.CoreChannel;
import vn.paytech.provider.gateway.channel.ImediaChannel;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ImediaTopupException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.transaction.PaymentAction;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class ImediaProvider extends CoreProvider {
	
	@Value("${imedia.enableBackup}")
	boolean enableBackup;
	
	@Autowired
	ImediaChannel imediaChannel;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException {
		log.info("authorize");
		invoice.setAmount(order.getAmount());
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			RemoteException, JsonProcessingException, InterruptedException, Exception {
		log.info("approve");
		
//		ImediaChannel imediaChannel = (ImediaChannel)context.getBean(ImediaChannel.class);
		imediaChannel.setOrder(order);
		imediaChannel.setInvoice(invoice);
		
		int result = 0;
		
		// Giả lập data test
		switch (order.getCustomerId()) {
		
		// TH pending => Thành công
		case "0551810088":
			result = 0;
			break;
		
		// TH pending => Thành công
		case "0940101010":
			result = -13;
			break;
			
		// TH pending => Thất bại
		case "0940101011":
			result = -13;
			break;
			
		// -23
		case "0940101012":
			result = -23;
			break;
		// -24
		case "0940101013":
			result = -24;
			break;
		// -25
		case "0940101014":
			result = -25;
			break;

		default:
			imediaChannel.process(); 	// sử dụng lại token và username để topup
			imediaChannel.loginGetToken(); 	// gán token và username đang topup vào imediaChannel
			result = imediaChannel.process(); 	// sử dụng lại token và username để topup
			break;
		}
		
		if (result == 0) {
			log.info("topup Approve order id: " + invoice.getId());
			changeStatus(TransactionStatus.APPROVED);
		} else {
			log.info("topup Approve order id: " + invoice.getId());

			// switch sang xpay với các trường hợp lỗi
			log.info("enableBackup: " + mapper.writeValueAsString(enableBackup));
			if (enableBackup) {
				switch (result) {
				case -4:
				case -5:
				case -6:
				case -7:
				case -14:
				case -25:
					needRetryTask = true;
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
				case -13:
					changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
				default:
					
				// 	changeStatus(TransactionStatus.FAILED);
				// 	throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
				
				    changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
				}
			} else {
				switch (result) {
				case -4:
				case -5:
				case -6:
				case -7:
				case -14:
				case -25:
					needRetryTask = false;
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
				case -13:
					changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
				default:
					
				// 	changeStatus(TransactionStatus.FAILED);
				// 	throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
				
				    changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
				}
			}
		}
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		log.info("parse");
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void inquiry() throws Exception {
		imediaChannel.setOrder(order);
		imediaChannel.setInvoice(invoice);
		int result = 0;
		
		// Giả lập data test
		switch (order.getCustomerId()) {

		// TH pending => Thành công
		case "0940101010":
			result = 0;
			break;

		// TH pending => Thất bại
		case "0940101011":
			result = -6;
			break;
			
		default:
			imediaChannel.loginGetToken(); 	// gán token và username đang topup vào imediaChannel
			imediaChannel.inquiry();
			result = imediaChannel.inquiry();
			break;
		}
		
		switch (result) {
		case 0:
			if(!invoice.getStatus().equals(TransactionStatus.APPROVED.name())) {
				changeStatus(TransactionStatus.APPROVED);
			}
			break;
		case -4:
		case -5:
		case -6:
		case -7:
		case -14:
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
		case -13:
			changeStatus(TransactionStatus.PENDING);
			throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, result));
		default:
			
			changeStatus(TransactionStatus.FAILED);
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, result));
		}
	}

}
