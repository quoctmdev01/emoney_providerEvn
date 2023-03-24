package vn.paytech.provider.gateway.provider.evn;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;

import evnit.webservice.service.ConnectToEVN;
import evnit.webservice.service.ConnectToEVNServiceLocator;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.exception.NotFoundInvoiceException;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.ProviderResponseException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceDetailConfigVO;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
public class EvnhanoiProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnhanoiProvider.class.getName());

	private String[] response = null;

	private List<InvoiceDetailConfigVO> invoiceDetailConfig = new ArrayList<InvoiceDetailConfigVO>();

	private ConnectToEVN soap;

	@Value("${evnhn.serviceCode}")
	private String serviceCode;

	@Value("${evnhn.provider}")
	private String evnProvider;

	@Value("${evnhn.bankcode}")
	private String bankcode;

	@Value("${evnhn.baseUrl}")
	private String baseUrl;

	@PostConstruct
	private void connectENVService() throws ServiceException {
		ConnectToEVNServiceLocator connectToEVNService = new ConnectToEVNServiceLocator();
		connectToEVNService.setConnectToEVNPortEndpointAddress(baseUrl);
		soap = connectToEVNService.getConnectToEVNPort();

		invoiceDetailConfig.add(new InvoiceDetailConfigVO("BILLID", "Mã hóa đơn", "0"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("CURRENCY", "Số tiền", "2"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("KYTT", "Kỳ thanh toán", "1"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MaLoaiHD", "Loại hóa đơn", "3"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Mã khách hàng", "4"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("TENKH", "Tên khách hàng", "5"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DCKH", "Tên khách hàng", "6"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Ngày đầu kỳ", "7"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Ngày cuối kỳ", "8"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Số công tơ", "9"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Số hộ", "10"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Điện tiêu thụ", "11"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chỉ số đầu kỳ", "12"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chỉ số cuối kỳ", "13"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết giá", "14"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết DNTT", "15"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết tiền", "16"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "SĐT", "17"));
	}

	@Override
	public void authorize() throws RemoteException, InterruptedException {
		// TODO Tra cứu hóa đơn còn nợ

		/*
		 * Phục vụ test
		 */
		if (Utils.isDev(env) || Utils.isLocal(env)) {
			switch (order.getCustomerId()) {
			case "PD06000038350":
				response = new String[] { "000", "Thành công", "PD06000038350", "300000", "122815736", "970434",
						"PD0600", "",
						"PD06000038350|Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Nhuệ|Số 14 đường Phùng Hưng, phường Phúc La, quận Hà Đông, thành phố Hà Nội|D06846311",
						"", "",
						"[][][16/10/2021 15/11/2021][16/10/2021 15/11/2021][16/11/2021 15/12/2021][16/11/2021 15/12/2021][16/12/2021 15/01/2022][16/12/2021 15/01/2022]",
						"[1259644862 10/2021 56229084 TD PD06000038350 Công_ty_TNHH_MTV_đầu_tư_phát_triển_thủy_lợi_Sông_Nhuệ _Số_14_đường_Phùng_Hưng,_phường_Phúc_La,_quận_Hà_Đông,_thành_phố_Hà_Nội 0 0 0 0 0      ][1250478339 10/2021 311940 VC][1262647438 11/2021 38273725 TD PD06000038350 Công_ty_TNHH_MTV_đầu_tư_phát_triển_thủy_lợi_Sông_Nhuệ _Số_14_đường_Phùng_Hưng,_phường_Phúc_La,_quận_Hà_Đông,_thành_phố_Hà_Nội 16/10/2021 15/11/2021 19463543 0 18605 30;94;25;62;31;108;116;332;0;1;88;269;0;0;7049;21;7;11;83;0;188;232;802;1;2;36 47;135;25;68;50;124;134;375;0;1;92;279;1;2;7644;21;7;11;86;0;195;249;855;1;2;39 1685;3076;1100;1685;1685;3076;1100;1685;3076;1685;3076;1100;1685;3076;1100;1685;1100 2120;680;280;595;400;160;120;80;40;4100;1700;1900;3440;1440;1280;180;90 3572200;2091680;308000;1002575;674000;492160;132000;134800;123040;6908500;5229200;2090000;5796400;4429440;1408000;303300;99000 0973300576][1253498567 11/2021 532668 VC][1265762575 12/2021 10360174 TD PD06000038350 Công_ty_TNHH_MTV_đầu_tư_phát_triển_thủy_lợi_Sông_Nhuệ _Số_14_đường_Phùng_Hưng,_phường_Phúc_La,_quận_Hà_Đông,_thành_phố_Hà_Nội 16/11/2021 15/12/2021 19463543 0 4842 86;92;195;249;855;7644;279;124;134;375;0;2;1;0;2;1;1;135;47;50;25;68;39 89;95;201;266;911;7746;288;125;138;380;0;4;1;1;2;1;1;135;47;50;25;69;40 1685;3076;1100;1685;1685;3076;1100;1685;1100;1685;3076;1100;1685;1100 2240;680;240;102;360;120;120;80;40;400;320;80;30;30 3774400;2091680;264000;171870;606600;369120;132000;134800;44000;674000;984320;88000;50550;33000 0973300576][1256594300 12/2021 68834 VC][1268863533 1/2022 16902232 TD PD06000038350 Công_ty_TNHH_MTV_đầu_tư_phát_triển_thủy_lợi_Sông_Nhuệ _Số_14_đường_Phùng_Hưng,_phường_Phúc_La,_quận_Hà_Đông,_thành_phố_Hà_Nội 16/12/2021 15/01/2022 19463543 0 7841 2;1;0;1;135;1;266;201;47;50;1;4;40;25;69;125;138;380;911;7746;95;288;89;0;0;0;0;0;0 3;1;0;3;135;1;278;205;47;50;5;9;41;26;69;125;140;386;946;8207;109;335;95;0;0;0;4;11;22 1685;3076;1100;1685;1685;3076;1100;1685;3076;1100;1685;1685;3076;3076;1100 2280;920;320;461;1880;560;240;200;160;80;40;480;160;30;30 3841800;2829920;352000;776785;3167800;1722560;264000;337000;492160;88000;67400;808800;492160;92280;33000 0973300576][1259644868 1/2022 137079 VC][1271898989 2/2022 16902232 TD PD06000038350 Công_ty_TNHH_MTV_đầu_tư_phát_triển_thủy_lợi_Sông_Nhuệ _Số_14_đường_Phùng_Hưng,_phường_Phúc_La,_quận_Hà_Đông,_thành_phố_Hà_Nội 16/12/2021 15/02/2022 19463543 0 7841 2;1;0;1;135;1;266;201;47;50;1;4;40;25;69;125;138;380;911;7746;95;288;89;0;0;0;0;0;0 3;1;0;3;135;1;278;205;47;50;5;9;41;26;69;125;140;386;946;8207;109;335;95;0;0;0;4;11;22 1685;3076;1100;1685;1685;3076;1100;1685;3076;1100;1685;1685;3076;3076;1100 2280;920;320;461;1880;560;240;200;160;80;40;480;160;30;30 3841800;2829920;352000;776785;3167800;1722560;264000;337000;492160;88000;67400;808800;492160;92280;33000 0973300576]" };
				break;
			case "PD02T316265":
				response = new String[] { "000", "Thành công", "PD02T316265", "300000", "2146312", "970434", "PD0200",
						"", "PD02T316265|Nguyễn Tất Tá|300 Lương Yên|PD0233413", "", "", "[09/01/2022 08/02/2022]",
						"[1261116222 2/2022 2146312 TD PD02T316265 Nguyễn_Tất_Tá __300_Lương_Yên 09/01/2022 08/02/2022 19241418 3 939 24196 25135 1678;1734;2014;2536;2834 150;150;300;300;39 251700;260100;604200;760800;110526 0966835888]" };
				break;
			case "PD0100T18706":
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "174308", "970434",
						"PD2900", "", "PD0100T18706|Đặng Thị Thới C4N3|Nội Xá - Xã Vạn Thái|PD0100T1", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD25007605358":
				response = new String[] { "000", "Thành công", "PD25007605358", "300000", "1751048", "970434", "PD2500",
						"", "PD25007605358|Trần Quang Thọ|Thôn Kim Quy M1 C 4B.13 - Xã Minh Tân|PD2535611", null, null,
						"[17/02/2022 16/03/2022][][][]",
						"[1265906370 3/2022 61616 TD PD25007605358 Trần_Quang_Thọ _Thôn_Kim_Quy_M1_C_4B.13_-_Xã_Minh_Tân 17/02/2022 16/03/2022 18290483 1 34 4324 4358 1678 34 57052 0383122936][1518  563144 DD][1524  563144 DD][1525  563144 DD]" };
				break;
			case "PD29007317422":
				response = new String[] { "017", "Hóa đơn đã hết nợ EVN trả về", order.getCustomerId(), "300000",
						"174309", "970434", "PD2900", "",
						"PD29007317422|Đặng Thị Thới Test 1|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317423":
				response = new String[] { "096", "Lỗi hết hạn mức EVN trả về", order.getCustomerId(), "300000",
						"174310", "970434", "PD2900", "",
						"PD29007317423|Đặng Thị Thới Test 2|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317424":
				response = new String[] { "001", "Lỗi khác từ EVN trả về", order.getCustomerId(), "300000", "174311",
						"970434", "PD2900", "",
						"PD29007317424|Đặng Thị Thới Test 3|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317425":
			case "PD29007317426":
				response = new String[] { "096", "Lỗi hết hạn mức EVN trả về", order.getCustomerId(), "300000",
						"174311", "970434", "PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317427":
			case "PD29007317428":
			case "PD29007317429":
				response = new String[] { "017", "Hóa đơn đã hết nợ EVN trả về", order.getCustomerId(), "300000",
						"174311", "970434", "PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317433": // test check timeout
				Thread.sleep(6000);
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "174311", "970434",
						"PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD29007317430": // test check ok -> payment timeout
			case "PD29007317431": // test check ok -> payment ok
			case "PD29007317432": // test check ok -> payment fail
//				response = new String[] {"017","Hóa đơn đã hết nợ EVN trả về",order.getCustomerId(),"300000","174311","970434","PD2900","", order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911","","","[07/09/2021 06/10/2021]","[1248006238 10/2021 174308 TD]"};
//				break;
			
			case "PD29007317434":
			case "PD29007317435":
			case "PD29007317436":
			case "PD29007317437":
			case "PD29007317438":
			case "PD29007317439":
//				response = new String[] { "017", "Hóa đơn đã hết nợ EVN trả về", order.getCustomerId(), "300000",
//						"174311", "970434", "PD2900", "",
//						order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
//						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
//				break;
			case "PD29007317440":
			case "PD29007317441":
			case "PD29007317442":
			case "PD29007317443":
			case "PD29007317444":
			case "PD29007317445":
			case "PD29007317446":
			case "PD29007317447":
			case "PD29007317448":
			case "PD29007317449":
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "123456", "970434",
						"PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 49|Nội Xá - Xã Vạn Thái Test 49|PD2926911", "", "",
						"[07/09/2022 06/10/2022]", "[1248006449 10/2022 123456 TD]" };
				break;
			case "PD29007317450":
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "456789", "970434",
						"PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 50|Nội Xá - Xã Vạn Thái Test 50|PD2926911", "", "",
						"[07/09/2022 06/10/2022]", "[1248006450 10/2022 456789 TD]" };
				break;
			case "PD29007317451":
			case "PD29007317452":
			case "PD29007317453":
			case "PD29007317454":
			case "PD29007317455":
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "13579", "970434",
						"PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 55|Nội Xá - Xã Vạn Thái Test 55|PD2926911", "", "",
						"[07/09/2022 06/10/2022]", "[1248006455 10/2022 13579 TD]" };
				break;
			case "PD29007317456":
			case "PD29007317457":
			case "PD29007317458":
			case "PD29007317459":
			case "PD29007317460":
			case "PD29007317461":
			case "PD29007317462":
			case "PD29007317463":
			case "PD29007317464":
			case "PD29007317465":
			case "PD29007317466":
			case "PD29007317467":
			case "PD29007317468":
			case "PD29007317469":
			case "PD29007317470":
			case "PD29007317471":
			case "PD29007317472":
			case "PD29007317473":
			case "PD29007317474":
				response = new String[] { "000", "Thành công", order.getCustomerId(), "300000", "174311", "970434",
						"PD2900", "",
						order.getCustomerId() + "|Đặng Thị Thới Test 4|Nội Xá - Xã Vạn Thái Test 1|PD2926911", "", "",
						"[07/09/2021 06/10/2021]", "[1248006238 10/2021 174308 TD]" };
				break;
			case "PD25007645014": // for test dont use
				response = soap.getBillV2(order.getCustomerId(), serviceCode, bankcode, "", "", evnProvider);
				break;
			default:
//				response = new String[] {"017","Hóa đơn đã hết nợ EVN trả về",order.getCustomerId(),"300000","174308","970434","PD2900","","PD29007317421|Đặng Thị Thới C4N3|Nội Xá - Xã Vạn Thái|PD2926911","","","[07/09/2021 06/10/2021]","[1248006238 10/2021 174308 TD]"};
				response = soap.getBillV2(order.getCustomerId(), serviceCode, bankcode, "", "", evnProvider);
				break;
			}
//			return;
		} else {
			response = soap.getBillV2(order.getCustomerId(), serviceCode, bankcode, "", "", evnProvider);
		}
		
		if (response == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		
		try {
			log.info(mapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(Utils.isNotEmpty(response[8])) {
			String[] totalInfo = response[8].split("\\|");
			String userName = totalInfo[1];
			String userAddress = totalInfo[2];
			order.setPayerName(userName);
			order.setPayerAddress(userAddress);
		}
		
		
		if(response!=null) {
				switch (response[0]) {
				case "017":
					throw new RestException(MerchantCode.INVOICE_PAID);
				case "018":
					throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
				case "096":
					throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response[1]);
				default:
					if(!response[0].equals("000"))
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, response[1]);
					break;
				}
				
//				if (!(response[0].equals("017") || response[0].equals("000"))) {
//					if (response[0].equals("017")) {
//						throw new RestException(MerchantCode.INVOICE_PAID);
//					} else if (response[0].equals("018")) {
//						throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
//					}
//					else if (response[0].equals("096")) {
//						throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response[1]);
//					}
//
//					throw new RestException(MerchantCode.MERCHANT_ERROR.code, response[1]);
//				}
			
			String listDeptInvoice = response[12];
			String[] lstInvoices = null;
			lstInvoices = listDeptInvoice.split("]\\[");
			
			if (lstInvoices.length == 0) {
				throw new NotFoundInvoiceException(i18n.msg("merchant_customer_not_found"));
			}
		}
		
		if (response[0].equals("017")) {
			throw new RestException(MerchantCode.INVOICE_PAID);
		}
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, JsonProcessingException, InterruptedException, RemoteException {
		try {
			String customerId = order.getCustomerId();
			
			log.info("order.getBillData size: " + order.getBillData().size());
			log.info("invoiceDetail size: " + invoiceDetail.size());
			
//			if(invoiceDetail.size() != order.getBillData().size()) {
//				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT);
//			}
			
			String channel = "EPOINT";
			Long amount = invoice.getAmount();
			
			log.info("customerId: " + customerId + ", serviceCode: " + serviceCode + ", amount: " + String.valueOf(amount) + ", invoiceID: " + invoice.getId() + 
					", bankcode: " + bankcode + ", billID: " + invoice.getBillId() + ", evnProvider: " + evnProvider);
			if ((Utils.isDev(env) || Utils.isLocal(env)) && invoice != null){
				String[] paymentResult = null;
				paymentResult = new String[] {"000", "Thành công"};
				
//				paymentResult[0] = "111";
//				paymentResult[1] = "Thất bại";
				
				switch (customerId) {
				case "PD29007317430":
					Thread.sleep(30000);
					break;
				case "PD29007317432":
					paymentResult[0] = "017";
					paymentResult[1] = "Test mã lỗi 017";
					break;
				case "PD29007317433":
					paymentResult[0] = "018";
					paymentResult[1] = "Test mã lỗi 018";
					break;
				case "PD29007317434":
					paymentResult[0] = "019";
					paymentResult[1] = "Test mã lỗi 019";
					break;
				case "PD29007317435":
					paymentResult[0] = "020";
					paymentResult[1] = "Test mã lỗi 020";
					break;
				case "PD29007317436":
					paymentResult[0] = "021";
					paymentResult[1] = "Test mã lỗi 021";
					break;
				case "PD29007317437":
					paymentResult[0] = "022";
					paymentResult[1] = "Test mã lỗi 022";
					break;
				case "PD29007317438":
					paymentResult[0] = "071";
					paymentResult[1] = "Test mã lỗi 071";
					break;
				case "PD29007317439":
					paymentResult[0] = "096";
					paymentResult[1] = "Test mã lỗi 096";
					break;
				case "PD29007317440":
					paymentResult[0] = "025";
					paymentResult[1] = "Test mã lỗi 025";
					break;
				default:
					break;
				}
				
				String response = mapper.writeValueAsString(paymentResult);
				if (paymentResult == null) {
					changeStatus(TransactionStatus.FAILED);
					throw new ProviderResponseException(i18n.msg("provider_payment_response_null", response));
				}
				
				
				/**
				 * FAILED
				 * 017: hết nợ
				 * 018: không tồn tại khách hàng
				 * 019: không tồn tại hóa đơn
				 * 020: phải thanh toán hóa đơn xa nhất
				 * 021: thanh toán phí đóng cắt trước
				 * 022: thanh toán tiền điện và vô công trước khi thanh toán phí này
				 * 071: tổng nợ khác tổng trả
				 * 096: lỗi hạn mức / lỗi khác
				 * 
				 * PENDING
				 * 025: Hoá đơn đã được chấm bởi đơn vị khác / Hoá đơn đã được chấm trước đó. / Hoá đơn đã được chấm nhưng chưa xoá.
				 */
				if (!paymentResult[0].equals("000")) {
					switch (paymentResult[0]) {
					case "017":
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(MerchantCode.INVOICE_PAID); // 403 
//					case "018":
//						changeStatus(TransactionStatus.FAILED);
//						throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND); // 414
//					case "019":
//						changeStatus(TransactionStatus.FAILED);
//						throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND); // 604
//					case "020":
//					case "021":
//					case "022":
//					case "071":
//						changeStatus(TransactionStatus.FAILED);
//						throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
					case "096":
						changeStatus(TransactionStatus.FAILED);
						throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, paymentResult[1]);  // 409
					case "025":
						changeStatus(TransactionStatus.PENDING);
						throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, paymentResult[1]); 	// 606
						
					case "018":
					case "019":
					case "020":
					case "021":
					case "022":
					case "071":
					default:
						changeStatus(TransactionStatus.FAILED);
						throw new ProviderFailedResultException(paymentResult[1]);			// 603
					}
				}
				
				
				changeStatus(TransactionStatus.APPROVED);
				return;
			}
			log.info("Request payBill " + customerId + " START doPaymentV2");
			// TODO Gạch nợ hóa đơn
			String[] paymentResult = soap.doPaymentV2(customerId, serviceCode, String.valueOf(amount), invoice.getId()// ma
					, DateUtils.toNow(), channel, null // "ma khu vuc giao dich"
					, null// "user address"
					, bankcode// "ma ngan hang"
					, invoice.getBillId(), null// "back up code"
					, evnProvider);
			String response = mapper.writeValueAsString(paymentResult);
			invoice.setResponseData(response);
			log.info(response);
			log.info("customerId " + customerId + " END doPaymentV2");
			log.info("doPaymentV2 - customerId: " + customerId + ", serviceCode: " + serviceCode + ", amount: " + amount + ", invoiceId: " + invoice.getId()
									+ ", channel: " + channel + ", bankcode: " + bankcode + ", billId: " + invoice.getBillId()
									+ ", evnProvider: " + evnProvider
					);
			invoice.setResponseDate(new Date());
			
			if (paymentResult == null) {
				changeStatus(TransactionStatus.FAILED);
				throw new ProviderResponseException(i18n.msg("provider_payment_response_error", response));
			}
			/**
			 * FAILED
			 * 017: hết nợ
			 * 018: không tồn tại khách hàng
			 * 019: không tồn tại hóa đơn
			 * 020: phải thanh toán hóa đơn xa nhất
			 * 021: thanh toán phí đóng cắt trước
			 * 022: thanh toán tiền điện và vô công trước khi thanh toán phí này
			 * 071: tổng nợ khác tổng trả
			 * 096: lỗi hạn mức / lỗi khác
			 * 
			 * PENDING
			 * 025: Hoá đơn đã được chấm bởi đơn vị khác / Hoá đơn đã được chấm trước đó. / Hoá đơn đã được chấm nhưng chưa xoá.
			 */
			if (!paymentResult[0].equals("000")) {
				switch (paymentResult[0]) {
				case "017":
					
					// check xem có phải bên mình chấm nợ hay ko
					
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.INVOICE_PAID); // 403 
//				case "018":
//					changeStatus(TransactionStatus.FAILED);
//					throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND); // 414
//				case "019":
//					changeStatus(TransactionStatus.FAILED);
//					throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND); // 604
//				case "020":
//				case "021":
//				case "022":
//				case "071":
//					changeStatus(TransactionStatus.FAILED);
//					throw new RestException(ProviderCode.PROVIDER_AMOUNT_INVALID);
				case "096":
					changeStatus(TransactionStatus.FAILED);
					throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, paymentResult[1]);  // 409
				case "025":
					changeStatus(TransactionStatus.PENDING);
					throw new ProviderPendingResultException(ProviderCode.PROVIDER_PENDING_RESULT.code, paymentResult[1]); 	// 606
					
				case "018":
				case "019":
				case "020":
				case "021":
				case "022":
				case "071":
				default:
					changeStatus(TransactionStatus.FAILED);
					throw new ProviderFailedResultException(paymentResult[1]);			// 603
				}
			}

			invoice.setRefId(paymentResult[2]);
			changeStatus(TransactionStatus.APPROVED);
		} catch (RemoteException e) {
			log.info(e.getMessage(), e);
			changeStatus(TransactionStatus.PENDING);
			throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT);
		}
	}

	@Override
	public void parse() {
		if (response == null) {
			log.info("response null");
		}
		// TODO parse response từ api của provider
		String[] totalInfo = response[8].split("\\|");

		String userCode = response[2];
		invoice.setCustomerId(userCode);
		String totalDept = response[4];
		String maDviQly = response[6];
		String userName = totalInfo[1];
		String userAddress = totalInfo[2];
		String listDeptInvoice = response[12];
		if (listDeptInvoice != null) {
			String[] lstInvoices = listDeptInvoice.split("]\\[");

			if (lstInvoices.length == 0) {
				throw new NotFoundInvoiceException(i18n.msg("merchant_customer_not_found"));
			}

			for (String invoice : lstInvoices) {
				List<VO> lstVO = new ArrayList<VO>();
				invoice = invoice.replace("[", "").replace("]", "");
				String[] arrInvoice = invoice.split(" ");
				for (InvoiceDetailConfigVO item : invoiceDetailConfig) {
					int index = Integer.parseInt(item.getMapKey());
					if (arrInvoice.length <= index) {
						continue;
					}
					String type = item.getType();
					String key = item.getKey();
					String data = arrInvoice[index];
					if (type.equals("DATE") && data.contains("T00:00:00+07:00")) {
						// 2019-02-08T00:00:00+07:00
						data = data.replace("T00:00:00+07:00", "");
						Date date = DateUtils.toDate(data, JConstants.YYYY_MM_DD);
						data = DateUtils.toString(date, JConstants.DD_MM_YYYY);
					}
					VO detail = new VO(key, data, type); // Mã hóa đơn
					if (Utils.isNotEmpty(data))
						lstVO.add(detail);
				}
				invoiceDetail.add(lstVO);
			}

			// custom add thêm mã đơn vị quản lý
			List<VO> lstVO = new ArrayList<VO>();
			VO detail = new VO("Mã ĐVQL", maDviQly, "STRING");
			lstVO.add(detail);
			invoiceDetail.add(lstVO);
		}
		
		removeBillNotTD();
		
		Long totalAmountSumByBill = sumTotalAmount();
		
		invoice.setPayerAddress(userAddress);
		invoice.setPayerName(userName);
		// update khi so tien dang chua xac dinh
		if (invoice.getAmount() == null && response[0].equals("000")) {
			if (totalDept == null) {
				totalDept = "0";
			} else {
				totalDept = String.valueOf(totalAmountSumByBill);
			}
			Long totalAmount = Long.parseLong(totalDept);
			invoice.setAmount(totalAmount);
		}
	}
	
	private Long sumTotalAmount() {
		Long totalAmountSumByBill = 0L;
		for(int i = invoiceDetail.size() - 1; i >= 0; i--) {
			List<VO> invoiceItem = invoiceDetail.get(i);
			for(VO item: invoiceItem) {
				if(item.getType().equals("CURRENCY")) {
					totalAmountSumByBill += Long.parseLong(item.getValue());
				}
			}
		}
		return totalAmountSumByBill;
	}
	
	// loại bỏ các bill ko phải TD
	private void removeBillNotTD() {
		for(int i = invoiceDetail.size() - 1; i >= 0; i--) {
			List<VO> invoiceItem = invoiceDetail.get(i);
			boolean hasAmount = false;
			for(VO item: invoiceItem) {
				if((item.getType().equals("LOAIHD") && !item.getValue().equals("TD"))) {
					invoiceDetail.remove(i);
					break;
				}
			
				if(item.getType().equals("CURRENCY")) {
					hasAmount = true;
				}
			}
			if(!hasAmount) {
				invoiceDetail.remove(i);
			}
		}
	}

	@Override
	public void cancel() throws RemoteException, JsonProcessingException {
		// TODO hủy gạch nợ nếu provider hỗ trợ
		log.info("Cancel request: " + Utils.getRefundId(invoice.getId()) + " " + invoice.getCustomerId());
		if(Utils.isNotProduct(env)) {
			switch (invoice.getCustomerId()) {
			case "PD02T316265": 																		// thành công 000
				changeStatus(TransactionStatus.REFUNDED);
				return;
			case "PD0100T18706":																		// case 018
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
			case "PD25007605358":
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND.code, "Không tồn tại hóa đơn hủy chấm nợ");	// case 017
			case "PD29007317441":
				throw new RestException(EvnCode.EVN_ONLY_CANCEL_ELECTRIC.code, "Chỉ có thể hủy hóa đơn tiền điện");	// case 070
			case "PD29007317442":
				throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Hoá đơn đã xoá nợ không được phép huỷ chấm nợ");		// case 071
			case "PD29007317443":
				throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID.code, "Hết thời gian  hủy chấm");	// case 072
			case "PD29007317444":
				throw new RestException("602", "Lỗi");													// case 096
			case "PD29007317445":
				throw new RestException("602", "Lỗi");
			case "PD29007317446":
				throw new RestException("606", "Nhà cung cấp phản hồi không hợp lệ, cần kiểm tra lại");
			default:
				throw new RestException("099", "Lỗi không xác định EVN trả về");		
			}
			
		} else {
			String[] result = null;
			try {
				result = soap.revert(invoice.getCustomerId(), serviceCode, Utils.getRefundId(invoice.getId()),
						invoice.getRefId(), DateUtils.toNow(), evnProvider);
			} catch (Exception e) {
				log.error(e.getMessage(), e);
				result = null;
			}
			
			if(result == null) {
				changeStatus(TransactionStatus.REFUND_PENDING);
				throw new RestException(ProviderCode.PROVIDER_PENDING_RESULT.code, "Nhà cung cấp phản hồi không hợp lệ, cần kiểm tra lại");
			}
			
			log.info("Revert response: " + mapper.writeValueAsString(result));
			if (result == null) {
				throw new NotFoundInvoiceException(i18n.msg("merchant_error"));
			}
			if (!result[0].equals("000")) {
				switch (result[0]) {
				case "017":
					throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND.code, result[1]);
				case "070":
					throw new RestException(EvnCode.EVN_ONLY_CANCEL_ELECTRIC.code, "Chỉ có thể hủy hóa đơn tiền điện");
				case "072":
					throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID.code, result[1]);
				case "018":
					throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
				case "071":
					throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, result[1]);
				case "096":
					throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, result[1]);
				default:
					throw new RestException(CommonCode.SYSTEM_ERROR.code, result[1]);
				}
			}
			changeStatus(TransactionStatus.REFUNDED);
		}
	}
	
	@Override
	public void inquiry() throws RemoteException, JsonProcessingException {
		log.info("inquiry EVN");
//		response = soap.getBillV2("PE09000028604", serviceCode, bankcode, "", "", evnProvider);
		response = soap.dailyPayment("18/07/2022", "18/07/2022", bankcode, "PD21007772158", null);
		
//		String[][] response = soap.billDetail2("PD2000", "PD20007525393", null);
		log.info(mapper.writeValueAsString(response));
	}

}
