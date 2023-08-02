/**
 * Bankconfirm_dichvuResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankconfirm_dichvuResponse  implements java.io.Serializable {
    private java.lang.Object bankconfirm_dichvuResult;

    public Bankconfirm_dichvuResponse() {
    }

    public Bankconfirm_dichvuResponse(
           java.lang.Object bankconfirm_dichvuResult) {
           this.bankconfirm_dichvuResult = bankconfirm_dichvuResult;
    }


    /**
     * Gets the bankconfirm_dichvuResult value for this Bankconfirm_dichvuResponse.
     * 
     * @return bankconfirm_dichvuResult
     */
    public java.lang.Object getBankconfirm_dichvuResult() {
        return bankconfirm_dichvuResult;
    }


    /**
     * Sets the bankconfirm_dichvuResult value for this Bankconfirm_dichvuResponse.
     * 
     * @param bankconfirm_dichvuResult
     */
    public void setBankconfirm_dichvuResult(java.lang.Object bankconfirm_dichvuResult) {
        this.bankconfirm_dichvuResult = bankconfirm_dichvuResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankconfirm_dichvuResponse)) return false;
        Bankconfirm_dichvuResponse other = (Bankconfirm_dichvuResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankconfirm_dichvuResult==null && other.getBankconfirm_dichvuResult()==null) || 
             (this.bankconfirm_dichvuResult!=null &&
              this.bankconfirm_dichvuResult.equals(other.getBankconfirm_dichvuResult())));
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
        if (getBankconfirm_dichvuResult() != null) {
            _hashCode += getBankconfirm_dichvuResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankconfirm_dichvuResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankconfirm_dichvuResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankconfirm_dichvuResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankconfirm_dichvuResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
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
