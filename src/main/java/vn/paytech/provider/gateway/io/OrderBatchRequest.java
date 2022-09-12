package vn.paytech.provider.gateway.io;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderBatchRequest {
	List<String> listCustomerId;
	String providerCode;
	String traceId;
}
