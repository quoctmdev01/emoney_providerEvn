/**
 * BankrequestdurationResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankrequestdurationResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult bankrequestdurationResult;

    public BankrequestdurationResponse() {
    }

    public BankrequestdurationResponse(
           evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult bankrequestdurationResult) {
           this.bankrequestdurationResult = bankrequestdurationResult;
    }


    /**
     * Gets the bankrequestdurationResult value for this BankrequestdurationResponse.
     * 
     * @return bankrequestdurationResult
     */
    public evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult getBankrequestdurationResult() {
        return bankrequestdurationResult;
    }


    /**
     * Sets the bankrequestdurationResult value for this BankrequestdurationResponse.
     * 
     * @param bankrequestdurationResult
     */
    public void setBankrequestdurationResult(evncpc.org.tempuri.BankrequestdurationResponseBankrequestdurationResult bankrequestdurationResult) {
        this.bankrequestdurationResult = bankrequestdurationResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankrequestdurationResponse)) return false;
        BankrequestdurationResponse other = (BankrequestdurationResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestdurationResult==null && other.getBankrequestdurationResult()==null) || 
             (this.bankrequestdurationResult!=null &&
              this.bankrequestdurationResult.equals(other.getBankrequestdurationResult())));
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
        if (getBankrequestdurationResult() != null) {
            _hashCode += getBankrequestdurationResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankrequestdurationResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestdurationResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestdurationResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestdurationResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestdurationResponse>bankrequestdurationResult"));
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
