/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.request;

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
public class GetTokenRequest {

	String Username;
	String Password;
}
