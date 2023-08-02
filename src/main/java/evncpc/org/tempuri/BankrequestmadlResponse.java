/**
 * BankrequestmadlResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankrequestmadlResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult bankrequestmadlResult;

    public BankrequestmadlResponse() {
    }

    public BankrequestmadlResponse(
           evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult bankrequestmadlResult) {
           this.bankrequestmadlResult = bankrequestmadlResult;
    }


    /**
     * Gets the bankrequestmadlResult value for this BankrequestmadlResponse.
     * 
     * @return bankrequestmadlResult
     */
    public evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult getBankrequestmadlResult() {
        return bankrequestmadlResult;
    }


    /**
     * Sets the bankrequestmadlResult value for this BankrequestmadlResponse.
     * 
     * @param bankrequestmadlResult
     */
    public void setBankrequestmadlResult(evncpc.org.tempuri.BankrequestmadlResponseBankrequestmadlResult bankrequestmadlResult) {
        this.bankrequestmadlResult = bankrequestmadlResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankrequestmadlResponse)) return false;
        BankrequestmadlResponse other = (BankrequestmadlResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestmadlResult==null && other.getBankrequestmadlResult()==null) || 
             (this.bankrequestmadlResult!=null &&
              this.bankrequestmadlResult.equals(other.getBankrequestmadlResult())));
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
        if (getBankrequestmadlResult() != null) {
            _hashCode += getBankrequestmadlResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankrequestmadlResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestmadlResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestmadlResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestmadlResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestmadlResponse>bankrequestmadlResult"));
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
