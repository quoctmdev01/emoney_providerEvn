/**
 * BankRequestMaDLResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankRequestMaDLResponse  implements java.io.Serializable {
    private org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult bankRequestMaDLResult;

    public BankRequestMaDLResponse() {
    }

    public BankRequestMaDLResponse(
           org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult bankRequestMaDLResult) {
           this.bankRequestMaDLResult = bankRequestMaDLResult;
    }


    /**
     * Gets the bankRequestMaDLResult value for this BankRequestMaDLResponse.
     * 
     * @return bankRequestMaDLResult
     */
    public org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult getBankRequestMaDLResult() {
        return bankRequestMaDLResult;
    }


    /**
     * Sets the bankRequestMaDLResult value for this BankRequestMaDLResponse.
     * 
     * @param bankRequestMaDLResult
     */
    public void setBankRequestMaDLResult(org.tempuri.BankRequestMaDLResponseBankRequestMaDLResult bankRequestMaDLResult) {
        this.bankRequestMaDLResult = bankRequestMaDLResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankRequestMaDLResponse)) return false;
        BankRequestMaDLResponse other = (BankRequestMaDLResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankRequestMaDLResult==null && other.getBankRequestMaDLResult()==null) || 
             (this.bankRequestMaDLResult!=null &&
              this.bankRequestMaDLResult.equals(other.getBankRequestMaDLResult())));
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
        if (getBankRequestMaDLResult() != null) {
            _hashCode += getBankRequestMaDLResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankRequestMaDLResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankRequestMaDLResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankRequestMaDLResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankRequestMaDLResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>BankRequestMaDLResponse>BankRequestMaDLResult"));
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
