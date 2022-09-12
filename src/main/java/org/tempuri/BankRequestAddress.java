/**
 * BankRequestAddress.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankRequestAddress  implements java.io.Serializable {
    private int bankID;

    private java.lang.String tenKH;

    private java.lang.String diaChi;

    private java.lang.String maDL;

    private java.lang.String token;

    public BankRequestAddress() {
    }

    public BankRequestAddress(
           int bankID,
           java.lang.String tenKH,
           java.lang.String diaChi,
           java.lang.String maDL,
           java.lang.String token) {
           this.bankID = bankID;
           this.tenKH = tenKH;
           this.diaChi = diaChi;
           this.maDL = maDL;
           this.token = token;
    }


    /**
     * Gets the bankID value for this BankRequestAddress.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankRequestAddress.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the tenKH value for this BankRequestAddress.
     * 
     * @return tenKH
     */
    public java.lang.String getTenKH() {
        return tenKH;
    }


    /**
     * Sets the tenKH value for this BankRequestAddress.
     * 
     * @param tenKH
     */
    public void setTenKH(java.lang.String tenKH) {
        this.tenKH = tenKH;
    }


    /**
     * Gets the diaChi value for this BankRequestAddress.
     * 
     * @return diaChi
     */
    public java.lang.String getDiaChi() {
        return diaChi;
    }


    /**
     * Sets the diaChi value for this BankRequestAddress.
     * 
     * @param diaChi
     */
    public void setDiaChi(java.lang.String diaChi) {
        this.diaChi = diaChi;
    }


    /**
     * Gets the maDL value for this BankRequestAddress.
     * 
     * @return maDL
     */
    public java.lang.String getMaDL() {
        return maDL;
    }


    /**
     * Sets the maDL value for this BankRequestAddress.
     * 
     * @param maDL
     */
    public void setMaDL(java.lang.String maDL) {
        this.maDL = maDL;
    }


    /**
     * Gets the token value for this BankRequestAddress.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankRequestAddress.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankRequestAddress)) return false;
        BankRequestAddress other = (BankRequestAddress) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.bankID == other.getBankID() &&
            ((this.tenKH==null && other.getTenKH()==null) || 
             (this.tenKH!=null &&
              this.tenKH.equals(other.getTenKH()))) &&
            ((this.diaChi==null && other.getDiaChi()==null) || 
             (this.diaChi!=null &&
              this.diaChi.equals(other.getDiaChi()))) &&
            ((this.maDL==null && other.getMaDL()==null) || 
             (this.maDL!=null &&
              this.maDL.equals(other.getMaDL()))) &&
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
        if (getTenKH() != null) {
            _hashCode += getTenKH().hashCode();
        }
        if (getDiaChi() != null) {
            _hashCode += getDiaChi().hashCode();
        }
        if (getMaDL() != null) {
            _hashCode += getMaDL().hashCode();
        }
        if (getToken() != null) {
            _hashCode += getToken().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankRequestAddress.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankRequestAddress"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tenKH");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TenKH"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("diaChi");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DiaChi"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maDL");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaDL"));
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
