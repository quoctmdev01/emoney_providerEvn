/**
 * 
 */
package vn.paytech.provider.gateway.io.nongthon;

import com.google.gson.Gson;

import lombok.Data;

/**
 * @author Admin
 *
 */

@Data
public class GetBillRequset {
	private String danhBa;
	private long hoaDonId = 0;
	
	public String toJSON() {
		String json = "";
		try {
			Gson gson = new Gson();
			json = gson.toJson(this);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return json;
	}

}
