package vn.paytech.provider.gateway.provider.evn;

import java.io.IOException;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.axis.AxisFault;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import evncpc.org.tempuri.BankrequestResponseBankrequestResult;
import evncpc.org.tempuri.Ws_PayTechSoapStub;
import vn.paytech.provider.gateway.channel.CoreChannel;
import vn.paytech.provider.gateway.channel.EvncpcChannel;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.evncpc.DataSet;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.Utils;

@Component
@Scope("prototype")
public class EvncpcProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvncpcProvider.class.getName());
	
	String transactionCode;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		String idHoaDon = invoice.getBillId();
		if (Utils.isEmpty(transactionCode) && Utils.isNotEmpty(idHoaDon)) {
			transactionCode = "IN" + Utils.uniqueNumeric(10) + idHoaDon;
			invoice.setRefId(transactionCode);
			log.info("transactionCode: " + transactionCode);
		}
		

		EvncpcChannel evncpcChannel = (EvncpcChannel) coreChannelFactory.createCoreChannel("EVNCPC");
		DataSet dataSet = evncpcChannel.getBill(order.getCustomerId(), order.getChannel());
		
		if(dataSet == null) {
			// ???
		}
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {
		// TODO Auto-generated method stub
		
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
		
	}
	
	public static DataSet parseXmlToObject(String xml) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(DataSet.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        StringReader reader = new StringReader(xml);
        return (DataSet) unmarshaller.unmarshal(reader);
    }
}
