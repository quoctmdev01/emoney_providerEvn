/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import vn.paytech.provider.gateway.io.evnspc.BillInfoTransaction;

/**
 * 
 */

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class InquiryBillResponse {
	
	@JsonProperty("DANHSACH_GIAODICH")
	List<BillInfoTransaction> lisTransactions;

}
