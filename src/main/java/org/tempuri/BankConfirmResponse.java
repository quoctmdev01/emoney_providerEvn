/**
 * BankConfirmResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankConfirmResponse  implements java.io.Serializable {
    private int bankConfirmResult;

    private java.lang.String kyHieuSery;

    public BankConfirmResponse() {
    }

    public BankConfirmResponse(
           int bankConfirmResult,
           java.lang.String kyHieuSery) {
           this.bankConfirmResult = bankConfirmResult;
           this.kyHieuSery = kyHieuSery;
    }


    /**
     * Gets the bankConfirmResult value for this BankConfirmResponse.
     * 
     * @return bankConfirmResult
     */
    public int getBankConfirmResult() {
        return bankConfirmResult;
    }


    /**
     * Sets the bankConfirmResult value for this BankConfirmResponse.
     * 
     * @param bankConfirmResult
     */
    public void setBankConfirmResult(int bankConfirmResult) {
        this.bankConfirmResult = bankConfirmResult;
    }


    /**
     * Gets the kyHieuSery value for this BankConfirmResponse.
     * 
     * @return kyHieuSery
     */
    public java.lang.String getKyHieuSery() {
        return kyHieuSery;
    }


    /**
     * Sets the kyHieuSery value for this BankConfirmResponse.
     * 
     * @param kyHieuSery
     */
    public void setKyHieuSery(java.lang.String kyHieuSery) {
        this.kyHieuSery = kyHieuSery;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankConfirmResponse)) return false;
        BankConfirmResponse other = (BankConfirmResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.bankConfirmResult == other.getBankConfirmResult() &&
            ((this.kyHieuSery==null && other.getKyHieuSery()==null) || 
             (this.kyHieuSery!=null &&
              this.kyHieuSery.equals(other.getKyHieuSery())));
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
        _hashCode += getBankConfirmResult();
        if (getKyHieuSery() != null) {
            _hashCode += getKyHieuSery().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankConfirmResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankConfirmResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankConfirmResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankConfirmResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("kyHieuSery");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "KyHieuSery"));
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
