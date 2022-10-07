package vn.paytech.provider.gateway.io.imedia;

import com.google.gson.Gson;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImediaTopupResponse {

	
	private int errorCode;
	private String errorMessage;
	private long merchantBalance;
	private BuyObject[] products;
	private String requestID;
	private int sysTransId;
	private String signature;
	
	public ImediaTopupResponse() {
	}

	public static void main(String[] args) {
		ImediaTopupResponse merchantReqObj = new ImediaTopupResponse();
		// merchantReqObj.setOperation(1000);
		BuyItem byBuyItem1 = new BuyItem(1, 5);
		BuyItem byBuyItem2 = new BuyItem(3, 7);
		BuyItem byBuyItem3 = new BuyItem(5, 7);
		BuyItem[] byBuyItems = new BuyItem[3];
		byBuyItems[0] = byBuyItem1;
		byBuyItems[1] = byBuyItem2;
		byBuyItems[2] = byBuyItem3;
		// merchantReqObj.setBuyItems(byBuyItems);

		Gson gson = new Gson();
		String req = gson.toJson(merchantReqObj);
		System.out.println("JSON1=" + req);
		ImediaTopupResponse merchantReqObj2 = (ImediaTopupResponse) gson.fromJson(req, ImediaTopupResponse.class);
		System.out.println(merchantReqObj2.toString());

	}
}
