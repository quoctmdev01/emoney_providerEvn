package vn.paytech.provider.gateway.io.xpay.v123;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class CheckTransResponse {
    public String reqtype;
    public String acc_id;
    public String requestid;
    public String time;
    public String tracenumber;
    public String state;
    public String message;
    public String transtime;
    public String partdata;
    public DataApiResponse data;
    public String checksum;
    public String signature;

    public String ToJSonString()
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
    	return gson.toJson(this);
    }

    public CheckTransResponse Deserialize(String jsonString)
    {
    	Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.fromJson(jsonString, CheckTransResponse.class);
    }

}
