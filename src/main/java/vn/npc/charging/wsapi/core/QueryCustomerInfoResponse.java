/**
 * QueryCustomerInfoResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class QueryCustomerInfoResponse  implements java.io.Serializable {
    private java.lang.String queryCustomerInfoReturn;

    public QueryCustomerInfoResponse() {
    }

    public QueryCustomerInfoResponse(
           java.lang.String queryCustomerInfoReturn) {
           this.queryCustomerInfoReturn = queryCustomerInfoReturn;
    }


    /**
     * Gets the queryCustomerInfoReturn value for this QueryCustomerInfoResponse.
     * 
     * @return queryCustomerInfoReturn
     */
    public java.lang.String getQueryCustomerInfoReturn() {
        return queryCustomerInfoReturn;
    }


    /**
     * Sets the queryCustomerInfoReturn value for this QueryCustomerInfoResponse.
     * 
     * @param queryCustomerInfoReturn
     */
    public void setQueryCustomerInfoReturn(java.lang.String queryCustomerInfoReturn) {
        this.queryCustomerInfoReturn = queryCustomerInfoReturn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QueryCustomerInfoResponse)) return false;
        QueryCustomerInfoResponse other = (QueryCustomerInfoResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.queryCustomerInfoReturn==null && other.getQueryCustomerInfoReturn()==null) || 
             (this.queryCustomerInfoReturn!=null &&
              this.queryCustomerInfoReturn.equals(other.getQueryCustomerInfoReturn())));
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
        if (getQueryCustomerInfoReturn() != null) {
            _hashCode += getQueryCustomerInfoReturn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QueryCustomerInfoResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("queryCustomerInfoReturn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoReturn"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
