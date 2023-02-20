package org.tempuri;

public class IPaymentServiceProxy implements org.tempuri.IPaymentService {
  private String _endpoint = null;
  private org.tempuri.IPaymentService iPaymentService = null;
  
  public IPaymentServiceProxy() {
    _initIPaymentServiceProxy();
  }
  
  public IPaymentServiceProxy(String endpoint) {
    _endpoint = endpoint;
    _initIPaymentServiceProxy();
  }
  
  private void _initIPaymentServiceProxy() {
    try {
      iPaymentService = (new org.tempuri.PaymentServiceLocator()).getBasicHttpBinding_IPaymentService();
      if (iPaymentService != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)iPaymentService)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)iPaymentService)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (iPaymentService != null)
      ((javax.xml.rpc.Stub)iPaymentService)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.IPaymentService getIPaymentService() {
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService;
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.DonViInfo[] getDonViEVNSPC(java.lang.String maDonViQL) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getDonViEVNSPC(maDonViQL);
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo getCustomerInfo(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getCustomerInfo(bankID, customerCode);
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo getCustomerFeeInfo(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getCustomerFeeInfo(bankID, customerCode);
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfoECPAY getCustomerInfoForECPay(java.lang.String bankID, java.lang.String customerCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getCustomerInfoForECPay(bankID, customerCode);
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.CustomerInfo[] getListCustomerInfo(java.lang.String bankID, java.lang.Integer hoaDonID, java.lang.String customerName, java.lang.String address, java.lang.String maDonViQL) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getListCustomerInfo(bankID, hoaDonID, customerName, address, maDonViQL);
  }
  
  public org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC.PaymentInfo[] getPaymentInfos(java.lang.String bankID, java.util.Calendar tuNgay, java.util.Calendar denNgay, java.lang.String transactionCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getPaymentInfos(bankID, tuNgay, denNgay, transactionCode);
  }
  
  public org.tempuri.PayBillsByCustomerCodeResponsePayBillsByCustomerCodeResult payBillsByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.payBillsByCustomerCode(bankID, customerCode, billCodes, amount, payDate, transactionCode, kyHieuHoaDon, departCode, daInHD);
  }
  
  public org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payBillFeesByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.payBillFeesByCustomerCode(bankID, customerCode, billCodes, amount, payDate, transactionCode, kyHieuHoaDon, departCode, daInHD);
  }
  
  public org.tempuri.PayBillsByHoaDonIDResponsePayBillsByHoaDonIDResult payBillsByHoaDonID(java.lang.String bankID, java.lang.String maDonViQL, java.lang.String[] hoaDonID, long[] amount, java.util.Calendar payDate, java.lang.String[] transactionCode, java.lang.String kyHieuHoaDon, java.lang.String departCode, java.lang.String daInHD) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.payBillsByHoaDonID(bankID, maDonViQL, hoaDonID, amount, payDate, transactionCode, kyHieuHoaDon, departCode, daInHD);
  }
  
  public java.lang.Integer cancelBillsByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.cancelBillsByCustomerCode(bankID, customerCode, billCodes, amount, cancelDate, transactionCode);
  }
  
  public java.lang.Integer cancelBillFeesByCustomerCode(java.lang.String bankID, java.lang.String customerCode, java.lang.String[] billCodes, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.cancelBillFeesByCustomerCode(bankID, customerCode, billCodes, amount, cancelDate, transactionCode);
  }
  
  public java.lang.Integer cancelBillsByHoaDonID(java.lang.String bankID, java.lang.String maDonViQL, java.lang.String[] hoaDonID, long[] amount, java.util.Calendar cancelDate, java.lang.String[] transactionCode) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.cancelBillsByHoaDonID(bankID, maDonViQL, hoaDonID, amount, cancelDate, transactionCode);
  }
  
  public org.tempuri.GetHanMucTienThuResponseGetHanMucTienThuResult getHanMucTienThu(java.lang.String bankID, java.lang.String maDonViQL) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getHanMucTienThu(bankID, maDonViQL);
  }
  
  public org.tempuri.CheckBillResponseCheckBillResult checkBill(java.lang.String customerCode, java.lang.Integer hoaDonID, java.lang.String bankID) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.checkBill(customerCode, hoaDonID, bankID);
  }
  
  public org.tempuri.GetBillByBankResponseGetBillByBankResult getBillByBank(java.lang.String bankID, java.lang.String maDonViQL, java.util.Calendar tuNgay, java.util.Calendar denNgay, java.lang.String loaiGiaoDich) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getBillByBank(bankID, maDonViQL, tuNgay, denNgay, loaiGiaoDich);
  }
  
  public org.tempuri.GetPhieuThuTienDienResponseGetPhieuThuTienDienResult getPhieuThuTienDien(java.lang.String bankID, java.lang.String transactionCode, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getPhieuThuTienDien(bankID, transactionCode, hoaDonID, soTien);
  }
  
  public org.tempuri.GetPhieuThuTienCSPKResponseGetPhieuThuTienCSPKResult getPhieuThuTienCSPK(java.lang.String bankID, java.lang.String transactionCode, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getPhieuThuTienCSPK(bankID, transactionCode, hoaDonID, soTien);
  }
  
  public org.tempuri.GetPhieuThuTienDichVuResponseGetPhieuThuTienDichVuResult getPhieuThuTienDichVu(java.lang.String bankID, java.lang.String transactionCode, java.lang.String loaiHDon, java.lang.Integer loaiPSinh, java.lang.Integer hoaDonID, java.lang.Long soTien) throws java.rmi.RemoteException{
    if (iPaymentService == null)
      _initIPaymentServiceProxy();
    return iPaymentService.getPhieuThuTienDichVu(bankID, transactionCode, loaiHDon, loaiPSinh, hoaDonID, soTien);
  }
  
  
}