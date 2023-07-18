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
public class LoginRequest {
	private String username;
    private String password;
    private String userId;
    
}
