/**
 * 
 */
package vn.paytech.provider.gateway.io.evncpc;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Setter
@Getter
public class BankResponse {

	private DataResponse data;
	private String status;
	private int statuscode;
	private String message;

}
