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
public class LoginResponse {
	private String status_code;
	private String access_token;

}
