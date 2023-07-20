/**
 * 
 */
package vn.paytech.provider.gateway.io.nongthon;

import java.util.List;

import com.google.gson.Gson;

import lombok.Data;

/**
 * @author Admin
 *
 */

@Data
public class CancelBillRequset {
	private String danhBa;
	private List<Long> ids;
	private String maGiaoDich;
	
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
