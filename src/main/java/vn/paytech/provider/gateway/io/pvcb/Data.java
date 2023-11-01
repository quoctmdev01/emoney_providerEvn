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
public class Data {

	@JsonProperty("TransId")
	private String TransId;
	
	@JsonProperty("DateTime")
	private String DateTime;
	
	@JsonProperty("CreditorAccount")
	private CreditorAccount CreditorAccount;
	
	@JsonProperty("Risk")
	private String Risk;
	
	@JsonProperty("InstructedAmount")
	private InstructedAmount InstructedAmount;
	
	
}
