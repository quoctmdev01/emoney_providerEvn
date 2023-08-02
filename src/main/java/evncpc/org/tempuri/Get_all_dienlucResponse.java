/**
 * Get_all_dienlucResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Get_all_dienlucResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult get_all_dienlucResult;

    public Get_all_dienlucResponse() {
    }

    public Get_all_dienlucResponse(
           evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult get_all_dienlucResult) {
           this.get_all_dienlucResult = get_all_dienlucResult;
    }


    /**
     * Gets the get_all_dienlucResult value for this Get_all_dienlucResponse.
     * 
     * @return get_all_dienlucResult
     */
    public evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult getGet_all_dienlucResult() {
        return get_all_dienlucResult;
    }


    /**
     * Sets the get_all_dienlucResult value for this Get_all_dienlucResponse.
     * 
     * @param get_all_dienlucResult
     */
    public void setGet_all_dienlucResult(evncpc.org.tempuri.Get_all_dienlucResponseGet_all_dienlucResult get_all_dienlucResult) {
        this.get_all_dienlucResult = get_all_dienlucResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Get_all_dienlucResponse)) return false;
        Get_all_dienlucResponse other = (Get_all_dienlucResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.get_all_dienlucResult==null && other.getGet_all_dienlucResult()==null) || 
             (this.get_all_dienlucResult!=null &&
              this.get_all_dienlucResult.equals(other.getGet_all_dienlucResult())));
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
        if (getGet_all_dienlucResult() != null) {
            _hashCode += getGet_all_dienlucResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Get_all_dienlucResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">get_all_dienlucResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("get_all_dienlucResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "get_all_dienlucResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>get_all_dienlucResponse>get_all_dienlucResult"));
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
