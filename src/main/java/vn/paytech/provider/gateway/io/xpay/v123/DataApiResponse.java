package vn.paytech.provider.gateway.io.xpay.v123;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataApiResponse {
	public String reqtype;
    public String state;
    public String message;
    public String balance;
    public String tracenumber;
    public String ord;
    public String transtime;
    public String partnertrace;
    public String product_type;
    public String quantity;
    public String amount;
    public String topup_account;
    public String face_value;
    public Cards[] cards;
}
