package vn.paytech.provider.gateway.provider.evn;

import java.lang.reflect.Field;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import vn.paytech.provider.gateway.channel.EvnhanoiChannel;
import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JCode.EvnCode;
import vn.paytech.provider.gateway.common.JCode.EvnSpcProviderCode;
import vn.paytech.provider.gateway.common.JCode.MerchantCode;
import vn.paytech.provider.gateway.common.JCode.ProviderCode;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.common.JConstants.TransactionStatus;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.exception.ProviderFailedResultException;
import vn.paytech.provider.gateway.exception.ProviderPendingResultException;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.io.EvnPaymentData;
import vn.paytech.provider.gateway.io.EvnPaymentResponse;
import vn.paytech.provider.gateway.io.GuaranteeBase;
import vn.paytech.provider.gateway.io.GuaranteeData;
import vn.paytech.provider.gateway.io.evnhn.BillDetailDataResponse;
import vn.paytech.provider.gateway.io.evnhn.BillDetailResponse;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentDataResponse;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.GetBillDataResponse;
import vn.paytech.provider.gateway.io.evnhn.GetBillResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeDataResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeResponse;
import vn.paytech.provider.gateway.io.evnhn.RevertResponse;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerDataResponse;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerResponse;
import vn.paytech.provider.gateway.provider.CoreProvider;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.InvoiceDetailConfigVO;
import vn.paytech.provider.gateway.vo.VO;

@Component
@Scope("prototype")
public class EvnhanoiProvider extends CoreProvider {
	static Logger log = LoggerFactory.getLogger(EvnhanoiProvider.class.getName());
	
	@Autowired
	EvnhanoiChannel evnhanoi;

	private List<InvoiceDetailConfigVO> invoiceDetailConfig = new ArrayList<InvoiceDetailConfigVO>();
	
	String transCode;

	@PostConstruct
	private void connectENVService() throws ServiceException {

		invoiceDetailConfig.add(new InvoiceDetailConfigVO("BILLID", "Mã hóa đơn", "billId"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("CURRENCY", "Số tiền", "totalAmount"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("KYTT", "Kỳ thanh toán", "KYTT"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MaLoaiHD", "Loại hóa đơn", "custType"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Mã khách hàng", "custCode"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("TENKH", "Tên khách hàng", "custName"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("DCKH", "Tên khách hàng", "custAddress"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Ngày đầu kỳ", "firstDatePeriod"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Ngày cuối kỳ", "lastDatePeriod"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Số công tơ", "meterNumber"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Số hộ", "hoNumber"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Điện tiêu thụ", "consumeElectricity"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chỉ số đầu kỳ", "firstIndexPeriod"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chỉ số cuối kỳ", "lastIndexPeriod"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết giá", "detailPrice"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết DNTT", "detailConsumeElectricity"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("STRING", "Chi tiết tiền", "detailAmount"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("PHONE", "SĐT", "custPhone"));
		invoiceDetailConfig.add(new InvoiceDetailConfigVO("MADL", "Đơn vị quản lý", "mgrCode"));
	}

	@Override
	public void authorize() throws JsonProcessingException, NoSuchAlgorithmException {
		SearchCustomerResponse getCustomerResponse = evnhanoi.searchCustomer("", order.getCustomerId(), "", "", 50);
		// timeout or any exception
		if(getCustomerResponse == null) {
			log.error("searchCustomer response null! >> ERROR!");
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		if(!getCustomerResponse.getCode().equals("000")) {
			switch (getCustomerResponse.getCode()) {
			case "010":
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
//				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi thất bại khi searchCustomer: (" + getCustomerResponse.getCode() + ") " + getCustomerResponse.getMessage());
			case "004":
			case "007":
			case "050":
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi thất bại, cần kiểm tra lại request khi searchCustomer: (" + getCustomerResponse.getCode() + ") " + getCustomerResponse.getMessage());

			default:
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi mã lỗi không xác định khi request searchCustomer: (" + getCustomerResponse.getCode() + ") " + getCustomerResponse.getMessage());
			}
		}
		List<SearchCustomerDataResponse> listCustomerData = getCustomerResponse.getData();
		if(listCustomerData.size() < 1) {
			log.error("searchCustomer response data empty list! >> ERROR!");
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		String custCode = "";
		String custAddress = "";
		String custName = "";
		if(listCustomerData.size() == 1) {
			SearchCustomerDataResponse customerData = listCustomerData.get(0);
			custCode = customerData.getCustCode();
			custAddress = customerData.getCustAddress();
			custName = customerData.getCustName();
		} else {
			for(SearchCustomerDataResponse customerData: listCustomerData) {
				if(Utils.isEmpty(custCode) || Utils.isEmpty(custName) || Utils.isEmpty(custAddress)) {
					custCode = customerData.getCustCode();
					custAddress = customerData.getCustAddress();
					custName = customerData.getCustName();
					continue;
				} else {
					if(!custCode.equals(customerData.getCustCode()) || !custAddress.equals(customerData.getCustAddress()) || !custName.equals(customerData.getCustName())) {
						throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Một mã khách hàng có nhiều thông tin khác nhau khi searchCustomer >> ERROR!");
					}
				}
			}
		}
		
		if(!custCode.equals(order.getCustomerId())) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Mã khách hàng khi searchCustomer không khớp với đơn hàng!");
		}
		
		
		GetBillResponse response = evnhanoi.getBill(order.getCustomerId());
		// timeout or any exception
		if(response == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		long totalAmount = 0L;
		invoice.setPayerAddress(custAddress);
		invoice.setPayerName(custName);
		
		if ("000".equals(response.getCode())) {
			//thành công
			List<GetBillDataResponse> listBill = response.getData();
			if(listBill.size() < 1) {
				throw new RestException(MerchantCode.INVOICE_PAID.code, "EVN HN phản hồi thành công tuy nhiên không có item hóa đơn nào!");
			}
			
			// hóa đơn xa nhất là hóa đơn đầu tiên trong danh sách
			GetBillDataResponse billXaNhat = listBill.get(0);
			
			// xử lý các bill
			for(GetBillDataResponse bill: listBill) {
				
				// chỉ lấy các bill là TD và VC
				// tạm bỏ do cần thanh toán hết với các hóa đơn nhiều kỳ
//				if(!bill.getCustType().equals("TD") && !bill.getCustType().equals("VC")) {
//					continue;
//				}
				// so sánh lại mã khách hàng nếu không khớp với đơn hàng thì reject
				if(!bill.getCustCode().equals(order.getCustomerId())) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				if(!Utils.isNotEmpty(bill.getMgrCode())) {
					log.error("mgsCode null or empty! >> ERROR!");
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				
				// lưu lại mgsCode để gửi đi thanh toán
				//invoice.setPayerId(bill.getMgrCode());
				
//				order.setKyXaNhat(false);
				if(order.isKyXaNhat()) {
					if (bill.getMonth().equals(billXaNhat.getMonth())
							&& bill.getYear().equals(billXaNhat.getYear())
					) {
						String idHoaDon = invoice.getBillId();
						if(Utils.isEmpty(idHoaDon) || idHoaDon.equals(String.valueOf(bill.getBillId()))) {
//							bill = addBillDetailToGetBillResponse(bill);
							
							totalAmount += Long.parseLong(bill.getTotalAmount());
							
							List<VO> lstVO = new ArrayList<VO>();
							for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
								String type = item.getType();
								String key = item.getKey();
								String data = null;
								if(type.equals("KYTT")) {
									if(Utils.isNotEmpty(bill.getMonth()) && Utils.isNotEmpty(bill.getYear())) {
										
										String thang = bill.getMonth();
										if(thang.length() < 2) {
											thang = "0" + thang;
										}
										data = thang + "/" + bill.getYear();
									}
									else {
										// Lấy tháng/năm hiện tại
										LocalDate now = LocalDate.now();               // <- phải có import java.time.LocalDate
										int currentMonth = now.getMonthValue();        // 1–12
										int currentYear  = now.getYear();              // ví dụ 2025
										data = String.format("%02d/%d", currentMonth, currentYear);      // ví dụ "06/2025"
									}
								} else {
									try {
										Field fieldBill = bill.getClass().getDeclaredField(item.getMapKey());
										fieldBill.setAccessible(true);
									    data = (String) fieldBill.get(bill);
									} catch (Exception e) {
										log.warn(e.getMessage(), e);
										continue;
									}
								}
								
								
								VO detail = new VO(key, data, type);
								if(Utils.isNotEmpty(data))
									lstVO.add(detail);
							}
							
							invoiceDetail.add(lstVO);
						}
					}
				} else {
//					bill = addBillDetailToGetBillResponse(bill);
					
					totalAmount += Long.parseLong(bill.getTotalAmount());
					
					List<VO> lstVO = new ArrayList<VO>();
					for (InvoiceDetailConfigVO item: invoiceDetailConfig) {
						String type = item.getType();
						String key = item.getKey();
						String data = null;
						if(type.equals("KYTT")) {
							if(Utils.isNotEmpty(bill.getMonth()) && Utils.isNotEmpty(bill.getYear())) {
								String thang = bill.getMonth();
								if(thang.length() < 2) {
									thang = "0" + thang;
								}
								data = thang + "/" + bill.getYear();
							}
							else {
								// Lấy tháng/năm hiện tại
								LocalDate now = LocalDate.now();               // <- phải có import java.time.LocalDate
								int currentMonth = now.getMonthValue();        // 1–12
								int currentYear  = now.getYear();              // ví dụ 2025
								data = String.format("%02d/%d", currentMonth, currentYear);      // ví dụ "06/2025"
							}
						} else {
							try {
								Field field = bill.getClass().getDeclaredField(item.getMapKey());
							    field.setAccessible(true);
							    data = (String) field.get(bill);
							} catch (Exception e) {
								log.warn(e.getMessage(), e);
								continue;
							}
						}
						
						
						VO detail = new VO(key, data, type);
						if(Utils.isNotEmpty(data))
							lstVO.add(detail);
					}
					
					invoiceDetail.add(lstVO);
				}
			}
			
			invoice.setAmount(totalAmount);
			
		} else {
			switch (response.getCode()) {
			case "029":
				throw new RestException(MerchantCode.INVOICE_PAID);
			case "018":
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
			case "026":
				throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response.getMessage());  // 409
				
			// TODO : bổ sung mã lỗi này trả về cho MainAPI hay không?
			case "009":
			case "050":
			case "004":
			case "007":
			case "027":
			case "021":
			case "002":
			case "023":
			case "114":
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, response.getCode() + " - " + response.getMessage());
				
			default:
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi mã lỗi không xác định. ErrorCode = " + response.getCode());
			}
		}
	}
	
	private GetBillDataResponse addBillDetailToGetBillResponse(GetBillDataResponse bill) {
		BillDetailResponse billDetailResponse = evnhanoi.billDetail(bill.getCustCode(), bill.getBillId());
		if(billDetailResponse == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		if(!billDetailResponse.getCode().equals("000")) {
			switch (billDetailResponse.getCode()) {
			case "010":
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi thất bại khi request billDetail: (" + billDetailResponse.getCode() + ") " + billDetailResponse.getMessage());
			case "002":
			case "003":
			case "009":
			case "023":
			case "050":
			case "004":
			case "007":
			case "114":
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi thất bại, cần kiểm tra lại request khi billDetail: (" + billDetailResponse.getCode() + ") " + billDetailResponse.getMessage());
				
			default:
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN phản hồi mã lỗi không xác định khi request billDetail: (" + billDetailResponse.getCode() + ") " + billDetailResponse.getMessage());
			}
		}
		List<BillDetailDataResponse> listBillDetailData = billDetailResponse.getData();
		if(listBillDetailData.size() < 1) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN trả về danh sách billDetail rỗng!");
		}
		// cấu hình các key cần lấy value nhét vào bill trả về order
		String[] listKeyNeeded = new String[] {
				"firstDatePeriod",
				"lastDatePeriod",
				"meterNumber",
				"hoNumber",
				"consumeElectricity",
				"firstIndexPeriod",
				"lastIndexPeriod",
				"detailPrice",
				"detailConsumeElectricity",
				"detailAmount",
				"custPhone"
		};
		BillDetailDataResponse billDetailData = listBillDetailData.get(listBillDetailData.size() - 1);
		for(String key: listKeyNeeded) {
			try {
				Field fieldBillDetailData = billDetailData.getClass().getDeclaredField(key);
				fieldBillDetailData.setAccessible(true);
			    String data = (String) fieldBillDetailData.get(billDetailData);
			    
			    Field fieldBill = bill.getClass().getDeclaredField(key);
			    fieldBill.setAccessible(true);
			    fieldBill.set(bill, data);
			    
			} catch (Exception e) {
				log.warn(e.getMessage(), e);
				continue;
			}
		}
		
		
//		bill.setCustPhone(billDetailData.getCustPhone());
//		bill.setFirstDatePeriod(billDetailData.getFirstDatePeriod());
//		bill.setLastDatePeriod(billDetailData.getLastDatePeriod());
//		bill.setMeterNumber(billDetailData.getMeterNumber());
//		bill.setHoNumber(billDetailData.getHoNumber());
//		bill.setConsumeElectricity(billDetailData.getConsumeElectricity());
//		bill.setFirstIndexPeriod(billDetailData.getFirstIndexPeriod());
//		bill.setLastIndexPeriod(billDetailData.getLastIndexPeriod());
//		bill.setDetailPrice(billDetailData.getDetailPrice());
//		bill.setDetailConsumeElectricity(billDetailData.getDetailConsumeElectricity());
//		bill.setDetailAmount(billDetailData.getDetailAmount());
		
		return bill;
	}

	@Override
	public void approve() throws ProviderPendingResultException, ProviderFailedResultException, RestException, NoSuchAlgorithmException, JsonProcessingException {
//		transCode = invoice.getRequestIdApprove();
//		if (Utils.isEmpty(transCode)) {
//			transCode = Utils.generateTransactionCode();
//		}
		
		transCode = Utils.generateTransactionCode();

		invoice.setRequestIdApprove(transCode);
		
		int affectedRow = changeStatus(TransactionStatus.PENDING);
		if(affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		String channel = invoice.getMethod(); // EPOINT | AUTO
		
		DoPaymentResponse response = evnhanoi.doPayment(order.getCustomerId(), transCode, String.valueOf(invoice.getAmount()), channel, invoice.getBillId(), invoice.getPayerId());
		
		log.info("DoPaymentResponse: " + mapper.writeValueAsString(response));
		// timeout or any exception
		if(response == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		
		if ("000".equals(response.getCode())) {
			invoice.setRefId(response.getData().get(0).getTransId());
			affectedRow = changeStatus(TransactionStatus.APPROVED);
			if(affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
		} else {
			switch (response.getCode()) {
			case "026": // 409: Quá hạn mức
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.EVN_HN_OVER_PAYMENT_LIMIT.code, response.getMessage());

			case "029": // 403: HẾt nợ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.INVOICE_PAID); 

			case "037": // 1003: Đã bị gạch bởi đơn vị khác
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(EvnCode.EVN_INVOICE_PAID_BY_OTHER_PROVIDER.code, "(" + response.getCode() + ")" + response.getMessage());
				
			case "025": // 606: Pending - trường hợp này bên EVN trả lời là nếu thanh toán lại thì sẽ bị tình trạng này -> chưa rõ ràng -> ko tin nên cho pending
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new ProviderFailedResultException(response.getMessage());

			case "018": // 414: Không tìm thấy mã khách hàng
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND.code, "(" + response.getCode() + ")" + response.getMessage());
				
			case "038": // Tổng trả khác tổng nợ
			case "036": // Không tồn tại hóa đơn cần chấm
			case "088": // Chưa nhập mã hóa đơn
			case "050": // Chưa nhập time
			case "004": // Chữ ký không khớp
			case "007": // Chưa nhập 'apiAccountId' hoặc 'apiAccountId' là không chính xác
			case "089": // Chưa nhập ngày giao dịch
			case "002": // Chưa nhập mã đơn vị quản lý
			case "107": // Mã giao dịch phải có độ dài bằng 10
			case "009": // Mã đơn vị quản lý không khớp
			case "021": // Mã khách hàng chưa được nhập.
			case "023": // Mã ngân hàng chưa được nhập
			case "031": // Mã số giao dịch chưa được nhập.
			case "032": // Số tiền thanh toán chưa được nhập
			case "033": // Ngày giao dịch không đúng định dạng
			case "091": // Chưa nhập kênh giao dịch
			case "027": // Mã ngân hàng không tồn tại
			case "114": // API Account không khớp mã ngân hàng
			case "098": // 603: theo tài liệu thì là do request không hợp lệ
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new ProviderFailedResultException("Nhà cung cấp phản hồi mã lỗi: " + response.getCode());
				
			case "035": // Phải thanh toán hóa đơn xa nhất
			case "096":
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, response.getCode() + " - " + response.getMessage());
				
			default: // 606: Mã lỗi không xác định -> pending
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if(affectedRow < 1) {
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new ProviderPendingResultException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + response.getCode() + ")" + response.getMessage());
			}
		}
	}

	@Override
	public void parse() {
		
	}
	
	@Override
	public void cancel() throws NoSuchAlgorithmException, JsonProcessingException {
		int affectedRow = 0;
		affectedRow = changeStatus(TransactionStatus.REFUND_PENDING);
		if(affectedRow < 1) {
			throw new RestException(CommonCode.SYSTEM_ERROR);
		}
		
		RevertResponse response = evnhanoi.revert(invoice.getCustomerId(), invoice.getRefId());
		log.info("RevertResponse: " + mapper.writeValueAsString(response));
		// timeout or any exception
		if(response == null) {
			throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi không hợp lệ (response null/timeout)"); // bổ sung mã lỗi này khi phản hồi từ EVN là không hợp lệ
		}
		
		if ("000".equals(response.getCode())) {
			affectedRow = changeStatus(TransactionStatus.REFUNDED);
			if(affectedRow < 1) {
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
		} else {
			switch (response.getCode()) {
			case "096": // 404 - EVN trả message Lỗi chưa xác định
				throw new RestException(CommonCode.SYSTEM_ERROR.code, response.getCode() + " - " + response.getMessage());
			case "018": // 414-  Khách hàng không tồn tại
				throw new RestException(MerchantCode.MERCHANT_CUSTOMER_NOT_FOUND);
			case "047": // 		 			  Chỉ có thể hủy hóa đơn tiền điện
				throw new RestException(EvnCode.EVN_ONLY_CANCEL_ELECTRIC.code, "Chỉ có thể hủy hóa đơn tiền điện");
			case "046": // 		 			  Không tồn tại hóa đơn hủy
				throw new RestException(ProviderCode.PROVIDER_INVOICE_NOT_FOUND.code, "(" + response.getCode() + ") " + response.getMessage());
			case "049":
				throw new RestException(EvnSpcProviderCode.CANCEL_FAILED_BY_TIME_INVALID.code, "(" + response.getCode() + ") " + response.getMessage());
			case "050": // 		 			  Chưa nhập time
			case "004": // 		 			  Chữ ký không khớp
			case "007": // 		 			  Chưa nhập 'apiAccountId' hoặc 'apiAccountId' là không chính xác
			case "089": // 		 			  Chưa nhập Ngày giao dịch
			case "090": // 		 			  Thời gian không đúng định dạng
			case "112": // Mã hủy giao dịch chưa được nhập
			case "108": // Mã hủy giao dịch phải có độ dài bằng 10
			case "021": // Mã khách hàng chưa được nhập
			case "023": // Mã ngân hàng chưa được nhập
			case "114": // API Account không khớp mã ngân hàng
				throw new RestException(CommonCode.SYSTEM_ERROR.code, "Nhà cung cấp phản hồi thất bại: (" + response.getCode() + ") " + response.getMessage());
			default: // 404 - EVN trả mã lỗi không xác định
				throw new RestException(ProviderCode.PROVIDER_RESPONSE_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + response.getCode() + ") " + response.getMessage());
			}
		}
	}
	
	@Override
	public void inquiry() throws JsonProcessingException {
		if(!invoice.getCustomerId().equals(order.getCustomerId())) {
			throw new RestException(MerchantCode.MERCHANT_ERROR);
		}
		String dateFind = DateUtils.toString(invoice.getCreateDate(), JConstants.YYYYMMDD); // from
		
		String dateTo =  DateUtils.toString(invoice.getUpdateDate() != null ? invoice.getUpdateDate() : invoice.getCreateDate(), JConstants.YYYYMMDD);
		
		DailyPaymentResponse response = evnhanoi.dailyPayment(dateFind, dateTo ,invoice.getCustomerId(), invoice.getBillId(), invoice.getRequestIdApprove(), "1");
		log.info("DailyPaymentResponse: " + mapper.writeValueAsString(response));
		// timeout or any exception
		if(response == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR); // bổ sung mã lỗi này khi phản hồi từ EVN là không hợp lệ
		}
		
		int affectedRow = 0;
		if ("000".equals(response.getCode())) {
			if(response.getData().size() < 1) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp phản hồi thành công nhưng danh sách hóa đơn rỗng!");
			}
			List<DailyPaymentDataResponse> listBill = response.getData();
			for(DailyPaymentDataResponse bill: listBill) {
				if(bill.getCustCode().equals(invoice.getCustomerId())) {
					if(bill.getTransId().equals(invoice.getRefId()) && bill.getBillId().equals(invoice.getBillId())) {
						affectedRow = changeStatus(TransactionStatus.APPROVED);
						if(affectedRow < 1) {
							changeStatus(TransactionStatus.PENDING);
							throw new RestException(CommonCode.SYSTEM_ERROR);
						}
					}
				} else {
					throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp trả về danh sách hóa đơn trong trong đó có hóa đơn mà mã khách hàng không khớp với hệ thống!");
				}
			}
			affectedRow = changeStatus(TransactionStatus.APPROVED);
			if(affectedRow < 1) {
				changeStatus(TransactionStatus.PENDING);
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
		} else {
			switch (response.getCode()) {
			case "017":
				affectedRow = changeStatus(TransactionStatus.FAILED);
				if(affectedRow < 1) {
					changeStatus(TransactionStatus.PENDING);
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				break;
			case "109": // Ngày tìm kiếm chưa được nhập
			case "023": // Mã ngân hàng chưa được nhập
			case "110": // Trang phải lớn hơn 0
			case "111": // Chưa nhập số trang
			case "050": // Chưa nhập time
			case "004": // Chữ ký không khớp 
			case "007": // Chưa nhập 'apiAccountId' hoặc 'apiAccountId' là không chính xác
			case "114": // Chưa nhập 'apiAccountId' hoặc 'apiAccountId' là không chính xác
			default:
				affectedRow = changeStatus(TransactionStatus.PENDING);
				if(affectedRow < 1) {
					changeStatus(TransactionStatus.PENDING);
					throw new RestException(CommonCode.SYSTEM_ERROR);
				}
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "Nhà cung cấp phản hồi mã lỗi không xác định: (" + response.getCode() + ") " + response.getMessage());
			}
		}
	}
	
	@Override
	public void guarantee() throws JsonProcessingException {
		Date now = DateUtils.getNowGMT();
		
		Calendar tuNgay = Calendar.getInstance();
		tuNgay.setTime(now);
		tuNgay.set(Calendar.HOUR, 0);
		tuNgay.set(Calendar.MINUTE, 0);
		tuNgay.set(Calendar.SECOND, 1);

		Calendar denNgay = Calendar.getInstance();
		denNgay.setTime(now);
		denNgay.set(Calendar.HOUR, 23);
		denNgay.set(Calendar.MINUTE, 59);
		denNgay.set(Calendar.SECOND, 59);
		
		String dateFrom = DateUtils.formatDate(tuNgay.getTime(), JConstants.YYYYMMDD);
		String dateTo = DateUtils.formatDate(denNgay.getTime(), JConstants.YYYYMMDD);
		GuaranteeResponse response = evnhanoi.guarantee(dateFrom, dateTo);
		
		log.info("GuaranteeResponse: " + mapper.writeValueAsString(response));
		// timeout or any exception
		if(response == null) {
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN trả về null !"); // bổ sung mã lỗi này khi phản hồi từ EVN là không hợp lệ
		}
		
		switch (response.getCode()) {
		case "000":
			List<GuaranteeDataResponse> listGuaranteeDataResponse = response.getData();
			if(listGuaranteeDataResponse.size() < 1) {
				throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN trả về danh sách bảo lãnh rỗng!");
			}
			for(GuaranteeDataResponse data: listGuaranteeDataResponse) {
				GuaranteeData guaranteeData = new GuaranteeData(data.getBankCode(), data.getMgrCode(), data.getDebtAmount(), data.getGuaranteeAmount(), data.getRate(), data.getStatus(), data.getReportDate());
				listGuaranteeData.add(guaranteeData);
			}
			
			Collections.sort(listGuaranteeData);
			
			break;

		default:
			throw new RestException(MerchantCode.MERCHANT_ERROR.code, "EVN HN trả về thất bại: (" + response.getCode() + ") " + response.getMessage());
		}
	}

	@Override
	public EvnPaymentResponse payments(String fromDate, String toDate, String page) {
		log.info("TEST getPayments");
		DailyPaymentResponse response = evnhanoi.dailyPayment(toDate, fromDate, "", "", "", page);
		
		EvnPaymentResponse evnPaymentResponse = new EvnPaymentResponse();
		
		if(response.getCode().equals("000") ) {
			List<EvnPaymentData> evnPaymentDataList = response.getData().stream()
			        .map(item -> new EvnPaymentData(item.getTransId(), item.getBillId(), item.getCustCode(), item.getTotalDebt()))
			        .collect(Collectors.toList());
			evnPaymentResponse.setTotalPage(response.getTotalPage());
			evnPaymentResponse.setTotalRecord(response.getTotalRecord());
			evnPaymentResponse.setInvoices(evnPaymentDataList);
			return evnPaymentResponse;
		}
		
		return null;
	}

}
