/**
 * TransConfirmExternalResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class TransConfirmExternalResponse  implements java.io.Serializable {
    private java.lang.String transConfirmExternalReturn;

    public TransConfirmExternalResponse() {
    }

    public TransConfirmExternalResponse(
           java.lang.String transConfirmExternalReturn) {
           this.transConfirmExternalReturn = transConfirmExternalReturn;
    }


    /**
     * Gets the transConfirmExternalReturn value for this TransConfirmExternalResponse.
     * 
     * @return transConfirmExternalReturn
     */
    public java.lang.String getTransConfirmExternalReturn() {
        return transConfirmExternalReturn;
    }


    /**
     * Sets the transConfirmExternalReturn value for this TransConfirmExternalResponse.
     * 
     * @param transConfirmExternalReturn
     */
    public void setTransConfirmExternalReturn(java.lang.String transConfirmExternalReturn) {
        this.transConfirmExternalReturn = transConfirmExternalReturn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TransConfirmExternalResponse)) return false;
        TransConfirmExternalResponse other = (TransConfirmExternalResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transConfirmExternalReturn==null && other.getTransConfirmExternalReturn()==null) || 
             (this.transConfirmExternalReturn!=null &&
              this.transConfirmExternalReturn.equals(other.getTransConfirmExternalReturn())));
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
        if (getTransConfirmExternalReturn() != null) {
            _hashCode += getTransConfirmExternalReturn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TransConfirmExternalResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transConfirmExternalReturn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalReturn"));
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
