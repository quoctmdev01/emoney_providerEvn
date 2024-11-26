/**
 * 
 */
package vn.paytech.provider.gateway.io.evnspc.response;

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
public class GetTokenResponse {

	String token;
	String expiration;
	Integer passwordValidityDaysRemaining;
}
