/**
 * EvnEbankSoap11QSServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class EvnEbankSoap11QSServiceLocator extends org.apache.axis.client.Service implements vn.npc.charging.wsapi.core.EvnEbankSoap11QSService {

/**
 * OSB Service
 */

    public EvnEbankSoap11QSServiceLocator() {
    }


    public EvnEbankSoap11QSServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public EvnEbankSoap11QSServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for EvnEbankSoap11QSPort
    private java.lang.String EvnEbankSoap11QSPort_address = "http://ebank.npc.com.vn:80/npc-charging-wsapi";

    public java.lang.String getEvnEbankSoap11QSPortAddress() {
        return EvnEbankSoap11QSPort_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String EvnEbankSoap11QSPortWSDDServiceName = "EvnEbankSoap11QSPort";

    public java.lang.String getEvnEbankSoap11QSPortWSDDServiceName() {
        return EvnEbankSoap11QSPortWSDDServiceName;
    }

    public void setEvnEbankSoap11QSPortWSDDServiceName(java.lang.String name) {
        EvnEbankSoap11QSPortWSDDServiceName = name;
    }

    public vn.npc.charging.wsapi.core.EvnEbank getEvnEbankSoap11QSPort() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(EvnEbankSoap11QSPort_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getEvnEbankSoap11QSPort(endpoint);
    }

    public vn.npc.charging.wsapi.core.EvnEbank getEvnEbankSoap11QSPort(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            vn.npc.charging.wsapi.core.EvnEbankSoap11Stub _stub = new vn.npc.charging.wsapi.core.EvnEbankSoap11Stub(portAddress, this);
            _stub.setPortName(getEvnEbankSoap11QSPortWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setEvnEbankSoap11QSPortEndpointAddress(java.lang.String address) {
        EvnEbankSoap11QSPort_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (vn.npc.charging.wsapi.core.EvnEbank.class.isAssignableFrom(serviceEndpointInterface)) {
                vn.npc.charging.wsapi.core.EvnEbankSoap11Stub _stub = new vn.npc.charging.wsapi.core.EvnEbankSoap11Stub(new java.net.URL(EvnEbankSoap11QSPort_address), this);
                _stub.setPortName(getEvnEbankSoap11QSPortWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("EvnEbankSoap11QSPort".equals(inputPortName)) {
            return getEvnEbankSoap11QSPort();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "EvnEbankSoap11QSService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "EvnEbankSoap11QSPort"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("EvnEbankSoap11QSPort".equals(portName)) {
            setEvnEbankSoap11QSPortEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
