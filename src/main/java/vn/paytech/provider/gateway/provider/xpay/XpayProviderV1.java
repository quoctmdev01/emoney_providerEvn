package vn.paytech.provider.gateway.provider.xpay;

import java.io.IOException;
import java.rmi.RemoteException;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.channel.XpayChannel;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.xpay.Response;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.repository.OrderRepository;
import vn.paytech.provider.gateway.utils.Utils;

//@Component
//@Scope("prototype")
@Slf4j
//@RefreshScope
public class XpayProviderV1 extends CoreProvider {
	
	@Autowired
	private OrderRepository orderRepository;

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException {
		log.info("authorize topup");
		invoice.setAmount(order.getAmount());
		invoice.setStatus(TransactionStatus.AUTHORIZED.name());
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			RemoteException, JsonProcessingException, InterruptedException, Exception {
		log.info("approve");

		if (Utils.isNotProduct(env)) {
			changeStatus(TransactionStatus.APPROVED);
			return;
		}

		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		
		XpayChannel xpayChannel = (XpayChannel)context.getBean(XpayChannel.class);

		try {
			switch (status) {
			case CREATED:
				throw new RestException(MerchantCode.MERCHANT_ERROR);
			case FAILED:
			case AUTHORIZED:
				
				
				// nếu trạng thái giao dịch là thất bại và không phải luồng backup thì throw lỗi
				// luôn
				if (status == TransactionStatus.FAILED && !useBackup) {
					throw new RestException(MerchantCode.TRANSACTION_STATUS_INVALID);
				} else if (status == TransactionStatus.FAILED && useBackup) {
					String messageFormated = String.format("Giao dịch %s thất bại ==> chuyển hướng XPAY",
							invoice.getId());
					log.info(messageFormated);
					xpayChannel.xpayAlert(messageFormated, false);
				}
				if (Utils.isNotProduct(env)) {
					log.info("Giao dịch " + invoice.getId() + " thất bại ==> XPAY ==> thành công!!!");
					changeStatus(TransactionStatus.APPROVED);
					return;
				}
				Response response = xpayChannel.request(invoice.getAmount(), order.getCustomerId(), invoice.getId());
				invoice.setResponseData(mapper.writeValueAsString(response));
				if (Integer.parseInt(response.state) != 0) {
					throw new RestException(MerchantCode.MERCHANT_ERROR);
				}

				/*
				 * XPAYProcess xpay = new XPAYProcess(soap, username, password, version,
				 * partnerCode); Response response; String st, result, sessionid; result =
				 * xpay.Login(); log.info("Response Login: " + result); response = new
				 * Response(result); sessionid = response.sessionid;
				 * 
				 * Long amount = invoice.getAmount(); String telcoCode;
				 * 
				 * result = xpay.GetTelco(sessionid, order.getCustomerId()); response = new
				 * Response(result); log.info("Response GetTelco: " + result); telcoCode =
				 * response.content; log.info("telcoName=" + telcoCode);
				 * 
				 * result = xpay.Topup(sessionid, telcoCode, order.getCustomerId(),
				 * amount.intValue(), invoice.getId()); log.info("Response Topup: " + result);
				 * response = new Response(result); log.info("state=" + response.state +
				 * "; message=" + response.message + "; trace=" + response.tracenumber);
				 * 
				 * if(Long.parseLong(response.balance) < 1000000L) { String message =
				 * String.format("Tài khoản XPAY hiện còn %s. Vui lòng kiểm tra!",
				 * response.balance); telegramService.topupAlert(message, "xpay", false); }
				 * 
				 * invoice.setResponseData(mapper.writeValueAsString(response)); if
				 * (Integer.parseInt(response.state) != 0) {
				 * changeStatus(TransactionStatus.FAILED); String message =
				 * "Cảnh báo lỗi topup XPAY!\n" + "- Mã GD: %s\n" + "- SĐT: %s\n" +
				 * "- Telco: %s\n" + "- Amount: %s\n" + "- Lỗi: %s"; String messageFormated =
				 * String.format(message, invoice.getId(), order.getCustomerId(), telcoCode,
				 * Utils.VND(invoice.getAmount()), response.message);
				 * telegramService.topupAlert(messageFormated, "xpay", false); throw new
				 * RestException(MerchantCode.MERCHANT_ERROR); }
				 */
				if (status == TransactionStatus.FAILED && useBackup) {
					String messageFormated = String.format("Giao dịch %s thất bại ==> chuyển hướng XPAY",
							invoice.getId());
					log.info(messageFormated);
					xpayChannel.xpayAlert(messageFormated, false);
				}

				// update data in table order
				String telco = response.product_type;

				// ten nha mang
				String moreInfo = "";

				switch (telco) {
				case "VINA":
					moreInfo = "Vinaphone";
					orderRepository.updateMoreInfo(moreInfo, order.getId());
					break;
				case "MOBI":
					moreInfo = "Mobifone";
					orderRepository.updateMoreInfo(telco, order.getId());
					break;
				case "VTEL":
					moreInfo = "Viettel";
					orderRepository.updateMoreInfo(telco, order.getId());
					break;
				case "HTEL":
					moreInfo = "Vietnammobiles";
					orderRepository.updateMoreInfo(telco, order.getId());
					break;
				default:
					break;
				}

				invoice.setRefId(response.tracenumber);
				changeStatus(TransactionStatus.APPROVED);
				break;
			default:
				throw new RestException(MerchantCode.TRANSACTION_STATUS_INVALID);
			}

		} catch (Exception e) {
			changeStatus(TransactionStatus.FAILED);
			String message = "Cảnh báo lỗi topup XPAY!\n" + "- Mã GD: %s\n" + "- SĐT: %s\n" + "- Amount: %s\n"
					+ "- Lỗi: %s";
			String messageFormated = String.format(message, invoice.getId(), order.getCustomerId(),
					Utils.VND(invoice.getAmount()), "Lỗi hệ thống, kỹ thuật cần check log!");
			log.error(messageFormated, e);
			xpayChannel.xpayAlert(messageFormated, false);
			throw new RestException(MerchantCode.MERCHANT_ERROR);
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
	public void inquiry() throws RemoteException, JsonProcessingException {
		// TODO Auto-generated method stub

	}

	@Override
	public void guarantee() throws JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

}
