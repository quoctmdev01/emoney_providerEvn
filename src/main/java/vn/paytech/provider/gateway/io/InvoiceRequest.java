package vn.paytech.provider.gateway.io;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.vo.OrderVO;
import vn.paytech.provider.gateway.vo.VO;

@Getter
@Setter
public class InvoiceRequest extends Request {
	
	private String id;
	private String billId;
	private String method; //WALLET|CARD
	private String channel; //PAY|ATM
	private String type; //USER_PAYMENT|ADMIN_PAYMENT(gạch nợ bổ sung)
	private OrderVO order;
	private Long amount;
	private String content;
	private String note;
	private VO status;
	private boolean repay = false;
	private boolean useBackup = false;
	private boolean kyXaNhat;
//	private CustomerVO customer;
	private String postType;
	private String mgrCode;
	
	public String toString() {
		return this.id + "," + this.status + "," + this.amount;
	}

	public InvoiceRequest() {
	}

	public InvoiceRequest(String id) {
		this.id = id;
	}
	public InvoiceRequest(String id, String status) {
		this.id = id;
		this.status = new VO(status);
	}

	public InvoiceRequest(String id, Long amount, OrderVO order) {
		this.id = id;
		this.amount = amount;
		this.order = order;
	}
	
	public InvoiceRequest(OrderRequest order) {
		this.order = new OrderVO(order);
	}

	public InvoiceRequest(String billId, OrderVO order, Long amount, String mgrCode) {
		this.billId = billId;
		this.order = order;
		this.amount = amount;
		this.mgrCode = mgrCode;
	}

	public InvoiceRequest(Invoice invoice, OrderVO order) {
		this.order = order;
		this.amount = invoice.getAmount();
		this.billId = invoice.getBillId();
	}
	
//	public InvoiceRequest(UserVO userVO, OrderVO order) {
//		this.order = order;
//		this.customer = new CustomerVO(userVO);
//	}
}