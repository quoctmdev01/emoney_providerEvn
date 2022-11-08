package vn.paytech.provider.gateway.io.xpay.v123;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PartnerRequest {
	public String reqtype;
    public String acc_id;
    public String username;
    public String product_type;
    
    public String provider_code;
    public String quantity;
    public String topup_account;
    public String amount;
    public String requestid;
    public String time;
    public String trans_type;
    public String partdata;
    public String checksum;
    public String signature;
    
    public String ToJSonString()
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
    	return gson.toJson(this);
    }

    public PartnerRequest Deserialize(String jsonString)
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.fromJson(jsonString, PartnerRequest.class);
    }
}
