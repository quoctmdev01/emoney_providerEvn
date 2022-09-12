/**
 * BankRequestDuration.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankRequestDuration  implements java.io.Serializable {
    private int bankID;

    private java.util.Calendar tuThoiDiem;

    private java.util.Calendar denThoiDiem;

    private java.lang.String token;

    public BankRequestDuration() {
    }

    public BankRequestDuration(
           int bankID,
           java.util.Calendar tuThoiDiem,
           java.util.Calendar denThoiDiem,
           java.lang.String token) {
           this.bankID = bankID;
           this.tuThoiDiem = tuThoiDiem;
           this.denThoiDiem = denThoiDiem;
           this.token = token;
    }


    /**
     * Gets the bankID value for this BankRequestDuration.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankRequestDuration.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the tuThoiDiem value for this BankRequestDuration.
     * 
     * @return tuThoiDiem
     */
    public java.util.Calendar getTuThoiDiem() {
        return tuThoiDiem;
    }


    /**
     * Sets the tuThoiDiem value for this BankRequestDuration.
     * 
     * @param tuThoiDiem
     */
    public void setTuThoiDiem(java.util.Calendar tuThoiDiem) {
        this.tuThoiDiem = tuThoiDiem;
    }


    /**
     * Gets the denThoiDiem value for this BankRequestDuration.
     * 
     * @return denThoiDiem
     */
    public java.util.Calendar getDenThoiDiem() {
        return denThoiDiem;
    }


    /**
     * Sets the denThoiDiem value for this BankRequestDuration.
     * 
     * @param denThoiDiem
     */
    public void setDenThoiDiem(java.util.Calendar denThoiDiem) {
        this.denThoiDiem = denThoiDiem;
    }


    /**
     * Gets the token value for this BankRequestDuration.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankRequestDuration.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankRequestDuration)) return false;
        BankRequestDuration other = (BankRequestDuration) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.bankID == other.getBankID() &&
            ((this.tuThoiDiem==null && other.getTuThoiDiem()==null) || 
             (this.tuThoiDiem!=null &&
              this.tuThoiDiem.equals(other.getTuThoiDiem()))) &&
            ((this.denThoiDiem==null && other.getDenThoiDiem()==null) || 
             (this.denThoiDiem!=null &&
              this.denThoiDiem.equals(other.getDenThoiDiem()))) &&
            ((this.token==null && other.getToken()==null) || 
             (this.token!=null &&
              this.token.equals(other.getToken())));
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
        _hashCode += getBankID();
        if (getTuThoiDiem() != null) {
            _hashCode += getTuThoiDiem().hashCode();
        }
        if (getDenThoiDiem() != null) {
            _hashCode += getDenThoiDiem().hashCode();
        }
        if (getToken() != null) {
            _hashCode += getToken().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankRequestDuration.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankRequestDuration"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tuThoiDiem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TuThoiDiem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("denThoiDiem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DenThoiDiem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("token");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Token"));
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
