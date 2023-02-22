/**
 * EvnEbankSoap11QSService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public interface EvnEbankSoap11QSService extends javax.xml.rpc.Service {

/**
 * OSB Service
 */
    public java.lang.String getEvnEbankSoap11QSPortAddress();

    public vn.npc.charging.wsapi.core.EvnEbank getEvnEbankSoap11QSPort() throws javax.xml.rpc.ServiceException;

    public vn.npc.charging.wsapi.core.EvnEbank getEvnEbankSoap11QSPort(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
