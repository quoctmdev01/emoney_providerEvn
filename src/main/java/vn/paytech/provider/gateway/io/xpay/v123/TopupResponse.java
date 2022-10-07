package vn.paytech.provider.gateway.io.xpay.v123;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TopupResponse {
	public String reqtype;
    public String acc_id;
    public String requestid;
    public String balance;
    public String time;
    public String tracenumber;
    public String partnertrace;
    public String debit_amount; 
    public String ord;
    public String state;
    public String message;
    public String transtime;
    public String topup_account;
    public String amount;
    public String product_type;
    public String checksum;
    public String signature;
    
    public String ToJSonString()
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
    	return gson.toJson(this);
    }

    public TopupResponse Deserialize(String jsonString)
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.fromJson(jsonString, TopupResponse.class);
    }
}
