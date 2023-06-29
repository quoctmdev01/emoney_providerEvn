/**
 * 
 */
package vn.paytech.provider.gateway.io.sawaco;

import lombok.Data;

/**
 * @author Admin
 *
 */
@Data
public class BillInfo {
	String idkh;
	String sodb;
	String makv;
	String tenkh;
	String cmnd;
	String sdt;
	String sonha;
	String diachi;
	int thang;
	int nam;
	int chisocu;
	int chisomoi;
	int kltieuthu;
	Long tiennuoc;
	Long tienphi;
	Long tienthue;
	Long tongtien;
	Long tiendathu;
	Long tienconno;
	boolean hetno;
	String bank_id;
	String kenh_giao_dich;
	String manvnhap;
}
