/**
 * BankRequestDurationResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankRequestDurationResponse  implements java.io.Serializable {
    private org.tempuri.BankRequestDurationResponseBankRequestDurationResult bankRequestDurationResult;

    public BankRequestDurationResponse() {
    }

    public BankRequestDurationResponse(
           org.tempuri.BankRequestDurationResponseBankRequestDurationResult bankRequestDurationResult) {
           this.bankRequestDurationResult = bankRequestDurationResult;
    }


    /**
     * Gets the bankRequestDurationResult value for this BankRequestDurationResponse.
     * 
     * @return bankRequestDurationResult
     */
    public org.tempuri.BankRequestDurationResponseBankRequestDurationResult getBankRequestDurationResult() {
        return bankRequestDurationResult;
    }


    /**
     * Sets the bankRequestDurationResult value for this BankRequestDurationResponse.
     * 
     * @param bankRequestDurationResult
     */
    public void setBankRequestDurationResult(org.tempuri.BankRequestDurationResponseBankRequestDurationResult bankRequestDurationResult) {
        this.bankRequestDurationResult = bankRequestDurationResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankRequestDurationResponse)) return false;
        BankRequestDurationResponse other = (BankRequestDurationResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankRequestDurationResult==null && other.getBankRequestDurationResult()==null) || 
             (this.bankRequestDurationResult!=null &&
              this.bankRequestDurationResult.equals(other.getBankRequestDurationResult())));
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
        if (getBankRequestDurationResult() != null) {
            _hashCode += getBankRequestDurationResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankRequestDurationResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankRequestDurationResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankRequestDurationResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankRequestDurationResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>BankRequestDurationResponse>BankRequestDurationResult"));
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
