package vn.paytech.provider.gateway.io.imedia;

import java.util.Arrays;

import com.google.gson.Gson;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImediaTopupRequest {


	private int operation;
	// 1000:download
	// 1100:redownload
	// 1200:topup
	// 1300:query topup result
	// 1400:
	private String username;
	private String merchantPass;

	private BuyItem[] buyItems;
	private String requestID;
	private String keyBirthdayTime;
	private String targetAccount;
	private String providerCode;
	private int topupAmount;
	private String signature;
	private String token;
//	private String requestTime;// yyyyMMddHHmmss
	private Integer accountType;


	public ImediaTopupRequest() {
	}
	
	public ImediaTopupRequest(int operation, String username, BuyItem[] buyItems, String requestID, String keyBirthdayTime,
			String targetAccount, String providerCode, int topupAmount, String signature, String token,
			String requestTime) {
		super();
		this.operation = operation;
		this.username = username;
		this.buyItems = buyItems;
		this.requestID = requestID;
		this.keyBirthdayTime = keyBirthdayTime;
		this.targetAccount = targetAccount;
		this.providerCode = providerCode;
		this.topupAmount = topupAmount;
		this.signature = signature;
		this.token = token;
//		this.requestTime = requestTime;
	}

	@Override
	public String toString() {
		return "MerchantReqObj [operation=" + operation + "\r username=" + username + "\r merchantPass=" + merchantPass
				+ "\r buyItems=" + Arrays.toString(buyItems) + "\r requestID=" + requestID + "\r keyBirthdayTime="
				+ keyBirthdayTime + "\r targetAccount=" + targetAccount + "\r providerCode=" + providerCode
				+ "\r topupAmount=" + topupAmount + "\r signature=" + signature + "\r token=" + token + "\r requestTime="
//				+ requestTime
				+ "]";
	}

	public static void main(String[] args) {
		ImediaTopupRequest merchantReqObj = new ImediaTopupRequest();
		merchantReqObj.setOperation(1000);
		BuyItem byBuyItem1 = new BuyItem(1, 5);
		BuyItem byBuyItem2 = new BuyItem(3, 7);
		BuyItem byBuyItem3 = new BuyItem(5, 7);
		BuyItem[] byBuyItems = new BuyItem[3];
		byBuyItems[0] = byBuyItem1;
		byBuyItems[1] = byBuyItem2;
		byBuyItems[2] = byBuyItem3;
		merchantReqObj.setBuyItems(byBuyItems);

		Gson gson = new Gson();
		String req = gson.toJson(merchantReqObj);
		System.out.println("JSON1=" + req);
		ImediaTopupRequest merchantReqObj2 = (ImediaTopupRequest) gson.fromJson(req, ImediaTopupRequest.class);
		System.out.println(merchantReqObj2.toString());

	}
}
