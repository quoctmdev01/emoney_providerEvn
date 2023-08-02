/**
 * Bankrequestaddress_moiResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequestaddress_moiResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult bankrequestaddress_moiResult;

    public Bankrequestaddress_moiResponse() {
    }

    public Bankrequestaddress_moiResponse(
           evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult bankrequestaddress_moiResult) {
           this.bankrequestaddress_moiResult = bankrequestaddress_moiResult;
    }


    /**
     * Gets the bankrequestaddress_moiResult value for this Bankrequestaddress_moiResponse.
     * 
     * @return bankrequestaddress_moiResult
     */
    public evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult getBankrequestaddress_moiResult() {
        return bankrequestaddress_moiResult;
    }


    /**
     * Sets the bankrequestaddress_moiResult value for this Bankrequestaddress_moiResponse.
     * 
     * @param bankrequestaddress_moiResult
     */
    public void setBankrequestaddress_moiResult(evncpc.org.tempuri.Bankrequestaddress_moiResponseBankrequestaddress_moiResult bankrequestaddress_moiResult) {
        this.bankrequestaddress_moiResult = bankrequestaddress_moiResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequestaddress_moiResponse)) return false;
        Bankrequestaddress_moiResponse other = (Bankrequestaddress_moiResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankrequestaddress_moiResult==null && other.getBankrequestaddress_moiResult()==null) || 
             (this.bankrequestaddress_moiResult!=null &&
              this.bankrequestaddress_moiResult.equals(other.getBankrequestaddress_moiResult())));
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
        if (getBankrequestaddress_moiResult() != null) {
            _hashCode += getBankrequestaddress_moiResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequestaddress_moiResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestaddress_moiResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankrequestaddress_moiResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankrequestaddress_moiResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankrequestaddress_moiResponse>bankrequestaddress_moiResult"));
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
