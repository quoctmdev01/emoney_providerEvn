package evncpc.org.tempuri;

public class Ws_PayTechSoapProxy implements evncpc.org.tempuri.Ws_PayTechSoap {
  private String _endpoint = null;
  private evncpc.org.tempuri.Ws_PayTechSoap ws_PayTechSoap = null;
  
  public Ws_PayTechSoapProxy() {
    _initWs_PayTechSoapProxy();
  }
  
  public Ws_PayTechSoapProxy(String endpoint) {
    _endpoint = endpoint;
    _initWs_PayTechSoapProxy();
  }
  
  private void _initWs_PayTechSoapProxy() {
    try {
      ws_PayTechSoap = (new evncpc.org.tempuri.Ws_PayTechLocator()).getws_PayTechSoap();
      if (ws_PayTechSoap != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)ws_PayTechSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)ws_PayTechSoap)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (ws_PayTechSoap != null)
      ((javax.xml.rpc.Stub)ws_PayTechSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public evncpc.org.tempuri.Ws_PayTechSoap getWs_PayTechSoap() {
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap;
  }
  
  public evncpc.org.tempuri.Bankrequest_tiendatcocResponseBankrequest_tiendatcocResult bankrequest_tiendatcoc(java.lang.String ma_dviqly, int bankid) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequest_tiendatcoc(ma_dviqly, bankid);
  }
  
  public evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult bankrequest_search(java.lang.String ma_khang) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequest_search(ma_khang);
  }
  
  public evncpc.org.tempuri.BankrequestResponseBankrequestResult bankrequest(java.lang.String ma_khang, java.lang.String madiemthu, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequest(ma_khang, madiemthu, bankid, pass_conn);
  }
  
  public evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult bankrequest_detail(java.lang.String ma_dviqly, double id_hdon, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequest_detail(ma_dviqly, id_hdon, bankid, pass_conn);
  }
  
  public evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult bankcheckconfirm(int bankid, java.lang.String ma_khang, java.lang.String ma_gd, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankcheckconfirm(bankid, ma_khang, ma_gd, pass_conn);
  }
  
  public evncpc.org.tempuri.BankrequesthoadonResponseBankrequesthoadonResult bankrequesthoadon(java.lang.String ma_dviqly, double hoadon_id, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequesthoadon(ma_dviqly, hoadon_id, bankid, pass_conn);
  }
  
  public java.lang.Object bankconfirm(java.lang.String ma_khang, double hoadon_id, double sotien, java.util.Calendar ngaygio, java.lang.String magiaodich, java.lang.String macn, java.lang.String kieuthu, int bankid, java.lang.String dainhd, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankconfirm(ma_khang, hoadon_id, sotien, ngaygio, magiaodich, macn, kieuthu, bankid, dainhd, pass_conn);
  }
  
  public java.lang.Object bankconfirm_dichvu(java.lang.String ma_dviqly, java.lang.String ma_khang, double hoadon_id, java.lang.String loai_hdon, double sotien, java.util.Calendar ngaygio, java.lang.String magiaodich, java.lang.String macn, java.lang.String kieuthu, int bankid, java.lang.String dainhd, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankconfirm_dichvu(ma_dviqly, ma_khang, hoadon_id, loai_hdon, sotien, ngaygio, magiaodich, macn, kieuthu, bankid, dainhd, pass_conn);
  }
  
  public java.lang.Object bankcancel(java.lang.String ma_khang, double hoadon_id, double sotien, java.lang.String magiaodich, java.lang.String mahuygiaodich, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankcancel(ma_khang, hoadon_id, sotien, magiaodich, mahuygiaodich, bankid, pass_conn);
  }
  
  public java.lang.String bankcancel_dichvu(java.lang.String ma_dviqly, java.lang.String ma_khang, double hoadon_id, java.lang.String loai_hdon, double sotien, java.lang.String magiaodich, java.lang.String mahuygiaodich, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankcancel_dichvu(ma_dviqly, ma_khang, hoadon_id, loai_hdon, sotien, magiaodich, mahuygiaodich, bankid, pass_conn);
  }
  
  public evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult bankrequestduration(java.lang.String ma_dviqly, int bankid, java.util.Calendar tuthoidiem, java.util.Calendar denthoidiem, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestduration(ma_dviqly, bankid, tuthoidiem, denthoidiem, pass_conn);
  }
  
  public evncpc.org.tempuri.Bankrequestduration_dichvuResponseBankrequestduration_dichvuResult bankrequestduration_dichvu(java.lang.String ma_dviqly, int bankid, java.util.Calendar tuthoidiem, java.util.Calendar denthoidiem, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestduration_dichvu(ma_dviqly, bankid, tuthoidiem, denthoidiem, pass_conn);
  }
  
  public evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult bankrequestaddress(java.lang.String madl, java.lang.String tenkh, java.lang.String diachikh, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestaddress(madl, tenkh, diachikh, pass_conn);
  }
  
  public evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult bankrequestaddress_moi(java.lang.String madl, java.lang.String tenkh, java.lang.String diachikh, java.lang.String pass_conn) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestaddress_moi(madl, tenkh, diachikh, pass_conn);
  }
  
  public evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult bankrequestcustom(java.lang.String ma_khang, double hoadon_id, int bankid) throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestcustom(ma_khang, hoadon_id, bankid);
  }
  
  public evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult bankrequestmadl() throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.bankrequestmadl();
  }
  
  public evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult get_all_dienluc() throws java.rmi.RemoteException{
    if (ws_PayTechSoap == null)
      _initWs_PayTechSoapProxy();
    return ws_PayTechSoap.get_all_dienluc();
  }
  
  
}