/**
 * BankrequestcustomResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankrequestcustomResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult bankrequestcustomResult;

    public BankrequestcustomResponse() {
    }

    public BankrequestcustomResponse(
           evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult bankrequestcustomResult) {
           this.bankrequestcustomResult = bankrequestcustomResult;
    }


    /**
     * Gets the bankrequestcustomResult value for this BankrequestcustomResponse.
     * 
     * @return bankrequestcustomResult
     */
    public evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult getBankrequestcustomResult() {
        return bankrequestcustomResult;
    }


    /**
     * Sets the bankrequestcustomResult value for this BankrequestcustomResponse.
     * 
     * @param bankrequestcustomResult
     */
    public void setBankrequestcustomResult(evncpc.org.tempuri.BankrequestcustomResponseBankrequestcustomResult bankrequestcustomResult) {
        this.bankrequestcustomResult = bankrequestcustomResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankrequestcustomResponse)) return false;
        BankrequestcustomResponse other = (BankrequestcustomResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestcustomResult==null && other.getBankrequestcustomResult()==null) || 
             (this.bankrequestcustomResult!=null &&
              this.bankrequestcustomResult.equals(other.getBankrequestcustomResult())));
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
        if (getBankrequestcustomResult() != null) {
            _hashCode += getBankrequestcustomResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankrequestcustomResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestcustomResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestcustomResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestcustomResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestcustomResponse>bankrequestcustomResult"));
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
