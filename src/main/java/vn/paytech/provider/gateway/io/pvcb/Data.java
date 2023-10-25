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
	private String transId;
	
	@JsonProperty("DateTime")
	private String dateTime;
	
	@JsonProperty("CreditorAccount")
	private CreditorAccount creditorAccount;
	
	@JsonProperty("Risk")
	private String risk;
	
	@JsonProperty("InstructedAmount")
	private InstructedAmount instructedAmount;
	
	
}
