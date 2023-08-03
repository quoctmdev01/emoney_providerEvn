package vn.paytech.provider.gateway.provider.nongthon;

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

@Component
@Scope("prototype")
@RefreshScope
public class NongthonProvider extends CoreProvider {

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		// TODO Auto-generated method stub
		switch (order.getProviderCode()) {
		case "WATER":
			CoreProvider serviceProviderWater = (CoreProvider) context.getBean(Utils.getBeanProvider("Nongthonwater"));
			serviceProviderWater.setOrder(order);
			serviceProviderWater.setInvoice(invoice);
			serviceProviderWater.setProvider(provider);
			serviceProviderWater.doAuthorize();
			invoice = serviceProviderWater.getInvoice();
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
	}
	
	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, Exception {
		// TODO Auto-generated method stub
		switch (order.getProviderCode()) {
		case "WATER":
			CoreProvider serviceProviderWater = (CoreProvider) context.getBean(Utils.getBeanProvider("Nongthonwater"));
			serviceProviderWater.setRepay(repay);
			serviceProviderWater.setUseBackup(useBackup);
			serviceProviderWater.setOrder(order);
			serviceProviderWater.setInvoice(invoice);
			serviceProviderWater.setProvider(provider);
			serviceProviderWater.setDirectApprove(directApprove);
			serviceProviderWater.setInvoiceDetail(invoiceDetail);
			serviceProviderWater.approve();
			this.setInvoice(serviceProviderWater.getInvoice());
			break;
		case "EVN":
			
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
		switch (order.getProviderCode()) {
		case "WATER":
			CoreProvider serviceProviderWater = (CoreProvider) context.getBean(Utils.getBeanProvider("Nongthonwater"));
			serviceProviderWater.setOrder(order);
			serviceProviderWater.setInvoice(invoice);
			serviceProviderWater.cancel();
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		switch (order.getProviderCode()) {
		case "WATER":
			CoreProvider serviceProviderWater = (CoreProvider) context.getBean(Utils.getBeanProvider("Nongthonwater"));
			serviceProviderWater.setOrder(order);
			serviceProviderWater.setInvoice(invoice);
			serviceProviderWater.setProvider(provider);
			serviceProviderWater.setServiceCode(serviceCode);
			serviceProviderWater.inquiry();
			invoice = serviceProviderWater.getInvoice();
			break;
		case "EVN":
			
		default:
			throw new RestException(CommonCode.FEATURE_NOT_AVAILABLE);
		}
		
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException {
		// TODO Auto-generated method stub
		
	}

		

}
