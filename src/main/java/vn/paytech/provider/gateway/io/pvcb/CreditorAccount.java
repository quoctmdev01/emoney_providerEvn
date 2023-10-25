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
    private String sourceNumber;

	@JsonProperty("SourceType")
    private String sourceType;
    
	@JsonProperty("SourceName")
    private String sourceName;

}
