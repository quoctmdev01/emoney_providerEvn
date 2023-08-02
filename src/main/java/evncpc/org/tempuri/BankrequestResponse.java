/**
 * BankrequestResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankrequestResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankrequestResponseBankrequestResult bankrequestResult;

    public BankrequestResponse() {
    }

    public BankrequestResponse(
           evncpc.org.tempuri.BankrequestResponseBankrequestResult bankrequestResult) {
           this.bankrequestResult = bankrequestResult;
    }


    /**
     * Gets the bankrequestResult value for this BankrequestResponse.
     * 
     * @return bankrequestResult
     */
    public evncpc.org.tempuri.BankrequestResponseBankrequestResult getBankrequestResult() {
        return bankrequestResult;
    }


    /**
     * Sets the bankrequestResult value for this BankrequestResponse.
     * 
     * @param bankrequestResult
     */
    public void setBankrequestResult(evncpc.org.tempuri.BankrequestResponseBankrequestResult bankrequestResult) {
        this.bankrequestResult = bankrequestResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankrequestResponse)) return false;
        BankrequestResponse other = (BankrequestResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestResult==null && other.getBankrequestResult()==null) || 
             (this.bankrequestResult!=null &&
              this.bankrequestResult.equals(other.getBankrequestResult())));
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
        if (getBankrequestResult() != null) {
            _hashCode += getBankrequestResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankrequestResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestResponse>bankrequestResult"));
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
