/**
 * PaytechServiceSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface PaytechServiceSoap extends java.rmi.Remote {
    public java.lang.String helloWorld() throws java.rmi.RemoteException;
    public java.lang.String token_GetExpired(int bankID, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankRequestLoaiHDResponseBankRequestLoaiHDResult bankRequestLoaiHD(int bankID, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankRequestResponseBankRequestResult bankRequest(java.lang.String maKH, java.lang.String diemThu, int bankID, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankRequestDurationResponseBankRequestDurationResult bankRequestDuration(int bankID, java.util.Calendar tuThoiDiem, java.util.Calendar denThoiDiem, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankRequestAddressResponseBankRequestAddressResult bankRequestAddress(int bankID, java.lang.String tenKH, java.lang.String diaChi, java.lang.String maDL, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult bankRequestMaDL(int bankID, java.lang.String token) throws java.rmi.RemoteException;
    public org.tempuri.BankCheckConfirmResponseBankCheckConfirmResult bankCheckConfirm(int bankID, java.lang.String maKH, java.lang.String maGiaoDich, java.lang.String token) throws java.rmi.RemoteException;
    public int bankConfirm(java.lang.String maKH, java.lang.String maHD, double soTien, java.util.Calendar ngayGio, java.lang.String maGiaoDich, java.lang.String maCN, java.lang.String diemThu, int daInHD, javax.xml.rpc.holders.StringHolder kyHieuSery, int bankID, java.lang.String token) throws java.rmi.RemoteException;
    public int bankCancel(java.lang.String maKH, java.lang.String maHD, double soTien, java.lang.String maGiaoDich, int bankID, java.lang.String token) throws java.rmi.RemoteException;
}
