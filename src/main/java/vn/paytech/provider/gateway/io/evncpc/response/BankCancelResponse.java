/**
 * 
 */
package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * 
 */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BankCancelResponse {
	
	private String status;
	private int statuscode = 9999;
	private String message;

}
