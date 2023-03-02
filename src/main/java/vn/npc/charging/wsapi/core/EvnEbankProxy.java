package vn.npc.charging.wsapi.core;

public class EvnEbankProxy implements vn.npc.charging.wsapi.core.EvnEbank {
  private String _endpoint = null;
  private vn.npc.charging.wsapi.core.EvnEbank evnEbank = null;
  
  public EvnEbankProxy() {
    _initEvnEbankProxy();
  }
  
  public EvnEbankProxy(String endpoint) {
    _endpoint = endpoint;
    _initEvnEbankProxy();
  }
  
  private void _initEvnEbankProxy() {
    try {
      evnEbank = (new vn.npc.charging.wsapi.core.EvnEbankSoap11QSServiceLocator()).getEvnEbankSoap11QSPort();
      if (evnEbank != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)evnEbank)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)evnEbank)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (evnEbank != null)
      ((javax.xml.rpc.Stub)evnEbank)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public vn.npc.charging.wsapi.core.EvnEbank getEvnEbank() {
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank;
  }
  
  public vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse bank_Request_HoaDon_Status(vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusRequest bank_Request_HoaDon_StatusRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.bank_Request_HoaDon_Status(bank_Request_HoaDon_StatusRequest);
  }
  
  public vn.npc.charging.wsapi.core.BankRequestDLResponse bankRequestDL(vn.npc.charging.wsapi.core.BankRequestDLRequest bankRequestDLRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.bankRequestDL(bankRequestDLRequest);
  }
  
  public vn.npc.charging.wsapi.core.CancelTransConfirmResponse cancelTransConfirm(vn.npc.charging.wsapi.core.CancelTransConfirmRequest cancelTransConfirmRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.cancelTransConfirm(cancelTransConfirmRequest);
  }
  
  public vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse cancelTransConfirmCmis(vn.npc.charging.wsapi.core.CancelTransConfirmCmisRequest cancelTransConfirmCmisRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.cancelTransConfirmCmis(cancelTransConfirmCmisRequest);
  }
  
  public vn.npc.charging.wsapi.core.QueryBillInfoResponse queryBillInfo(vn.npc.charging.wsapi.core.QueryBillInfoRequest queryBillInfoRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.queryBillInfo(queryBillInfoRequest);
  }
  
  public vn.npc.charging.wsapi.core.QueryCustomerAddressResponse queryCustomerAddress(vn.npc.charging.wsapi.core.QueryCustomerAddressRequest queryCustomerAddressRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.queryCustomerAddress(queryCustomerAddressRequest);
  }
  
  public vn.npc.charging.wsapi.core.QueryCustomerInfoResponse queryCustomerInfo(vn.npc.charging.wsapi.core.QueryCustomerInfoRequest queryCustomerInfoRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.queryCustomerInfo(queryCustomerInfoRequest);
  }
  
  public vn.npc.charging.wsapi.core.TransConfirmResponse transConfirm(vn.npc.charging.wsapi.core.TransConfirmRequest transConfirmRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.transConfirm(transConfirmRequest);
  }
  
  public vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse queryCustomerInfoDetails(vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsRequest queryCustomerInfoDetailsRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.queryCustomerInfoDetails(queryCustomerInfoDetailsRequest);
  }
  
  public vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse queryBillInfoDetails(vn.npc.charging.wsapi.core.QueryBillInfoDetailsRequest queryBillInfoDetailsRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.queryBillInfoDetails(queryBillInfoDetailsRequest);
  }
  
  public vn.npc.charging.wsapi.core.TransConfirmExternalResponse transConfirmExternal(vn.npc.charging.wsapi.core.TransConfirmExternalRequest transConfirmExternalRequest) throws java.rmi.RemoteException{
    if (evnEbank == null)
      _initEvnEbankProxy();
    return evnEbank.transConfirmExternal(transConfirmExternalRequest);
  }
  
  
}