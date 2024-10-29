/**
 * 
 */
package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */

@Getter
@Setter
@NoArgsConstructor
public class BankConfirmResponse {

	private String status;
	private int statuscode = 9999;
	private String message;

}
