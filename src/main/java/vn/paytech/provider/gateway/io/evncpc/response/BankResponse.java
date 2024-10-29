/**
 * 
 */
package vn.paytech.provider.gateway.io.evncpc.response;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.io.evncpc.DataResponse;

/**
 * 
 */
@Setter
@Getter
public class BankResponse {

	private DataResponse data;
	private String status;
	private int statuscode = 9999;
	private String message;

}
