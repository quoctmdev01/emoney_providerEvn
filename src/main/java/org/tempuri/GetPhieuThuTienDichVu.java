/**
 * GetPhieuThuTienDichVu.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetPhieuThuTienDichVu  implements java.io.Serializable {
    private java.lang.String bankID;

    private java.lang.String transactionCode;

    private java.lang.String loaiHDon;

    private java.lang.Integer loaiPSinh;

    private java.lang.Integer hoaDonID;

    private java.lang.Long soTien;

    public GetPhieuThuTienDichVu() {
    }

    public GetPhieuThuTienDichVu(
           java.lang.String bankID,
           java.lang.String transactionCode,
           java.lang.String loaiHDon,
           java.lang.Integer loaiPSinh,
           java.lang.Integer hoaDonID,
           java.lang.Long soTien) {
           this.bankID = bankID;
           this.transactionCode = transactionCode;
           this.loaiHDon = loaiHDon;
           this.loaiPSinh = loaiPSinh;
           this.hoaDonID = hoaDonID;
           this.soTien = soTien;
    }


    /**
     * Gets the bankID value for this GetPhieuThuTienDichVu.
     * 
     * @return bankID
     */
    public java.lang.String getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this GetPhieuThuTienDichVu.
     * 
     * @param bankID
     */
    public void setBankID(java.lang.String bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the transactionCode value for this GetPhieuThuTienDichVu.
     * 
     * @return transactionCode
     */
    public java.lang.String getTransactionCode() {
        return transactionCode;
    }


    /**
     * Sets the transactionCode value for this GetPhieuThuTienDichVu.
     * 
     * @param transactionCode
     */
    public void setTransactionCode(java.lang.String transactionCode) {
        this.transactionCode = transactionCode;
    }


    /**
     * Gets the loaiHDon value for this GetPhieuThuTienDichVu.
     * 
     * @return loaiHDon
     */
    public java.lang.String getLoaiHDon() {
        return loaiHDon;
    }


    /**
     * Sets the loaiHDon value for this GetPhieuThuTienDichVu.
     * 
     * @param loaiHDon
     */
    public void setLoaiHDon(java.lang.String loaiHDon) {
        this.loaiHDon = loaiHDon;
    }


    /**
     * Gets the loaiPSinh value for this GetPhieuThuTienDichVu.
     * 
     * @return loaiPSinh
     */
    public java.lang.Integer getLoaiPSinh() {
        return loaiPSinh;
    }


    /**
     * Sets the loaiPSinh value for this GetPhieuThuTienDichVu.
     * 
     * @param loaiPSinh
     */
    public void setLoaiPSinh(java.lang.Integer loaiPSinh) {
        this.loaiPSinh = loaiPSinh;
    }


    /**
     * Gets the hoaDonID value for this GetPhieuThuTienDichVu.
     * 
     * @return hoaDonID
     */
    public java.lang.Integer getHoaDonID() {
        return hoaDonID;
    }


    /**
     * Sets the hoaDonID value for this GetPhieuThuTienDichVu.
     * 
     * @param hoaDonID
     */
    public void setHoaDonID(java.lang.Integer hoaDonID) {
        this.hoaDonID = hoaDonID;
    }


    /**
     * Gets the soTien value for this GetPhieuThuTienDichVu.
     * 
     * @return soTien
     */
    public java.lang.Long getSoTien() {
        return soTien;
    }


    /**
     * Sets the soTien value for this GetPhieuThuTienDichVu.
     * 
     * @param soTien
     */
    public void setSoTien(java.lang.Long soTien) {
        this.soTien = soTien;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetPhieuThuTienDichVu)) return false;
        GetPhieuThuTienDichVu other = (GetPhieuThuTienDichVu) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankID==null && other.getBankID()==null) || 
             (this.bankID!=null &&
              this.bankID.equals(other.getBankID()))) &&
            ((this.transactionCode==null && other.getTransactionCode()==null) || 
             (this.transactionCode!=null &&
              this.transactionCode.equals(other.getTransactionCode()))) &&
            ((this.loaiHDon==null && other.getLoaiHDon()==null) || 
             (this.loaiHDon!=null &&
              this.loaiHDon.equals(other.getLoaiHDon()))) &&
            ((this.loaiPSinh==null && other.getLoaiPSinh()==null) || 
             (this.loaiPSinh!=null &&
              this.loaiPSinh.equals(other.getLoaiPSinh()))) &&
            ((this.hoaDonID==null && other.getHoaDonID()==null) || 
             (this.hoaDonID!=null &&
              this.hoaDonID.equals(other.getHoaDonID()))) &&
            ((this.soTien==null && other.getSoTien()==null) || 
             (this.soTien!=null &&
              this.soTien.equals(other.getSoTien())));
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
        if (getBankID() != null) {
            _hashCode += getBankID().hashCode();
        }
        if (getTransactionCode() != null) {
            _hashCode += getTransactionCode().hashCode();
        }
        if (getLoaiHDon() != null) {
            _hashCode += getLoaiHDon().hashCode();
        }
        if (getLoaiPSinh() != null) {
            _hashCode += getLoaiPSinh().hashCode();
        }
        if (getHoaDonID() != null) {
            _hashCode += getHoaDonID().hashCode();
        }
        if (getSoTien() != null) {
            _hashCode += getSoTien().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetPhieuThuTienDichVu.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetPhieuThuTienDichVu"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TransactionCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("loaiHDon");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "LoaiHDon"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("loaiPSinh");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "LoaiPSinh"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hoaDonID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "HoaDonID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("soTien");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SoTien"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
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
