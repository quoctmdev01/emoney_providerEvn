/**
 * EvnEbank.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public interface EvnEbank extends java.rmi.Remote {
    public vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse bank_Request_HoaDon_Status(vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusRequest bank_Request_HoaDon_StatusRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.BankRequestDLResponse bankRequestDL(vn.npc.charging.wsapi.core.BankRequestDLRequest bankRequestDLRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.CancelTransConfirmResponse cancelTransConfirm(vn.npc.charging.wsapi.core.CancelTransConfirmRequest cancelTransConfirmRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse cancelTransConfirmCmis(vn.npc.charging.wsapi.core.CancelTransConfirmCmisRequest cancelTransConfirmCmisRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.QueryBillInfoResponse queryBillInfo(vn.npc.charging.wsapi.core.QueryBillInfoRequest queryBillInfoRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.QueryCustomerAddressResponse queryCustomerAddress(vn.npc.charging.wsapi.core.QueryCustomerAddressRequest queryCustomerAddressRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.QueryCustomerInfoResponse queryCustomerInfo(vn.npc.charging.wsapi.core.QueryCustomerInfoRequest queryCustomerInfoRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.TransConfirmResponse transConfirm(vn.npc.charging.wsapi.core.TransConfirmRequest transConfirmRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse queryCustomerInfoDetails(vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsRequest queryCustomerInfoDetailsRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse queryBillInfoDetails(vn.npc.charging.wsapi.core.QueryBillInfoDetailsRequest queryBillInfoDetailsRequest) throws java.rmi.RemoteException;
    public vn.npc.charging.wsapi.core.TransConfirmExternalResponse transConfirmExternal(vn.npc.charging.wsapi.core.TransConfirmExternalRequest transConfirmExternalRequest) throws java.rmi.RemoteException;
}
