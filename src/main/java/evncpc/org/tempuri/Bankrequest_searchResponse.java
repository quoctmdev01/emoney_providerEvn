/**
 * Bankrequest_searchResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequest_searchResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult bankrequest_searchResult;

    public Bankrequest_searchResponse() {
    }

    public Bankrequest_searchResponse(
           evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult bankrequest_searchResult) {
           this.bankrequest_searchResult = bankrequest_searchResult;
    }


    /**
     * Gets the bankrequest_searchResult value for this Bankrequest_searchResponse.
     * 
     * @return bankrequest_searchResult
     */
    public evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult getBankrequest_searchResult() {
        return bankrequest_searchResult;
    }


    /**
     * Sets the bankrequest_searchResult value for this Bankrequest_searchResponse.
     * 
     * @param bankrequest_searchResult
     */
    public void setBankrequest_searchResult(evncpc.org.tempuri.Bankrequest_searchResponseBankrequest_searchResult bankrequest_searchResult) {
        this.bankrequest_searchResult = bankrequest_searchResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequest_searchResponse)) return false;
        Bankrequest_searchResponse other = (Bankrequest_searchResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequest_searchResult==null && other.getBankrequest_searchResult()==null) || 
             (this.bankrequest_searchResult!=null &&
              this.bankrequest_searchResult.equals(other.getBankrequest_searchResult())));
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
        if (getBankrequest_searchResult() != null) {
            _hashCode += getBankrequest_searchResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequest_searchResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequest_searchResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequest_searchResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequest_searchResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequest_searchResponse>bankrequest_searchResult"));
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
