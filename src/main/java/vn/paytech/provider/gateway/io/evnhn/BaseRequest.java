package vn.paytech.provider.gateway.io.evnhn;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseRequest {
	Long time;
	Integer apiAccId;
	String signature;
		
	public BaseRequest(long time, int apiAccId, String signature) {
        this.time = time;
        this.apiAccId = apiAccId;
        this.signature = signature;
    }
}
