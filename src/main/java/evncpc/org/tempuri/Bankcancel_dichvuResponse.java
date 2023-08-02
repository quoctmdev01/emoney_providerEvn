/**
 * Bankcancel_dichvuResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankcancel_dichvuResponse  implements java.io.Serializable {
    private java.lang.String bankcancel_dichvuResult;

    public Bankcancel_dichvuResponse() {
    }

    public Bankcancel_dichvuResponse(
           java.lang.String bankcancel_dichvuResult) {
           this.bankcancel_dichvuResult = bankcancel_dichvuResult;
    }


    /**
     * Gets the bankcancel_dichvuResult value for this Bankcancel_dichvuResponse.
     * 
     * @return bankcancel_dichvuResult
     */
    public java.lang.String getBankcancel_dichvuResult() {
        return bankcancel_dichvuResult;
    }


    /**
     * Sets the bankcancel_dichvuResult value for this Bankcancel_dichvuResponse.
     * 
     * @param bankcancel_dichvuResult
     */
    public void setBankcancel_dichvuResult(java.lang.String bankcancel_dichvuResult) {
        this.bankcancel_dichvuResult = bankcancel_dichvuResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankcancel_dichvuResponse)) return false;
        Bankcancel_dichvuResponse other = (Bankcancel_dichvuResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankcancel_dichvuResult==null && other.getBankcancel_dichvuResult()==null) || 
             (this.bankcancel_dichvuResult!=null &&
              this.bankcancel_dichvuResult.equals(other.getBankcancel_dichvuResult())));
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
        if (getBankcancel_dichvuResult() != null) {
            _hashCode += getBankcancel_dichvuResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankcancel_dichvuResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankcancel_dichvuResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankcancel_dichvuResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankcancel_dichvuResult"));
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
