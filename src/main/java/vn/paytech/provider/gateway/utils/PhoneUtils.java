package vn.paytech.provider.gateway.utils;

import java.util.regex.Pattern;

import vn.paytech.provider.gateway.common.JConstants.Telco;


public class PhoneUtils {
	public static Telco GetTelcoNameBrPrefix(String phoneNumber) {
		String regExpViettel = "(09[6|7|8]|848[6]|08[6]|03[2|3|4|5|6|7|8|9])+([0-9]{7})";
		String regExpMobifone = "(09[0|3]|848[9]|08[9]|07[0|6|7|8|9])+([0-9]{7})";
		String regExpVinaphone = "(09[1|4]|08[1|2|3|4|5|8]|848[1|2|3|4|5|8])+([0-9]{7})";
		String regExpVietnammobile = "(09[2]|05[6|8])+([0-9]{7})";
		String regExpGMobile = "(09[9]|05[9])+([0-9]{7})";
		String regExpReddi = "(055)+([0-9]{7})";
		
//		if(phoneNumber.equalsIgnoreCase("0983559164")) {
//			return Telco.ViettelX;
//		}
		
		if (Pattern.matches(regExpViettel, phoneNumber)) {
			return Telco.Viettel;
		} else if (Pattern.matches(regExpMobifone, phoneNumber)) {
			return Telco.Mobifone;
		} else if (Pattern.matches(regExpVinaphone, phoneNumber)) {
			return Telco.Vinaphone;
		} else if (Pattern.matches(regExpVietnammobile, phoneNumber)) {
			return Telco.VNmobile;
		} else if (Pattern.matches(regExpGMobile, phoneNumber)) {
			return Telco.Gmobile;
		} else if (Pattern.matches(regExpReddi, phoneNumber)) {
			return Telco.Reddi;
		}
		return null;

	}
}
