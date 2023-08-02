/**
 * BankcancelResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankcancelResponse  implements java.io.Serializable {
    private java.lang.Object bankcancelResult;

    public BankcancelResponse() {
    }

    public BankcancelResponse(
           java.lang.Object bankcancelResult) {
           this.bankcancelResult = bankcancelResult;
    }


    /**
     * Gets the bankcancelResult value for this BankcancelResponse.
     * 
     * @return bankcancelResult
     */
    public java.lang.Object getBankcancelResult() {
        return bankcancelResult;
    }


    /**
     * Sets the bankcancelResult value for this BankcancelResponse.
     * 
     * @param bankcancelResult
     */
    public void setBankcancelResult(java.lang.Object bankcancelResult) {
        this.bankcancelResult = bankcancelResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankcancelResponse)) return false;
        BankcancelResponse other = (BankcancelResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankcancelResult==null && other.getBankcancelResult()==null) || 
             (this.bankcancelResult!=null &&
              this.bankcancelResult.equals(other.getBankcancelResult())));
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
        if (getBankcancelResult() != null) {
            _hashCode += getBankcancelResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankcancelResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankcancelResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankcancelResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankcancelResult"));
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
