/**
 * Ws_PayTechSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public interface Ws_PayTechSoap extends java.rmi.Remote {
    public evncpc.org.tempuri.Bankrequest_tiendatcocResponseBankrequest_tiendatcocResult bankrequest_tiendatcoc(java.lang.String ma_dviqly, int bankid) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult bankrequest_search(java.lang.String ma_khang) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequestResponseBankrequestResult bankrequest(java.lang.String ma_khang, java.lang.String madiemthu, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult bankrequest_detail(java.lang.String ma_dviqly, double id_hdon, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult bankcheckconfirm(int bankid, java.lang.String ma_khang, java.lang.String ma_gd, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequesthoadonResponseBankrequesthoadonResult bankrequesthoadon(java.lang.String ma_dviqly, double hoadon_id, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public java.lang.Object bankconfirm(java.lang.String ma_khang, double hoadon_id, double sotien, java.util.Calendar ngaygio, java.lang.String magiaodich, java.lang.String macn, java.lang.String kieuthu, int bankid, java.lang.String dainhd, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public java.lang.Object bankconfirm_dichvu(java.lang.String ma_dviqly, java.lang.String ma_khang, double hoadon_id, java.lang.String loai_hdon, double sotien, java.util.Calendar ngaygio, java.lang.String magiaodich, java.lang.String macn, java.lang.String kieuthu, int bankid, java.lang.String dainhd, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public java.lang.Object bankcancel(java.lang.String ma_khang, double hoadon_id, double sotien, java.lang.String magiaodich, java.lang.String mahuygiaodich, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public java.lang.String bankcancel_dichvu(java.lang.String ma_dviqly, java.lang.String ma_khang, double hoadon_id, java.lang.String loai_hdon, double sotien, java.lang.String magiaodich, java.lang.String mahuygiaodich, int bankid, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult bankrequestduration(java.lang.String ma_dviqly, int bankid, java.util.Calendar tuthoidiem, java.util.Calendar denthoidiem, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.Bankrequestduration_dichvuResponseBankrequestduration_dichvuResult bankrequestduration_dichvu(java.lang.String ma_dviqly, int bankid, java.util.Calendar tuthoidiem, java.util.Calendar denthoidiem, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult bankrequestaddress(java.lang.String madl, java.lang.String tenkh, java.lang.String diachikh, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult bankrequestaddress_moi(java.lang.String madl, java.lang.String tenkh, java.lang.String diachikh, java.lang.String pass_conn) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult bankrequestcustom(java.lang.String ma_khang, double hoadon_id, int bankid) throws java.rmi.RemoteException;
    public evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult bankrequestmadl() throws java.rmi.RemoteException;
    public evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult get_all_dienluc() throws java.rmi.RemoteException;
}
