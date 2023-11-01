/**
 * 
 */
package vn.paytech.provider.gateway.provider.pvcb;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.Utils;

/**
 * @author Admin
 *
 */

@Component
@Scope("prototype")
@RefreshScope
public class PvcbProvider extends CoreProvider {

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {

		switch (order.getProviderCode()) {
		case "PAYROLL":
			CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Pvcbpayroll"));
			serviceProviderFinance.setOrder(order);
			serviceProviderFinance.setInvoice(invoice);
			serviceProviderFinance.setProvider(provider);
			serviceProviderFinance.setServiceCode(serviceCode);
			serviceProviderFinance.doAuthorize();
			invoice = serviceProviderFinance.getInvoice();
			break;
		case "":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {
		
		switch (order.getProviderCode()) {
		case "PAYROLL":
			CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Pvcbpayroll"));
			serviceProviderFinance.setRepay(repay);
			serviceProviderFinance.setUseBackup(useBackup);
			serviceProviderFinance.setOrder(order);
			serviceProviderFinance.setInvoice(invoice);
			serviceProviderFinance.setProvider(provider);
			serviceProviderFinance.setServiceCode(serviceCode);
			serviceProviderFinance.approve();
			this.setInvoice(serviceProviderFinance.getInvoice());
			break;
		case "":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		CoreProvider serviceProviderFinance = (CoreProvider) context.getBean(Utils.getBeanProvider("Pvcbpayroll"));
		serviceProviderFinance.setOrder(order);
		serviceProviderFinance.setInvoice(invoice);
		serviceProviderFinance.setProvider(provider);
		serviceProviderFinance.setServiceCode(serviceCode);
		serviceProviderFinance.guarantee();
		invoice = serviceProviderFinance.getInvoice();
	}

}
