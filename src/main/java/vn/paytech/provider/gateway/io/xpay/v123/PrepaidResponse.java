package vn.paytech.provider.gateway.io.xpay.v123;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class PrepaidResponse {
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
    public String amount;
    public String product_type;
    public String quantity;
    public Cards[] cards;
    public String checksum;
    public String signature;
    
    public String ToJSonString()
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
    	return gson.toJson(this);
    }

    public PrepaidResponse Deserialize(String jsonString)
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.fromJson(jsonString, PrepaidResponse.class);
    }
    
}
