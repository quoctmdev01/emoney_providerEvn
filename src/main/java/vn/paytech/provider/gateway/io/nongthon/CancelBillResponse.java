/**
 * 
 */
package vn.paytech.provider.gateway.io.nongthon;

import lombok.Data;

/**
 * @author Admin
 *
 */

@Data
public class CancelBillResponse {
	private String message;
	private int errorCode;
	private int status;

}
