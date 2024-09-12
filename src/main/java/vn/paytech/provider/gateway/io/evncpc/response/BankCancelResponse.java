/**
 * 
 */
package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * 
 */

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BankCancelResponse {
	
	private String status;
	private int statuscode;
	private String message;

}
