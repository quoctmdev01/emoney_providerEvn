package vn.paytech.provider.gateway.io;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvnPaymentResponse {
	String totalRecord;
	String totalPage;
	List<EvnPaymentData> invoices;
}
