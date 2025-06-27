package vn.paytech.provider.gateway.provider.evn;

import java.io.IOException;
import java.lang.reflect.Field;
import java.rmi.RemoteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBException;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import vn.paytech.provider.gateway.channel.EvncpcChannel;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants.EnumStatusInquiry;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.config.ResponseWrapper;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evncpc.BankResponse;
import vn.paytech.provider.gateway.io.evncpc.Data;
import vn.paytech.provider.gateway.io.evncpc.DataTienDatCoc;
import vn.paytech.provider.gateway.io.evncpc.HoaDon;
import vn.paytech.provider.gateway.io.evncpc.Khachhang;
import vn.paytech.provider.gateway.io.evncpc.request.BankCancelRequest;
import vn.paytech.provider.gateway.io.evncpc.request.BankConfirmRequest;
import vn.paytech.provider.gateway.io.evncpc.response.BankCancelResponse;
import vn.paytech.provider.gateway.io.evncpc.response.BankCheckConfirmResponse;
import vn.paytech.provider.gateway.io.evncpc.response.BankConfirmResponse;
import vn.paytech.provider.gateway.io.evncpc.response.BankResponseTienDatCoc;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.AESDecryptor;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceDetailConfigVO;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
public class EvncpcProvider extends CoreProvider {
	@Autowired
	EvncpcChannel evncpcChannel;
	
	static Logger log = LoggerFactory.getLogger(EvncpcProvider.class.getName());
	
	String transactionCode;
	
	private List<InvoiceDetailConfigVO> invoiceDetailConfig = new ArrayList<InvoiceDetailConfigVO>();
	
	private List<GuaranteeData> listGuarantee = new ArrayList<GuaranteeData>();
	
	@Value("${evncpc.bankid}")
	private String bankid;
	
	@Value("${evncpc.decryptKey}")
	private String decryptKey;
	
	@Value("${evncpc.isFailed}")
	private int isFailed;
	
	@Value("${evncpc.rateGuarantee}")
	private int rateGuarantee;
	
	
	@PostConstruct
	private void init() throws ServiceException {
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("BILLID", "Mã hóa đơn", "HOADONID"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("CURRENCY", "Số tiền", "SOTIEN"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("KYTT", "Kỳ thanh toán", "KYTT"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MaLoaiHD", "Loại hóa đơn", "LOAI_HDON"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("TENKH", "Tên khách hàng", "TENKH"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DCKH", "Địa chỉ khách hàng", "DIACHIKH"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MADL", "Mã điện lực", "MADL"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("PHIEN", "Phiên", "PHIEN"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("SOGHICS", "Số ghi chỉ số", "SOGHICSCMIS"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DANHSO", "Danh số", "DANHSO"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("SOCONGTO", "Số công tơ", "SOCONGTO"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("PHONE", "SĐT", "DIENTHOAI"));
		
		String bankId = String.valueOf(evncpcChannel.getBankId());
//		listGuarantee.add(new GuaranteeData(bankId, "Đà Nẵng", "PP", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Quảng Bình", "PC01", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Quảng Trị", "PC02", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Huế", "PC03", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Quảng Nam", "PC05", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Quảng Ngãi", "PC06", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Bình Định", "PC07", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Phú Yên", "PC08", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Gia Lai", "PC10", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Kon Tum", "PC11", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Đăk Lăk", "PC12", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Đăk Nông", "PC13", null, null, null, null, null));
//		listGuarantee.add(new GuaranteeData(bankId, "Khánh Hòa", "PQ", null, null, null, null, null));
		
		listGuarantee.add(new GuaranteeData(bankId, "Đà Nẵng", "PP", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Quảng Trị", "PC02", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Huế", "PC03", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Quảng Ngãi", "PC06", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Gia Lai", "PC10", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Đăk Lăk", "PC12", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Khánh Hòa", "PQ", null, null, null, null, null));
		listGuarantee.add(new GuaranteeData(bankId, "Ninh Thuận", "PB18", null, null, null, null, null));
	}

	@Override
	public void authorize() throws RemoteException, InterruptedException, JsonProcessingException, Exception {
		String idHoaDon = invoice.getBillId();
		
		BankResponse dataSet = getBankRequestDataSet();
		
		switch (dataSet.getStatuscode()) {
		case 0: // thành công
			
			if (dataSet.getData() == null) {
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Lỗi nhà cung cấp | Data is null");
			}
			
			Khachhang khachHang = dataSet.getData().getKhachhangs();
			
			if(khachHang == null) {
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tồn tại/Không lấy được thông tin khách hàng");
			}

			if (!khachHang.getMAKH().equals(order.getCustomerId())) {
				throw new RestException(CommonCode.SYSTEM_ERROR.code,
						"Mã khách hàng không khớp, vui lòng kiểm tra lại");
			}

			
			long totalAmount = 0L;
			
			String payerName = khachHang.getTENKH();
			String payerAddress = khachHang.getDIACHIKH();
			order.setPayerName(payerName);
			order.setPayerAddress(payerAddress);
			invoice.setPayerName(payerName);
			invoice.setPayerAddress(payerAddress);
			invoice.setPayerId(khachHang.getMADL());
			
			List<HoaDon> hoaDons = dataSet.getData().getHoaDons();
			if(hoaDons == null || hoaDons.size() < 1) {
				throw new RestException(MerchantCode.INVOICE_PAID, order);
			}
			
			/**
			 * Cập nhật dữ liệu hóa đơn 
			 */
			HoaDon hoaDonXaNhat 	= hoaDons.get(0);
			String MAHD_XaNhat 		= hoaDonXaNhat.getMAHD();
			String Nam_XaNhat 		= MAHD_XaNhat.substring(0, 2);
	        String Thang_XaNhat 	= MAHD_XaNhat.substring(2, 4);
			
			for(HoaDon hoaDon: hoaDons) {
				Calendar calendar = Calendar.getInstance();
				String namCalendar = String.valueOf(calendar.get(Calendar.YEAR));
				String MAHD 	= hoaDon.getMAHD();
				String Nam 		= MAHD.substring(0, 2);
		        String Thang 	= MAHD.substring(2, 4);
		        if(Thang.equals("12")) {
		        	namCalendar = String.valueOf(Integer.parseInt(namCalendar) - 1);
		        }
		        
		        List<VO> lstVO = new ArrayList<VO>();
				if(order.isKyXaNhat()) {
					if (Thang.equals(Thang_XaNhat) && Nam.equals(Nam_XaNhat)) {
						if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(hoaDon.getHOADONID()))) {
							// giải mã tiền thanh toán
							long amountHD = converAmount(hoaDon.getSOTIENEnc());
							
							totalAmount += amountHD;
							for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
								String type = item.getType();
								String key = item.getKey();
								String data = null;
								
								switch (type) {
								case "KYTT":
									data = Thang + "/" + namCalendar;
									break;
								case "PHONE":
									data = khachHang.getDIENTHOAI();
									break;
								case "MADL":
									data = khachHang.getMADL();
									break;
								case "PHIEN":
									data = khachHang.getPHIEN();
									break;
								case "CURRENCY":
									data = String.valueOf(amountHD);
									break;
								default:
									try {
										Field fieldBill = hoaDon.getClass().getDeclaredField(item.getMapKey());
										fieldBill.setAccessible(true);
									    data = (String) fieldBill.get(hoaDon);
									} catch (Exception e) {
//										log.warn(e.getMessage(), e);
										continue;
									}
									break;
								}
								
								VO detail = new VO(key, data, type);
								if(Utils.isNotEmpty(data))
									lstVO.add(detail);
							}
						
							invoiceDetail.add(lstVO);
						}
					}
				} else {
					if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(hoaDon.getHOADONID()))) {
						// giải mã tiền thanh toán
						long amountHD = converAmount(hoaDon.getSOTIENEnc());
						
						totalAmount += amountHD;
						for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
							String type = item.getType();
							String key = item.getKey();
							String data = null;
							switch (type) {
							case "KYTT":
								data = Thang + "/" + namCalendar;
								break;
							case "PHONE":
								data = khachHang.getDIENTHOAI();
								break;
							case "MADL":
								data = khachHang.getMADL();
								break;
							case "PHIEN":
								data = khachHang.getPHIEN();
								break;
							case "CURRENCY":
								data = String.valueOf(amountHD);
								break;
							default:
								try {
									Field fieldBill = hoaDon.getClass().getDeclaredField(item.getMapKey());
									fieldBill.setAccessible(true);
								    data = (String) fieldBill.get(hoaDon);
								} catch (Exception e) {
//									log.warn(e.getMessage(), e);
									continue;
								}
								break;
							}
							
							
							VO detail = new VO(key, data, type);
							if(Utils.isNotEmpty(data))
								lstVO.add(detail);
						}
					
						invoiceDetail.add(lstVO);
					}
				}
			}
			
			invoice.setAmount(totalAmount);
			
			break;
			
		case 3: // không tìm thấy mã KH
			throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "Không tồn tại/Không lấy được thông tin khách hàng");
			
		case 5: // không tìm thấy mã KH
			throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, "Vượt quá số tiền đặt cọc");
			
		case 1:
			// Trạng thái 1: Mã khách hàng bàn giao cho TCT khác
			throw new RestException(MerchantCode.MERCHANT_MADL_INVALID.code, "Mã khách hàng đã được bàn giao cho ĐL khác");

			
		// BankId không phù hơp
		// Chưa kích hoạt cổng
		// Đơn vị chưa thực hiện chức năng này
		//case 1: 
		default:
			throw new RestException(CommonCode.SYSTEM_ERROR.code, dataSet.getStatuscode() + " - " + dataSet.getMessage());
		}
		
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException,
			JsonProcessingException, InterruptedException, Exception {		
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if(affectedRow < 1) {
			log.info("!! Update Database Failed !!");
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		String hoadon_id = invoice.getBillId();
		
		String context = "bankconfirm";
		String MADL = "";
		String MaLoaiHD = "";
		
		// Lấy index chứa hóa đơn hiện tại trong mảng hóa đơn
		List<List<VO>> billData = order.getBillData();
		Integer indexHasBill = null;
		for(int i=0; i < billData.size(); i++) {
			boolean detected = false;
			List<VO> lstVO = billData.get(i);
			for(VO vo: lstVO) {
				if(vo.getType().equals("BILLID") && vo.getValue().equals(hoadon_id)) {
					detected = true;
					indexHasBill = i;
					break;
				}
			}
			if(detected) {
				break;
			}
		}
		if(indexHasBill == null) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Không lấy được thông tin loại hóa đơn!");
		}
		
		List<VO> listVOHasBill = billData.get(indexHasBill);
		
		// Lấy thông tin loại hóa đơn
		for(VO vo: listVOHasBill) {
			if(vo.getType().equals("MaLoaiHD")) {
				MaLoaiHD = vo.getValue();
				break;
			}
		}
		
		if(Utils.isEmpty(MaLoaiHD)) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Không lấy được thông tin mã loại hóa đơn!");
		}
		
		// Lấy thông tin mã đơn vị quản lý
		for(VO vo: listVOHasBill) {
			if(vo.getType().equals("MADL")) {
				MADL = vo.getValue();
				break;
			}
		}
		
		// Nếu là TD và VC thì phải lấy mã đơn vị quản lý để sử dụng cho hàm bankconfirm_dichvu
		if(!MaLoaiHD.equals("TD") && !MaLoaiHD.equals("VC")) {
			// Lấy thông tin mã đơn vị quản lý
//			for(VO vo: listVOHasBill) {
//				if(vo.getType().equals("MADL")) {
//					MADL = vo.getValue();
//					break;
//				}
//			}
//			
//			if(Utils.isEmpty(MADL)) {
//				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Không lấy được thông tin mã đơn vị quản lý!");
//			}
			
			context = "bankconfirm_dichvu";
		}
		
		if(Utils.isEmpty(MADL)) {
			throw new RestException(CommonCode.SYSTEM_ERROR.code, "Không lấy được thông tin mã đơn vị quản lý!");
		}
		
		String ma_khang = order.getCustomerId();
		String kieuthu = "VIDIENTU"; // COUNTER | VIDIENTU
		String macn = order.getChannel();
		String magiaodich = invoice.getId();
		String ngaygio = DateUtils.formatDate(new Date(), JConstants.GLOBAL_FORMAT);
		Long sotien = invoice.getAmount();
		
		BankConfirmRequest bankConfirmRequest = BankConfirmRequest.builder()
				.pma_dviqly(MADL)
				.pma_khang(ma_khang)
				.pid_hdon(hoadon_id)
				.pso_tien(sotien)
				.pngaygio(ngaygio)
				.pmagiaodich(magiaodich)
				.pmacn(macn)
				.pkieuthu(kieuthu)
				.pbankid(bankid)
				.build();
		
		ResponseWrapper<String> response = evncpcChannel.bankConfirm(bankConfirmRequest, context);
		
		BankConfirmResponse bankConfirmResponse = null;
		try {
			bankConfirmResponse = mapper.readValue(response.getBody(), BankConfirmResponse.class);
		} catch (Exception e) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN CPC thông báo lỗi: " + response.getBody());
		}
		
		log.info(">> EVNCPC BankResponse: {}", mapper.writeValueAsString(bankConfirmResponse));
		
		invoice.setResponseApprove(response.getBody());
		
		int status = bankConfirmResponse.getStatuscode();
		
		// thành công
		if (response.getStatusCode() == 200) {
			if (status == 0) {
				affectedRow = changeStatus(TransactionStatus.APPROVED);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
			}else {
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Có lỗi bất thường xảy ra: " + status);
			}
		}
		else {
			switch (status) {
			case 1: // bankid không phù hợp - Chưa kích hoạt cổng - Đơn vị chưa được thực hiên tính  năng
			case 4: // Tien no <> tien ngan hang - Không tồn tại hóa đơn - Hóa đơn hết nợ - Hóa đơn thu qua NH Khác
			case 6:	// Ngay Nop <> Ngay he thong (Chi cho huy cac hoa don trong ngay)
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new ProviderFailedResultException("Nhà cung cấp phản hồi mã lỗi: " + status +" - "+ bankConfirmResponse.getMessage());
			case 3:	// Khong tim thay thong tin khach hang
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);

			case 20:// Hoa don nay da gach no ----> Ngan hang ko the xoa
				changeStatus(TransactionStatus.FAILED);
				throw new RestException(MerchantCode.INVOICE_PAID);
			
			case 5:	// Hết hạn mức
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code,
						"Vượt quá số tiền đặt cọc");
			
			case 99: // lỗi khác
			case -1: // lỗi khác do hệ thống
			case 7:	// EVN CPC: Khong ket noi duoc database
			default:
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp phản hồi mã lỗi: " + response.getStatusCode() +" - "+ bankConfirmResponse.getMessage());
			}
		}
		
		
	}

	@Override
	public void parse() throws ParserConfigurationException, SAXException, IOException, DOMException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancel() throws RemoteException, Exception {
		int affectedRow = 0;
		String context = "bankcancel";
		
		BankCancelRequest bankCancelRequest = BankCancelRequest.builder()
				.pma_dviqly(invoice.getPayerId())
				.pma_khang(invoice.getCustomerId())
				.pid_hdon(invoice.getBillId())
				.pso_tien(invoice.getAmount())
				.pmagiaodich("CAN" + invoice.getId())
				.pmagiaodich_canhuy(invoice.getId())
				.pbankid(String.valueOf(bankid))
				.build();
		
		ResponseWrapper<String> response = evncpcChannel.bankCancel(bankCancelRequest, context);
		
		BankCancelResponse bankCancelResponse = null;
		try {
			bankCancelResponse = mapper.readValue(response.getBody(), BankCancelResponse.class);
		} catch (Exception e) {
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "EVN CPC thông báo lỗi: " + response.getBody());
		}
		
		log.info(">> EVNCPC BankResponse: {}", mapper.writeValueAsString(bankCancelResponse));
		
		if(bankCancelResponse == null) {
			throw new RestException(ProviderCode.PROVIDER_FAILED_RESULT.code, "Không lấy được dữ liệu từ EVN CPC");
		}
		
		int status = bankCancelResponse.getStatuscode();
		
		if (response.getStatusCode() == 200) {
			if (status == 0) {
				affectedRow = changeStatus(TransactionStatus.REFUNDED);
				if(affectedRow < 1) {
					log.info("!! Update Database Failed !!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
			}
		}
		else {
			switch (status) {
			case 23: // -	Quá thời gian hủy giao dịch. Không được phép hủy
				throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID);
				
			default:
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi: " + status +" - "+ bankCancelResponse.getMessage());
			}
		}
			
	}

	@Override
	public void inquiry() throws NoSuchAlgorithmException, IOException, Exception {
		if(!invoice.getCustomerId().equals(order.getCustomerId())) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		int affectedRow = 0;
		
		String context = "bankcheckconfirm";
		ResponseWrapper<String> response = evncpcChannel.bankCheckConfirmNew(invoice.getCustomerId(), invoice.getId(), invoice.getBillId(), invoice.getPayerId(), context);
		
		BankCheckConfirmResponse bankCheckConfirmResponse = null;
		if(response.getStatusCode() == 200) {
			bankCheckConfirmResponse = mapper.readValue(response.getBody(), BankCheckConfirmResponse.class);
		} else {
			// trạng thái request mà evncpc trả về không phải là 200 thì cũng cho pending trọn đời
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			return;
		}
		
		if(bankCheckConfirmResponse == null) {
			log.info(">> bankCheckConfirmResponse is null");
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			return;
		}
		
		if(bankCheckConfirmResponse.getData() == null || bankCheckConfirmResponse.getData().size()<=0) {
			log.info(">> DATA RESPONSE is null");
			if (isFailed == EnumStatusInquiry.ON.value) 
				affectedRow = changeStatus(TransactionStatus.FAILED);
			else 
				affectedRow = changeStatus(TransactionStatus.PENDING);
			
			
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			return;
		}
		
		boolean checkValid = true;
		for (Data data: bankCheckConfirmResponse.getData()) {
			if (!invoice.getCustomerId().equals(data.getCustomerId())) {
				log.info(">> INVALID CUSTOMER_ID !!!!!!!");
				checkValid = false;
				break;
			}
			else if (!invoice.getBillId().equals(String.valueOf(data.getMaHD()))) {
				log.info(">> INVALID BILL_ID !!!!!!!");
				checkValid = false;
				break;
			}
			
		}
		
		if(!checkValid) {
			log.info(">> VALID DATA FAILED!!!!!!!");
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if(affectedRow < 1) {
				log.info("!! Update Database Failed !!");
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			return;
		}
		
		int statusCode = bankCheckConfirmResponse.getStatuscode();
		switch (statusCode) {
		case 0: // thành công
			// Check thêm nếu có danh sách trả về
			
			affectedRow = changeStatus(TransactionStatus.APPROVED);
			if (affectedRow < 1) {
				changeStatus(TransactionStatus.PENDING);
			}
			break;
			
		
		case 20:// hóa đơn này đã xóa nợ
		case 5: // hết hạn mức
			affectedRow = changeStatus(TransactionStatus.FAILED);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			break;
			
		case 3: // Không tìm thấy thông tin KH
		case 4: // Không tồn tại hóa đơn - Tiền thanh toán khác tiền nợ - hóa đơn hết nợ - Hóa đơn đã thu qua NH khác
		case 1: // bankid không phù hợp - Chưa kích hoạt cổng - Đơn vị chưa được thực hiên tính  năng
		default:
			affectedRow = changeStatus(TransactionStatus.PENDING);
			if (affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			break;
		}
	}

	@Override
	public void guarantee() throws JsonProcessingException, RemoteException, JAXBException {
		String context = "bankrequest_tiendatcoc";
		for(GuaranteeData guaranteeItem: listGuarantee) {
			String ma_dviqly = guaranteeItem.getMgrCode();
			ResponseWrapper<String> response = evncpcChannel.bankRequestTienDatCoc(ma_dviqly, context);
			
			BankResponseTienDatCoc dataSet = null;
			if(response.getStatusCode() == 200) {
				dataSet = mapper.readValue(response.getBody(), BankResponseTienDatCoc.class);
			} else {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Kết nối EVN CPC thất bại. StatusCode: " + response.getStatusCode());
			}
			
			if(dataSet == null) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Lỗi không lấy được dữ liệu bảo lãnh");
			}
			
			for (DataTienDatCoc data : dataSet.getData()) {
				if (data.getTYLE_THU() < rateGuarantee) {
					break;
				}
				GuaranteeData guaranteeData = new GuaranteeData(String.valueOf(evncpcChannel.getBankId()), ma_dviqly+"-"+guaranteeItem.getName(), String.valueOf(data.getTONG_THU()), String.valueOf(data.getTIEN_BLANH()), String.valueOf(data.getRate()) + "%", data.getStatus(), DateUtils.toNow());
				listGuaranteeData.add(guaranteeData);
				
			}
		}
		
	}
	
	private BankResponse getBankRequestDataSet() throws JAXBException, JsonProcessingException {
		String context = "bankrequest";
		
		ResponseWrapper<String> response = evncpcChannel.bankrequest(order.getCustomerId(), order.getChannel(), context);
		
		BankResponse dataSet = null;
		
		try {
			dataSet = mapper.readValue(response.getBody(), BankResponse.class);
		} catch (Exception e) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Không lấy được dữ liệu từ EVN CPC. StatusCode:"+ response.getStatusCode());
		}
		
		return dataSet;
	}
	
	private long converAmount(String amountStr) {
		try {
			log.info(">> EVNCPC Before Amount: {}", amountStr);
			String amountConvert = AESDecryptor.decrypt(amountStr, decryptKey);
			log.info(">> EVNCPC After Amount: {}", amountConvert);		
			return Long.parseLong(amountConvert);
		} catch (Exception e) {
			log.error(">> EVNCPC Error conver Amount: {}", e);
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Có lỗi trong quá trình giải mã Amount");
		}
	}
}
