/**
 * BankConfirm.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BankConfirm  implements java.io.Serializable {
    private java.lang.String maKH;

    private java.lang.String maHD;

    private double soTien;

    private java.util.Calendar ngayGio;

    private java.lang.String maGiaoDich;

    private java.lang.String maCN;

    private java.lang.String diemThu;

    private int daInHD;

    private java.lang.String kyHieuSery;

    private int bankID;

    private java.lang.String token;

    public BankConfirm() {
    }

    public BankConfirm(
           java.lang.String maKH,
           java.lang.String maHD,
           double soTien,
           java.util.Calendar ngayGio,
           java.lang.String maGiaoDich,
           java.lang.String maCN,
           java.lang.String diemThu,
           int daInHD,
           java.lang.String kyHieuSery,
           int bankID,
           java.lang.String token) {
           this.maKH = maKH;
           this.maHD = maHD;
           this.soTien = soTien;
           this.ngayGio = ngayGio;
           this.maGiaoDich = maGiaoDich;
           this.maCN = maCN;
           this.diemThu = diemThu;
           this.daInHD = daInHD;
           this.kyHieuSery = kyHieuSery;
           this.bankID = bankID;
           this.token = token;
    }


    /**
     * Gets the maKH value for this BankConfirm.
     * 
     * @return maKH
     */
    public java.lang.String getMaKH() {
        return maKH;
    }


    /**
     * Sets the maKH value for this BankConfirm.
     * 
     * @param maKH
     */
    public void setMaKH(java.lang.String maKH) {
        this.maKH = maKH;
    }


    /**
     * Gets the maHD value for this BankConfirm.
     * 
     * @return maHD
     */
    public java.lang.String getMaHD() {
        return maHD;
    }


    /**
     * Sets the maHD value for this BankConfirm.
     * 
     * @param maHD
     */
    public void setMaHD(java.lang.String maHD) {
        this.maHD = maHD;
    }


    /**
     * Gets the soTien value for this BankConfirm.
     * 
     * @return soTien
     */
    public double getSoTien() {
        return soTien;
    }


    /**
     * Sets the soTien value for this BankConfirm.
     * 
     * @param soTien
     */
    public void setSoTien(double soTien) {
        this.soTien = soTien;
    }


    /**
     * Gets the ngayGio value for this BankConfirm.
     * 
     * @return ngayGio
     */
    public java.util.Calendar getNgayGio() {
        return ngayGio;
    }


    /**
     * Sets the ngayGio value for this BankConfirm.
     * 
     * @param ngayGio
     */
    public void setNgayGio(java.util.Calendar ngayGio) {
        this.ngayGio = ngayGio;
    }


    /**
     * Gets the maGiaoDich value for this BankConfirm.
     * 
     * @return maGiaoDich
     */
    public java.lang.String getMaGiaoDich() {
        return maGiaoDich;
    }


    /**
     * Sets the maGiaoDich value for this BankConfirm.
     * 
     * @param maGiaoDich
     */
    public void setMaGiaoDich(java.lang.String maGiaoDich) {
        this.maGiaoDich = maGiaoDich;
    }


    /**
     * Gets the maCN value for this BankConfirm.
     * 
     * @return maCN
     */
    public java.lang.String getMaCN() {
        return maCN;
    }


    /**
     * Sets the maCN value for this BankConfirm.
     * 
     * @param maCN
     */
    public void setMaCN(java.lang.String maCN) {
        this.maCN = maCN;
    }


    /**
     * Gets the diemThu value for this BankConfirm.
     * 
     * @return diemThu
     */
    public java.lang.String getDiemThu() {
        return diemThu;
    }


    /**
     * Sets the diemThu value for this BankConfirm.
     * 
     * @param diemThu
     */
    public void setDiemThu(java.lang.String diemThu) {
        this.diemThu = diemThu;
    }


    /**
     * Gets the daInHD value for this BankConfirm.
     * 
     * @return daInHD
     */
    public int getDaInHD() {
        return daInHD;
    }


    /**
     * Sets the daInHD value for this BankConfirm.
     * 
     * @param daInHD
     */
    public void setDaInHD(int daInHD) {
        this.daInHD = daInHD;
    }


    /**
     * Gets the kyHieuSery value for this BankConfirm.
     * 
     * @return kyHieuSery
     */
    public java.lang.String getKyHieuSery() {
        return kyHieuSery;
    }


    /**
     * Sets the kyHieuSery value for this BankConfirm.
     * 
     * @param kyHieuSery
     */
    public void setKyHieuSery(java.lang.String kyHieuSery) {
        this.kyHieuSery = kyHieuSery;
    }


    /**
     * Gets the bankID value for this BankConfirm.
     * 
     * @return bankID
     */
    public int getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this BankConfirm.
     * 
     * @param bankID
     */
    public void setBankID(int bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the token value for this BankConfirm.
     * 
     * @return token
     */
    public java.lang.String getToken() {
        return token;
    }


    /**
     * Sets the token value for this BankConfirm.
     * 
     * @param token
     */
    public void setToken(java.lang.String token) {
        this.token = token;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankConfirm)) return false;
        BankConfirm other = (BankConfirm) obj;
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
            ((this.ngayGio==null && other.getNgayGio()==null) || 
             (this.ngayGio!=null &&
              this.ngayGio.equals(other.getNgayGio()))) &&
            ((this.maGiaoDich==null && other.getMaGiaoDich()==null) || 
             (this.maGiaoDich!=null &&
              this.maGiaoDich.equals(other.getMaGiaoDich()))) &&
            ((this.maCN==null && other.getMaCN()==null) || 
             (this.maCN!=null &&
              this.maCN.equals(other.getMaCN()))) &&
            ((this.diemThu==null && other.getDiemThu()==null) || 
             (this.diemThu!=null &&
              this.diemThu.equals(other.getDiemThu()))) &&
            this.daInHD == other.getDaInHD() &&
            ((this.kyHieuSery==null && other.getKyHieuSery()==null) || 
             (this.kyHieuSery!=null &&
              this.kyHieuSery.equals(other.getKyHieuSery()))) &&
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
        if (getNgayGio() != null) {
            _hashCode += getNgayGio().hashCode();
        }
        if (getMaGiaoDich() != null) {
            _hashCode += getMaGiaoDich().hashCode();
        }
        if (getMaCN() != null) {
            _hashCode += getMaCN().hashCode();
        }
        if (getDiemThu() != null) {
            _hashCode += getDiemThu().hashCode();
        }
        _hashCode += getDaInHD();
        if (getKyHieuSery() != null) {
            _hashCode += getKyHieuSery().hashCode();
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
        new org.apache.axis.description.TypeDesc(BankConfirm.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BankConfirm"));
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
        elemField.setFieldName("ngayGio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NgayGio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
        elemField.setFieldName("maCN");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaCN"));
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
        elemField.setFieldName("daInHD");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DaInHD"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("kyHieuSery");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "KyHieuSery"));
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
