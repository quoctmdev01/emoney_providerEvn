/**
 * 
 */
package vn.paytech.provider.gateway.io.nongthon;

import lombok.Data;

/**
 * @author Admin
 *
 */
@Data
public class BillInfo {
	private String danhBa;
	private String tenKH;
	private String so;
	private String duong;
	private int ky;
	private int nam;
	private long tongCong = 0;
	private String ngayThanhToan;
	private int trangThaiThanhToan;
	private String trangThai;
	private int errorCode;
	private long id;
}
