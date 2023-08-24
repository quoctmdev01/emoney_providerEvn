/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Admin
 *
 */
@Setter
@Getter
public class EpayRevertRequest {

	private String id;
	private String reason;
	private String note;
	private String updateContactNo;
	private Long amountCancel = 0L;

	public String toString() {
		return "id: " + id;
	}

}
