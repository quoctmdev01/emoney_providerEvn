package vn.paytech.provider.gateway.io.imedia;

import java.io.Serializable;
import java.util.Arrays;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BuyObject implements Serializable {
	 private int productId;
	 private int productValue;
	 private String categoryName;
	 private String serviceProviderName;
	 private float commission;
	 private SoftpinObject[] softpins;
	 
	 
	 
	@Override
	public String toString() {
		return "BuyObject [productId=" + productId + ", productValue="
				+ productValue + ", categoryName=" + categoryName
				+ ", serviceProviderName=" + serviceProviderName
				+ ", commission=" + commission + ", softpins="
				+ Arrays.toString(softpins) + "]";
	}
	
	public static void main(String[] args) {
		SoftpinObject arr_softpins[] = new SoftpinObject[3];
		SoftpinObject s1 = new SoftpinObject();
		SoftpinObject s2 = new SoftpinObject();
		arr_softpins[0] = s1;
		arr_softpins[1] = s2;
		System.out.println(Arrays.toString(arr_softpins));
	}
}
