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
public class CreditorAccount {
	
	@JsonProperty("SourceNumber")
    private String SourceNumber;

	@JsonProperty("SourceType")
    private String SourceType;
    
	@JsonProperty("SourceName")
    private String SourceName;
	
	@JsonProperty("Amount")
    private Long Amount;

}
