/**
 * BankRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankRequest  implements java.io.Serializable {
    private java.lang.String maKH;

    private java.lang.String diemThu;

    private int bankID;

    private java.lang.String token;

    public BankRequest() {
    }

    public BankRequest(
           java.lang.String maKH,
           java.lang.String diemThu,
           int bankID,
           java.lang.String token) {
           this.maKH = maKH;
           this.diemThu = diemThu;
           this.bankID = bankID;
           this.token = token;
    }


    /**
     * Gets the maKH value for this BankRequest.
     * 
     * @return maKH
     */
    public java.lang.String getMaKH() {
        return maKH;
    }


    /**
     * Sets the maKH value for this BankRequest.
     * 
     * @param maKH
     */
    public void setMaKH(java.lang.String maKH) {
        this.maKH = maKH;
    }


    /**
     * Gets the diemThu value for this BankRequest.
     * 
     * @return diemThu
     */
    public java.lang.String getDiemThu() {
        return diemThu;
    }


    /**
     * Sets the diemThu value for this BankRequest.
     * 
     * @param diemThu
     */
    public void setDiemThu(java.lang.String diemThu) {
        this.diemThu = diemThu;
    }


    /**
     * Gets the bankID value for this BankRequest.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankRequest.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the token value for this BankRequest.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankRequest.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankRequest)) return false;
        BankRequest other = (BankRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.maKH==null && other.getMaKH()==null) || 
             (this.maKH!=null &&
              this.maKH.equals(other.getMaKH()))) &&
            ((this.diemThu==null && other.getDiemThu()==null) || 
             (this.diemThu!=null &&
              this.diemThu.equals(other.getDiemThu()))) &&
            this.bankID == other.getBankID() &&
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
        if (getMaKH() != null) {
            _hashCode += getMaKH().hashCode();
        }
        if (getDiemThu() != null) {
            _hashCode += getDiemThu().hashCode();
        }
        _hashCode += getBankID();
        if (getToken() != null) {
            _hashCode += getToken().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maKH");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaKH"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("diemThu");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DiemThu"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
