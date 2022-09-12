package org.tempuri;

public class PaytechServiceSoapProxy implements org.tempuri.PaytechServiceSoap {
  private String _endpoint = null;
  private org.tempuri.PaytechServiceSoap paytechServiceSoap = null;
  
  public PaytechServiceSoapProxy() {
    _initPaytechServiceSoapProxy();
  }
  
  public PaytechServiceSoapProxy(String endpoint) {
    _endpoint = endpoint;
    _initPaytechServiceSoapProxy();
  }
  
  private void _initPaytechServiceSoapProxy() {
    try {
      paytechServiceSoap = (new org.tempuri.PaytechServiceLocator()).getPaytechServiceSoap();
      if (paytechServiceSoap != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)paytechServiceSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)paytechServiceSoap)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (paytechServiceSoap != null)
      ((javax.xml.rpc.Stub)paytechServiceSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.PaytechServiceSoap getPaytechServiceSoap() {
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap;
  }
  
  public java.lang.String helloWorld() throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.helloWorld();
  }
  
  public java.lang.String token_GetExpired(int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.token_GetExpired(bankID, token);
  }
  
  public org.tempuri.BankRequestLoaiHDResponseBankRequestLoaiHDResult bankRequestLoaiHD(int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankRequestLoaiHD(bankID, token);
  }
  
  public org.tempuri.BankRequestResponseBankRequestResult bankRequest(java.lang.String maKH, java.lang.String diemThu, int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankRequest(maKH, diemThu, bankID, token);
  }
  
  public org.tempuri.BankRequestDurationResponseBankRequestDurationResult bankRequestDuration(int bankID, java.util.Calendar tuThoiDiem, java.util.Calendar denThoiDiem, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankRequestDuration(bankID, tuThoiDiem, denThoiDiem, token);
  }
  
  public org.tempuri.BankRequestAddressResponseBankRequestAddressResult bankRequestAddress(int bankID, java.lang.String tenKH, java.lang.String diaChi, java.lang.String maDL, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankRequestAddress(bankID, tenKH, diaChi, maDL, token);
  }
  
  public org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult bankRequestMaDL(int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankRequestMaDL(bankID, token);
  }
  
  public org.tempuri.BankCheckConfirmResponseBankCheckConfirmResult bankCheckConfirm(int bankID, java.lang.String maKH, java.lang.String maGiaoDich, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankCheckConfirm(bankID, maKH, maGiaoDich, token);
  }
  
  public int bankConfirm(java.lang.String maKH, java.lang.String maHD, double soTien, java.util.Calendar ngayGio, java.lang.String maGiaoDich, java.lang.String maCN, java.lang.String diemThu, int daInHD, javax.xml.rpc.holders.StringHolder kyHieuSery, int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankConfirm(maKH, maHD, soTien, ngayGio, maGiaoDich, maCN, diemThu, daInHD, kyHieuSery, bankID, token);
  }
  
  public int bankCancel(java.lang.String maKH, java.lang.String maHD, double soTien, java.lang.String maGiaoDich, int bankID, java.lang.String token) throws java.rmi.RemoteException{
    if (paytechServiceSoap == null)
      _initPaytechServiceSoapProxy();
    return paytechServiceSoap.bankCancel(maKH, maHD, soTien, maGiaoDich, bankID, token);
  }
  
  
}