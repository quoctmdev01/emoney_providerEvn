/**
 * BankrequestaddressResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankrequestaddressResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult bankrequestaddressResult;

    public BankrequestaddressResponse() {
    }

    public BankrequestaddressResponse(
           evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult bankrequestaddressResult) {
           this.bankrequestaddressResult = bankrequestaddressResult;
    }


    /**
     * Gets the bankrequestaddressResult value for this BankrequestaddressResponse.
     * 
     * @return bankrequestaddressResult
     */
    public evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult getBankrequestaddressResult() {
        return bankrequestaddressResult;
    }


    /**
     * Sets the bankrequestaddressResult value for this BankrequestaddressResponse.
     * 
     * @param bankrequestaddressResult
     */
    public void setBankrequestaddressResult(evncpc.org.tempuri.BankrequestaddressResponseBankrequestaddressResult bankrequestaddressResult) {
        this.bankrequestaddressResult = bankrequestaddressResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankrequestaddressResponse)) return false;
        BankrequestaddressResponse other = (BankrequestaddressResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestaddressResult==null && other.getBankrequestaddressResult()==null) || 
             (this.bankrequestaddressResult!=null &&
              this.bankrequestaddressResult.equals(other.getBankrequestaddressResult())));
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
        if (getBankrequestaddressResult() != null) {
            _hashCode += getBankrequestaddressResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankrequestaddressResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestaddressResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestaddressResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestaddressResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestaddressResponse>bankrequestaddressResult"));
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
