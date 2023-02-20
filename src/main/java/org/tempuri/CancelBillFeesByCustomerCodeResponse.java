/**
 * CancelBillFeesByCustomerCodeResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancelBillFeesByCustomerCodeResponse  implements java.io.Serializable {
    private java.lang.Integer cancelBillFeesByCustomerCodeResult;

    public CancelBillFeesByCustomerCodeResponse() {
    }

    public CancelBillFeesByCustomerCodeResponse(
           java.lang.Integer cancelBillFeesByCustomerCodeResult) {
           this.cancelBillFeesByCustomerCodeResult = cancelBillFeesByCustomerCodeResult;
    }


    /**
     * Gets the cancelBillFeesByCustomerCodeResult value for this CancelBillFeesByCustomerCodeResponse.
     * 
     * @return cancelBillFeesByCustomerCodeResult
     */
    public java.lang.Integer getCancelBillFeesByCustomerCodeResult() {
        return cancelBillFeesByCustomerCodeResult;
    }


    /**
     * Sets the cancelBillFeesByCustomerCodeResult value for this CancelBillFeesByCustomerCodeResponse.
     * 
     * @param cancelBillFeesByCustomerCodeResult
     */
    public void setCancelBillFeesByCustomerCodeResult(java.lang.Integer cancelBillFeesByCustomerCodeResult) {
        this.cancelBillFeesByCustomerCodeResult = cancelBillFeesByCustomerCodeResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancelBillFeesByCustomerCodeResponse)) return false;
        CancelBillFeesByCustomerCodeResponse other = (CancelBillFeesByCustomerCodeResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cancelBillFeesByCustomerCodeResult==null && other.getCancelBillFeesByCustomerCodeResult()==null) || 
             (this.cancelBillFeesByCustomerCodeResult!=null &&
              this.cancelBillFeesByCustomerCodeResult.equals(other.getCancelBillFeesByCustomerCodeResult())));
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
        if (getCancelBillFeesByCustomerCodeResult() != null) {
            _hashCode += getCancelBillFeesByCustomerCodeResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancelBillFeesByCustomerCodeResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">CancelBillFeesByCustomerCodeResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancelBillFeesByCustomerCodeResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancelBillFeesByCustomerCodeResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
