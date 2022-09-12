package evnit.webservice.service;

public class ConnectToEVNProxy implements evnit.webservice.service.ConnectToEVN {
  private String _endpoint = null;
  private evnit.webservice.service.ConnectToEVN connectToEVN = null;
  
  public ConnectToEVNProxy() {
    _initConnectToEVNProxy();
  }
  
  public ConnectToEVNProxy(String endpoint) {
    _endpoint = endpoint;
    _initConnectToEVNProxy();
  }
  
  private void _initConnectToEVNProxy() {
    try {
      connectToEVN = (new evnit.webservice.service.ConnectToEVNServiceLocator()).getConnectToEVNPort();
      if (connectToEVN != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)connectToEVN)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)connectToEVN)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (connectToEVN != null)
      ((javax.xml.rpc.Stub)connectToEVN)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public evnit.webservice.service.ConnectToEVN getConnectToEVN() {
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN;
  }
  
  public java.lang.String[] getBill(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.getBill(arg0, arg1, arg2, arg3, arg4, arg5);
  }
  
  public java.lang.String[] dopayment3(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.dopayment3(arg0, arg1, arg2, arg3, arg4);
  }
  
  public java.lang.String[] doPayment(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, java.lang.String arg9, java.lang.String arg10, java.lang.String arg11) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.doPayment(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11);
  }
  
  public java.lang.String[] revert(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.revert(arg0, arg1, arg2, arg3, arg4, arg5);
  }
  
  public java.lang.String[] dailyPayment(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.dailyPayment(arg0, arg1, arg2, arg3, arg4);
  }
  
  public java.lang.String[] getBill3(java.lang.String arg0, java.lang.String arg1) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.getBill3(arg0, arg1);
  }
  
  public java.lang.String[][] getBill2(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.getBill2(arg0, arg1, arg2, arg3);
  }
  
  public java.lang.String[] doPayment2(java.lang.String arg0) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.doPayment2(arg0);
  }
  
  public java.lang.String[][] billDetail(java.lang.String madvql, java.lang.String makh, java.lang.String mahdon) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.billDetail(madvql, makh, mahdon);
  }
  
  public java.lang.String[][] billDetail2(java.lang.String madvql, java.lang.String makh, java.lang.String mahdon) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.billDetail2(madvql, makh, mahdon);
  }
  
  public java.lang.String[][] searchCutomer(java.lang.String name, java.lang.String addr, java.lang.String makh, java.lang.String sogcs, int max_result) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.searchCutomer(name, addr, makh, sogcs, max_result);
  }
  
  public java.lang.String[] logBankPayment(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.logBankPayment(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7);
  }
  
  public java.lang.String[] logBankCollect(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.logBankCollect(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
  }
  
  public java.lang.String[] getBillV2(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.getBillV2(arg0, arg1, arg2, arg3, arg4, arg5);
  }
  
  public java.lang.String[] doPaymentV2(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, java.lang.String arg9, java.lang.String arg10, java.lang.String arg11) throws java.rmi.RemoteException{
    if (connectToEVN == null)
      _initConnectToEVNProxy();
    return connectToEVN.doPaymentV2(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11);
  }
  
  
}