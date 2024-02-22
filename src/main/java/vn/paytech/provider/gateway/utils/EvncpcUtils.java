package vn.paytech.provider.gateway.utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import vn.paytech.provider.gateway.entity.Invoice;

public class EvncpcUtils {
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
