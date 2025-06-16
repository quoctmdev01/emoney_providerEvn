package vn.paytech.provider.gateway.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import vn.paytech.provider.gateway.entity.Invoice;

public class EvncpcUtils {
	
	private static final Map<String, String> CTDL_MERGE_MAP = initMapping();
	
	public static boolean hasDuplicateBillId(List<Invoice> lstInvoiceByOrder) {
        Set<String> billIdSet = new HashSet<>();

        for (Invoice invoice : lstInvoiceByOrder) {
            String billId = invoice.getBillId();

            // Kiểm tra xem billId đã xuất hiện trước đó chưa
            if (!billIdSet.add(billId)) {
                // Nếu đã xuất hiện trước đó, có Invoice bị trùng billId
                return true;
            }
        }

        // Nếu không có Invoice nào bị trùng billId
        return false;
    }
	
	public static boolean hasDuplicateBillIdTest(List<InvoiceTest> lstInvoiceByOrder) {
        Set<String> billIdSet = new HashSet<>();

        for (InvoiceTest invoice : lstInvoiceByOrder) {
            String billId = invoice.getBillId();

            // Kiểm tra xem billId đã xuất hiện trước đó chưa
            if (!billIdSet.add(billId)) {
                // Nếu đã xuất hiện trước đó, có Invoice bị trùng billId
                return true;
            }
        }

        // Nếu không có Invoice nào bị trùng billId
        return false;
    }
	
	static class InvoiceTest {
        private String billId;

        public InvoiceTest(String billId) {
            this.billId = billId;
        }

        public String getBillId() {
            return billId;
        }
    }
	
	private static Map<String,String> initMapping() {
	    Map<String,String> m = new HashMap<>();
	    m.put("PC01", "PC02");
	    m.put("PC02", "PC02");
	    m.put("PC03", "PC03");
	    m.put("PP",   "PP");
	    m.put("PC05", "PP");
	    m.put("PC06", "PC06");
	    m.put("PC11", "PC06");
	    m.put("PC07", "PC07");
	    m.put("PC10", "PC10");
	    m.put("PC08", "PC12");
	    m.put("PC12", "PC12");
	    m.put("PQ",   "PQ");
	    m.put("PB18", "PB18"); // Ninh Thuận
	    return m;
	}
	
	/**
	 * Lấy payerId đã gộp từ customerId.
	 * - Với mã kiểu "PCxx..." hoặc "PB18...", ta lấy 4 ký tự đầu.
	 * - Với mã kiểu "PP..." hoặc "PQ...", ta lấy 2 ký tự đầu.
	 */
	public static String getMergedPayerId(String customerId) {
	    String key;
	    if (customerId.startsWith("PC") || customerId.startsWith("PB")) {
	        // 2 chữ + 2 số, ví dụ "PC05", "PB18"
	        key = customerId.substring(0, 4);
	    } else {
	        // 2 chữ, ví dụ "PP", "PQ"
	        key = customerId.substring(0, 2);
	    }
	    // nếu không có trong map thì trả về chính key đó
	    return CTDL_MERGE_MAP.getOrDefault(key, key);
	}
	
	public static void main(String[] args) {
        // Sử dụng đoạn mã trong hàm main để kiểm tra
        List<InvoiceTest> lstInvoiceByOrder = new ArrayList<InvoiceTest>();
        
        InvoiceTest i1 = new InvoiceTest("123123");
        InvoiceTest i2 = new InvoiceTest("1231234");
        
        lstInvoiceByOrder.add(i1);
        lstInvoiceByOrder.add(i2);

        if (hasDuplicateBillIdTest(lstInvoiceByOrder)) {
            System.out.println("Có Invoice bị trùng billId.");
        } else {
            System.out.println("Không có Invoice nào bị trùng billId.");
        }
    }
}
