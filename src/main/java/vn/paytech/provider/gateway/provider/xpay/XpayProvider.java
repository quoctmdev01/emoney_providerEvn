package vn.paytech.provider.gateway.provider.xpay;

import java.io.IOException;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;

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
import vn.paytech.provider.gateway.channel.XpayChannelV123;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.xpay.Response;
import vn.paytech.provider.gateway.io.xpay.v123.CheckTransResponse;
import vn.paytech.provider.gateway.io.xpay.v123.RequestType;
import vn.paytech.provider.gateway.io.xpay.v123.TopupResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.repository.OrderRepository;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

//@Component
//@Scope("prototype")
@Slf4j
@RefreshScope
public class XpayProvider extends CoreProvider {
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	XpayChannelV123 xpayChannel;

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

//		if (Utils.isNotProduct(env)) {
//			changeStatus(TransactionStatus.APPROVED);
//			return;
//		}

		TransactionStatus status = TransactionStatus.valueOf(invoice.getStatus());
		
//		XpayChannelV123 xpayChannel = (XpayChannelV123)context.getBean(XpayChannelV123.class);

//		try {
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
				
//				if (Utils.isNotProduct(env)) {
//					log.info("Giao dịch " + invoice.getId() + " thất bại ==> XPAY ==> thành công!!!");
//					changeStatus(TransactionStatus.APPROVED);
//					return;
//				}
				
				// check nhà mạng
				String telcoCode = "VINA";
//				if(Utils.isProduct(env)) {
					telcoCode = xpayChannel.getTelco(invoice.getId(), order.getCustomerId());
//				}
				String providerCode = "";
				switch (telcoCode) {
				case "MOBI":
					providerCode = "MOBIDATA";
					break;
				case "VTEL":
					providerCode = "VTELDATA";
					break;
				case "VINA":
					providerCode = "VINADATA";
					break;
				default:
					break;
				}
				String requestType = order.getProviderCode().equalsIgnoreCase(JConstants.TOPUP) ? RequestType.TOPUP : RequestType.TOPUP_DATA;
				TopupResponse response = xpayChannel.Topup(invoice.getId(), order.getCustomerId(), order.getAmount() + "", telcoCode, requestType, providerCode);
				
				invoice.setResponseData(mapper.writeValueAsString(response));
				
				// update data in table order
				String telco = response.product_type;
				
				String moreInfo = response.message;
//				order.setMoreInfo(moreInfo);
//				orderRepository.updateMoreInfo(moreInfo, order.getId());

				// ten nha mang
//				String moreInfo = "";
//
//				switch (telco) {
//				case "VINA":
//					moreInfo = "Vinaphone";
//					order.setMoreInfo(moreInfo);
//					orderRepository.updateMoreInfo(moreInfo, order.getId());
//					break;
//				case "MOBI":
//					moreInfo = "Mobifone";
//					orderRepository.updateMoreInfo(moreInfo, order.getId());
//					break;
//				case "VTEL":
//					moreInfo = "Viettel";
//					orderRepository.updateMoreInfo(moreInfo, order.getId());
//					break;
//				case "HTEL":
//					moreInfo = "Vietnamobile";
//					orderRepository.updateMoreInfo(moreInfo, order.getId());
//					break;
//				case "GTEL":
//					moreInfo = "Vietnamobile";
//					orderRepository.updateMoreInfo(moreInfo, order.getId());
//					break;
//				default:
//					break;
//				}

				invoice.setRefId(response.tracenumber);
				
				if (Integer.parseInt(response.state) != 0) {
					switch (Integer.parseInt(response.state)) {
					case 9:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID.code, response.state + "-" + response.message);
					case 2:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(MerchantCode.TELCO_MAINTAIN.code, response.state + "-" + response.message);
					case 4:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response.state + "-" + response.message);
					case 5:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(ProviderCode.PROVIDER_THUE_BAO_KHOA_NAP_THE.code, response.state + "-" + response.message);
					case 8:
					case 13:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(MerchantCode.MERCHANT_CUSTOMER_INVALID.code, response.state + "-" + response.message);
					case 15:
					case 80:
					case 81:
					case 99:
						changeStatus(TransactionStatus.PENDING);
						throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code
								, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, response.state + "-" + response.message)
//								, response.message
								);
					case 6:
					case 7:
					case 12:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY.code, response.state + "-" + response.message);
					default:
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code
								, i18n.msg(ProviderCode.PROVIDER_FAILED_RESULT.code, response.state + "-" + response.message)
//								, response.message
								);
					}
				}

				if (status == TransactionStatus.FAILED && useBackup) {
					String messageFormated = String.format("Giao dịch %s thất bại ==> chuyển hướng XPAY",
							invoice.getId());
					log.info(messageFormated);
					xpayChannel.xpayAlert(messageFormated, false);
				}

				
				changeStatus(TransactionStatus.APPROVED);
				break;
			default:
				throw new RestException(MerchantCode.TRANSACTION_STATUS_INVALID);
			}

//		} catch (Exception e) {
//			changeStatus(TransactionStatus.FAILED);
//			String message = "Cảnh báo lỗi topup XPAY!\n" + "- Mã GD: %s\n" + "- SĐT: %s\n" + "- Amount: %s\n"
//					+ "- Lỗi: %s";
//			String messageFormated = String.format(message, invoice.getId(), order.getCustomerId(),
//					Utils.VND(invoice.getAmount()), "Lỗi hệ thống, kỹ thuật cần check log!");
//			log.error(messageFormated, e);
//			xpayChannel.xpayAlert(messageFormated, false);
//			throw new RestException(MerchantCode.MERCHANT_ERROR);
//		}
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
	public void inquiry() throws NoSuchAlgorithmException, IOException {
//		XpayChannelV123 xpayChannel = (XpayChannelV123)context.getBean(XpayChannelV123.class);
		
			
			CheckTransResponse response = xpayChannel.checkTrans(invoice, "topup", DateUtils.toDateYYYYMM(invoice.getUpdateDate()));
//			response.state = "12"; // for testing
			if (Integer.parseInt(response.state) == 0) {
//				response.data.state = "0"; // for test success
				switch (Integer.parseInt(response.data.state)) {
				case 0:
					if(!invoice.getStatus().equals(TransactionStatus.APPROVED.name())) {
						changeStatus(TransactionStatus.APPROVED);
					}
					break;
				case 9:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID.code, response.data.message);
				case 2:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.TELCO_MAINTAIN.code, response.data.message);
				case 4:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response.data.message);
				case 5:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_THUE_BAO_KHOA_NAP_THE.code, response.data.message);
				case 8:
				case 13:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.MERCHANT_CUSTOMER_INVALID.code, response.data.message);
				case 15:
				case 80:
				case 81:
				case 99:
					changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, i18n.msg(ProviderCode.PROVIDER_PENDING_RESULT.code, response.state));
				case 95:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, response.data.message);
				case 6:
				case 7:
				case 12:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_FAILED_CAN_RETRY.code, response.data.message);
				default:
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, response.data.message);
				}
			} else {
				
			}
	}

	@Override
	public void guarantee() throws JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

}
