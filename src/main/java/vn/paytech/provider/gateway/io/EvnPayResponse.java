package vn.paytech.provider.gateway.io;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.vo.OrderVO;

@Getter
@Setter
public class EvnPayResponse {
	OrderVO order;
	List<Invoice> lstInvoice;
	
	public EvnPayResponse(OrderVO order, List<Invoice> lstInvoice) {
		this.order = order;
		this.lstInvoice = lstInvoice;
	}
}
