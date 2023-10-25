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
public class Meta {
	
	@JsonProperty("RefNum")
	private String refNum;

	@JsonProperty("AuId")
	private String auId;
	
	@JsonProperty("FtId")
	private String ftId;
	
	@JsonProperty("SystemTrace")
	private String systemTrace;
	
}
