package vn.paytech.provider.gateway.provider.finviet;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.Utils;

//@Component
//@Scope("prototype")
@Slf4j
public class FinvietProvider extends CoreProvider {

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		switch (order.getProviderCode()) {
		case "TOPUP":
			CoreProvider serviceProviderTopup = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietTopup"));
			serviceProviderTopup.setOrder(order);
			serviceProviderTopup.setInvoice(invoice);
			serviceProviderTopup.setProvider(provider);
			serviceProviderTopup.doAuthorize();
			invoice = serviceProviderTopup.getInvoice();
			break;
		case "EVN":
			switch (order.getServiceCode()) {
			case "evnhanoi":
			case "evnhcm":
			case "evnspc":
			case "evnbac":
			case "evncpc":
				CoreProvider serviceProviderEvn = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietEvn"));
				serviceProviderEvn.setOrder(order);
				serviceProviderEvn.setInvoice(invoice);
				serviceProviderEvn.setProvider(provider);
				serviceProviderEvn.setServiceCode(order.getServiceCode());
				serviceProviderEvn.doAuthorize();
				invoice = serviceProviderEvn.getInvoice();
				invoice.setStatus(TransactionStatus.AUTHORIZED.name());
				break;
			default:
				throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
			}
			break;
		case "WATER":
			CoreProvider serviceProviderWater = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietWater"));
			serviceProviderWater.setOrder(order);
			serviceProviderWater.setInvoice(invoice);
			serviceProviderWater.setProvider(provider);
			serviceProviderWater.doAuthorize();
			invoice = serviceProviderWater.getInvoice();
			break;
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		switch (order.getProviderCode()) {
		case "TOPUP":
			CoreProvider serviceProviderTopup = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietTopup"));
			serviceProviderTopup.setRepay(repay);
			serviceProviderTopup.setUseBackup(useBackup);
			serviceProviderTopup.setOrder(order);
			serviceProviderTopup.setInvoice(invoice);
			serviceProviderTopup.setProvider(provider);
			serviceProviderTopup.approve();
			this.setInvoice(serviceProviderTopup.getInvoice());
			break;
		case "EVN":
			switch (order.getServiceCode()) {
			case "evnhanoi":
			case "evnhcm":
			case "evnspc":
			case "evnbac":
			case "evncpc":
				CoreProvider serviceProviderEvn = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietEvn"));
				order.setCustomerId(order.getCustomerId().toUpperCase());
				serviceProviderEvn.setOrder(order);
				serviceProviderEvn.setInvoice(invoice);
				serviceProviderEvn.setProvider(provider);
				serviceProviderEvn.setServiceCode(order.getServiceCode());
				serviceProviderEvn.setDirectApprove(directApprove);
				serviceProviderEvn.doApprove();
				this.setInvoice(serviceProviderEvn.getInvoice());
				break;
			default:
				throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
			}
			break;
		default:
			break;
		}
		
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		switch (order.getProviderCode()) {
		case "TOPUP":
			CoreProvider serviceProviderTopup = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietTopup"));
			serviceProviderTopup.setOrder(order);
			serviceProviderTopup.setInvoice(invoice);
			serviceProviderTopup.setProvider(provider);
			serviceProviderTopup.inquiry();
			invoice = serviceProviderTopup.getInvoice();
			break;
		case "EVN":
			switch (order.getServiceCode()) {
			case "evnhanoi":
			case "evnhcm":
			case "evnspc":
			case "evnbac":
			case "evncpc":
				CoreProvider serviceProviderEvn = (CoreProvider) context.getBean(Utils.getBeanProvider("FinvietEvn"));
				serviceProviderEvn.setOrder(order);
				serviceProviderEvn.setInvoice(invoice);
				serviceProviderEvn.setProvider(provider);
				serviceProviderEvn.setServiceCode(order.getServiceCode());
				serviceProviderEvn.inquiry();
				invoice = serviceProviderEvn.getInvoice();
				invoice.setStatus(TransactionStatus.AUTHORIZED.name());
				break;
			default:
				throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
			}
			break;
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void guarantee() throws JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

}
