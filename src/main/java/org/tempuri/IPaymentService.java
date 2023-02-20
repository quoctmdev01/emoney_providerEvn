/**
 * IPaymentService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface IPaymentService extends java.rmi.Remote {
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.DonViInfo[] getDonViEVNSPC(java.lang.String maDonViQL) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo getCustomerInfo(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo getCustomerFeeInfo(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfoECPAY getCustomerInfoForECPay(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo[] getListCustomerInfo(java.lang.String bankID, java.lang.Integer hoaDonID, java.lang.String customerName, java.lang.String address, java.lang.String maDonViQL) throws java.rmi.RemoteException;
    public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.PaymentInfo[] getPaymentInfos(java.lang.String bankID, java.util.Calendar tuNgay, java.util.Calendar denNgay, java.lang.String transactionCode) throws java.rmi.RemoteException;
    public org.tempuri.PayBillsByCustomerCodeResponsePayBillsByCustomerCodeResult payBillsByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException;
    public org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payBillFeesByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException;
    public org.tempuri.PayBillsByHoaDonIDResponsePayBillsByHoaDonIDResult payBillsByHoaDonID(java.lang.String bankID, java.lang.String maDonViQL, java.lang.String[] hoaDonID, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException;
    public java.lang.Integer cancelBillsByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException;
    public java.lang.Integer cancelBillFeesByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException;
    public java.lang.Integer cancelBillsByHoaDonID(java.lang.String bankID, java.lang.String maDonViQL, java.lang.String[] hoaDonID, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException;
    public org.tempuri.GetHanMucTienThuResponseGetHanMucTienThuResult getHanMucTienThu(java.lang.String bankID, java.lang.String maDonViQL) throws java.rmi.RemoteException;
    public org.tempuri.CheckBillResponseCheckBillResult checkBill(java.lang.String customerCode, java.lang.Integer hoaDonID, java.lang.String bankID) throws java.rmi.RemoteException;
    public org.tempuri.GetBillByBankResponseGetBillByBankResult getBillByBank(java.lang.String bankID, java.lang.String maDonViQL, java.util.Calendar tuNgay, java.util.Calendar denNgay, java.lang.String loaiGiaoDich) throws java.rmi.RemoteException;
    public org.tempuri.GetPhieuThuTienDienResponseGetPhieuThuTienDienResult getPhieuThuTienDien(java.lang.String bankID, java.lang.String transactionCode, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException;
    public org.tempuri.GetPhieuThuTienCSPKResponseGetPhieuThuTienCSPKResult getPhieuThuTienCSPK(java.lang.String bankID, java.lang.String transactionCode, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException;
    public org.tempuri.GetPhieuThuTienDichVuResponseGetPhieuThuTienDichVuResult getPhieuThuTienDichVu(java.lang.String bankID, java.lang.String transactionCode, java.lang.String loaiHDon, java.lang.Integer loaiPSinh, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException;
}
