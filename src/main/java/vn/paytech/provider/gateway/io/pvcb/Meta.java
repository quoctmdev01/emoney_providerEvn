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
	private String RefNum;

	@JsonProperty("AuId")
	private String AuId;
	
	@JsonProperty("FtId")
	private String FtId;
	
	@JsonProperty("SystemTrace")
	private String SystemTrace;
	
}
