/**
 * BankCancel.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankCancel  implements java.io.Serializable {
    private java.lang.String maKH;

    private java.lang.String maHD;

    private double soTien;

    private java.lang.String maGiaoDich;

    private int bankID;

    private java.lang.String token;

    public BankCancel() {
    }

    public BankCancel(
           java.lang.String maKH,
           java.lang.String maHD,
           double soTien,
           java.lang.String maGiaoDich,
           int bankID,
           java.lang.String token) {
           this.maKH = maKH;
           this.maHD = maHD;
           this.soTien = soTien;
           this.maGiaoDich = maGiaoDich;
           this.bankID = bankID;
           this.token = token;
    }


    /**
     * Gets the maKH value for this BankCancel.
     * 
     * @return maKH
     */
    public java.lang.String getMaKH() {
        return maKH;
    }


    /**
     * Sets the maKH value for this BankCancel.
     * 
     * @param maKH
     */
    public void setMaKH(java.lang.String maKH) {
        this.maKH = maKH;
    }


    /**
     * Gets the maHD value for this BankCancel.
     * 
     * @return maHD
     */
    public java.lang.String getMaHD() {
        return maHD;
    }


    /**
     * Sets the maHD value for this BankCancel.
     * 
     * @param maHD
     */
    public void setMaHD(java.lang.String maHD) {
        this.maHD = maHD;
    }


    /**
     * Gets the soTien value for this BankCancel.
     * 
     * @return soTien
     */
    public double getSoTien() {
        return soTien;
    }


    /**
     * Sets the soTien value for this BankCancel.
     * 
     * @param soTien
     */
    public void setSoTien(double soTien) {
        this.soTien = soTien;
    }


    /**
     * Gets the maGiaoDich value for this BankCancel.
     * 
     * @return maGiaoDich
     */
    public java.lang.String getMaGiaoDich() {
        return maGiaoDich;
    }


    /**
     * Sets the maGiaoDich value for this BankCancel.
     * 
     * @param maGiaoDich
     */
    public void setMaGiaoDich(java.lang.String maGiaoDich) {
        this.maGiaoDich = maGiaoDich;
    }


    /**
     * Gets the bankID value for this BankCancel.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankCancel.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the token value for this BankCancel.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankCancel.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankCancel)) return false;
        BankCancel other = (BankCancel) obj;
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
            ((this.maHD==null && other.getMaHD()==null) || 
             (this.maHD!=null &&
              this.maHD.equals(other.getMaHD()))) &&
            this.soTien == other.getSoTien() &&
            ((this.maGiaoDich==null && other.getMaGiaoDich()==null) || 
             (this.maGiaoDich!=null &&
              this.maGiaoDich.equals(other.getMaGiaoDich()))) &&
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
        if (getMaHD() != null) {
            _hashCode += getMaHD().hashCode();
        }
        _hashCode += new Double(getSoTien()).hashCode();
        if (getMaGiaoDich() != null) {
            _hashCode += getMaGiaoDich().hashCode();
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
        new org.apache.axis.description.TypeDesc(BankCancel.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankCancel"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maKH");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaKH"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maHD");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaHD"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("soTien");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SoTien"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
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
