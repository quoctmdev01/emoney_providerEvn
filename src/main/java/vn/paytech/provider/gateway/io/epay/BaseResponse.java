/**
 * 
 */
package vn.paytech.provider.gateway.io.epay;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Admin
 *
 */

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse {

	@JsonProperty("ReturnCode")
	private int ReturnCode;
	
	@JsonProperty("Message")
	private String Message;
	
}
