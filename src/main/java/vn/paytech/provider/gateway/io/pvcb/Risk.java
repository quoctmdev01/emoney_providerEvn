/**
 * 
 */
package vn.paytech.provider.gateway.io.pvcb;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Admin
 *
 */
@Getter
@Setter
public class Risk {
	
	@JsonProperty("TransDesc")
    private String transDesc;
	
	@JsonProperty("BINId")
    private String binId;

}
