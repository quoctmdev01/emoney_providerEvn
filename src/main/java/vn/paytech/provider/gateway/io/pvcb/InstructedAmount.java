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
public class InstructedAmount {

	@JsonProperty("Amount")
	private long amount;

}
