/**
 * BankCheckConfirm.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankCheckConfirm  implements java.io.Serializable {
    private int bankID;

    private java.lang.String maKH;

    private java.lang.String maGiaoDich;

    private java.lang.String token;

    public BankCheckConfirm() {
    }

    public BankCheckConfirm(
           int bankID,
           java.lang.String maKH,
           java.lang.String maGiaoDich,
           java.lang.String token) {
           this.bankID = bankID;
           this.maKH = maKH;
           this.maGiaoDich = maGiaoDich;
           this.token = token;
    }


    /**
     * Gets the bankID value for this BankCheckConfirm.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankCheckConfirm.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the maKH value for this BankCheckConfirm.
     * 
     * @return maKH
     */
    public java.lang.String getMaKH() {
        return maKH;
    }


    /**
     * Sets the maKH value for this BankCheckConfirm.
     * 
     * @param maKH
     */
    public void setMaKH(java.lang.String maKH) {
        this.maKH = maKH;
    }


    /**
     * Gets the maGiaoDich value for this BankCheckConfirm.
     * 
     * @return maGiaoDich
     */
    public java.lang.String getMaGiaoDich() {
        return maGiaoDich;
    }


    /**
     * Sets the maGiaoDich value for this BankCheckConfirm.
     * 
     * @param maGiaoDich
     */
    public void setMaGiaoDich(java.lang.String maGiaoDich) {
        this.maGiaoDich = maGiaoDich;
    }


    /**
     * Gets the token value for this BankCheckConfirm.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankCheckConfirm.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankCheckConfirm)) return false;
        BankCheckConfirm other = (BankCheckConfirm) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.bankID == other.getBankID() &&
            ((this.maKH==null && other.getMaKH()==null) || 
             (this.maKH!=null &&
              this.maKH.equals(other.getMaKH()))) &&
            ((this.maGiaoDich==null && other.getMaGiaoDich()==null) || 
             (this.maGiaoDich!=null &&
              this.maGiaoDich.equals(other.getMaGiaoDich()))) &&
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
        if (getMaKH() != null) {
            _hashCode += getMaKH().hashCode();
        }
        if (getMaGiaoDich() != null) {
            _hashCode += getMaGiaoDich().hashCode();
        }
        if (getToken() != null) {
            _hashCode += getToken().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankCheckConfirm.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankCheckConfirm"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maKH");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaKH"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maGiaoDich");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaGiaoDich"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
