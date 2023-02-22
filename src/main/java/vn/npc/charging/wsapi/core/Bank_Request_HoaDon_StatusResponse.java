/**
 * Bank_Request_HoaDon_StatusResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class Bank_Request_HoaDon_StatusResponse  implements java.io.Serializable {
    private java.lang.String bank_Request_HoaDon_StatusReturn;

    public Bank_Request_HoaDon_StatusResponse() {
    }

    public Bank_Request_HoaDon_StatusResponse(
           java.lang.String bank_Request_HoaDon_StatusReturn) {
           this.bank_Request_HoaDon_StatusReturn = bank_Request_HoaDon_StatusReturn;
    }


    /**
     * Gets the bank_Request_HoaDon_StatusReturn value for this Bank_Request_HoaDon_StatusResponse.
     * 
     * @return bank_Request_HoaDon_StatusReturn
     */
    public java.lang.String getBank_Request_HoaDon_StatusReturn() {
        return bank_Request_HoaDon_StatusReturn;
    }


    /**
     * Sets the bank_Request_HoaDon_StatusReturn value for this Bank_Request_HoaDon_StatusResponse.
     * 
     * @param bank_Request_HoaDon_StatusReturn
     */
    public void setBank_Request_HoaDon_StatusReturn(java.lang.String bank_Request_HoaDon_StatusReturn) {
        this.bank_Request_HoaDon_StatusReturn = bank_Request_HoaDon_StatusReturn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bank_Request_HoaDon_StatusResponse)) return false;
        Bank_Request_HoaDon_StatusResponse other = (Bank_Request_HoaDon_StatusResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bank_Request_HoaDon_StatusReturn==null && other.getBank_Request_HoaDon_StatusReturn()==null) || 
             (this.bank_Request_HoaDon_StatusReturn!=null &&
              this.bank_Request_HoaDon_StatusReturn.equals(other.getBank_Request_HoaDon_StatusReturn())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getBank_Request_HoaDon_StatusReturn() != null) {
            _hashCode += getBank_Request_HoaDon_StatusReturn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bank_Request_HoaDon_StatusResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bank_Request_HoaDon_StatusReturn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusReturn"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
