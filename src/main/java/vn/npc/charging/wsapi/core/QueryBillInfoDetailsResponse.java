/**
 * QueryBillInfoDetailsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class QueryBillInfoDetailsResponse  implements java.io.Serializable {
    private java.lang.String queryBillInfoDetailsReturn;

    public QueryBillInfoDetailsResponse() {
    }

    public QueryBillInfoDetailsResponse(
           java.lang.String queryBillInfoDetailsReturn) {
           this.queryBillInfoDetailsReturn = queryBillInfoDetailsReturn;
    }


    /**
     * Gets the queryBillInfoDetailsReturn value for this QueryBillInfoDetailsResponse.
     * 
     * @return queryBillInfoDetailsReturn
     */
    public java.lang.String getQueryBillInfoDetailsReturn() {
        return queryBillInfoDetailsReturn;
    }


    /**
     * Sets the queryBillInfoDetailsReturn value for this QueryBillInfoDetailsResponse.
     * 
     * @param queryBillInfoDetailsReturn
     */
    public void setQueryBillInfoDetailsReturn(java.lang.String queryBillInfoDetailsReturn) {
        this.queryBillInfoDetailsReturn = queryBillInfoDetailsReturn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QueryBillInfoDetailsResponse)) return false;
        QueryBillInfoDetailsResponse other = (QueryBillInfoDetailsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.queryBillInfoDetailsReturn==null && other.getQueryBillInfoDetailsReturn()==null) || 
             (this.queryBillInfoDetailsReturn!=null &&
              this.queryBillInfoDetailsReturn.equals(other.getQueryBillInfoDetailsReturn())));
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
        if (getQueryBillInfoDetailsReturn() != null) {
            _hashCode += getQueryBillInfoDetailsReturn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QueryBillInfoDetailsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("queryBillInfoDetailsReturn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsReturn"));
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
