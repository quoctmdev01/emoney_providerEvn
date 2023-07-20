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
    
	public LoginRequest(String username, String password, String userId) {
		super();
		this.username = username;
		this.password = password;
		this.userId = userId;
	}
    
    
    
}
