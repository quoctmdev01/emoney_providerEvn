/**
 * PayBillFeesByCustomerCodeResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class PayBillFeesByCustomerCodeResponse  implements java.io.Serializable {
    private org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payBillFeesByCustomerCodeResult;

    public PayBillFeesByCustomerCodeResponse() {
    }

    public PayBillFeesByCustomerCodeResponse(
           org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payBillFeesByCustomerCodeResult) {
           this.payBillFeesByCustomerCodeResult = payBillFeesByCustomerCodeResult;
    }


    /**
     * Gets the payBillFeesByCustomerCodeResult value for this PayBillFeesByCustomerCodeResponse.
     * 
     * @return payBillFeesByCustomerCodeResult
     */
    public org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult getPayBillFeesByCustomerCodeResult() {
        return payBillFeesByCustomerCodeResult;
    }


    /**
     * Sets the payBillFeesByCustomerCodeResult value for this PayBillFeesByCustomerCodeResponse.
     * 
     * @param payBillFeesByCustomerCodeResult
     */
    public void setPayBillFeesByCustomerCodeResult(org.tempuri.PayBillFeesByCustomerCodeResponsePayBillFeesByCustomerCodeResult payBillFeesByCustomerCodeResult) {
        this.payBillFeesByCustomerCodeResult = payBillFeesByCustomerCodeResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PayBillFeesByCustomerCodeResponse)) return false;
        PayBillFeesByCustomerCodeResponse other = (PayBillFeesByCustomerCodeResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.payBillFeesByCustomerCodeResult==null && other.getPayBillFeesByCustomerCodeResult()==null) || 
             (this.payBillFeesByCustomerCodeResult!=null &&
              this.payBillFeesByCustomerCodeResult.equals(other.getPayBillFeesByCustomerCodeResult())));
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
        if (getPayBillFeesByCustomerCodeResult() != null) {
            _hashCode += getPayBillFeesByCustomerCodeResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PayBillFeesByCustomerCodeResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">PayBillFeesByCustomerCodeResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("payBillFeesByCustomerCodeResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PayBillFeesByCustomerCodeResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>PayBillFeesByCustomerCodeResponse>PayBillFeesByCustomerCodeResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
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
