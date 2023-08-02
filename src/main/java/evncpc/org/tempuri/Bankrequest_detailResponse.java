/**
 * Bankrequest_detailResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequest_detailResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult bankrequest_detailResult;

    public Bankrequest_detailResponse() {
    }

    public Bankrequest_detailResponse(
           evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult bankrequest_detailResult) {
           this.bankrequest_detailResult = bankrequest_detailResult;
    }


    /**
     * Gets the bankrequest_detailResult value for this Bankrequest_detailResponse.
     * 
     * @return bankrequest_detailResult
     */
    public evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult getBankrequest_detailResult() {
        return bankrequest_detailResult;
    }


    /**
     * Sets the bankrequest_detailResult value for this Bankrequest_detailResponse.
     * 
     * @param bankrequest_detailResult
     */
    public void setBankrequest_detailResult(evncpc.org.tempuri.Bankrequest_detailResponseBankrequest_detailResult bankrequest_detailResult) {
        this.bankrequest_detailResult = bankrequest_detailResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequest_detailResponse)) return false;
        Bankrequest_detailResponse other = (Bankrequest_detailResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequest_detailResult==null && other.getBankrequest_detailResult()==null) || 
             (this.bankrequest_detailResult!=null &&
              this.bankrequest_detailResult.equals(other.getBankrequest_detailResult())));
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
        if (getBankrequest_detailResult() != null) {
            _hashCode += getBankrequest_detailResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequest_detailResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequest_detailResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequest_detailResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequest_detailResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequest_detailResponse>bankrequest_detailResult"));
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
