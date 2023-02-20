/**
 * IndexInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.PaymentGatewayEVNSPC;

public class IndexInfo  implements java.io.Serializable {
    private java.lang.String BCS;

    private java.lang.Integer CSoCu;

    private java.lang.Integer CSoMoi;

    private java.lang.Integer HSN;

    private java.util.Calendar ngayCKy;

    private java.util.Calendar ngayDKy;

    private java.lang.Integer sanLuong;

    public IndexInfo() {
    }

    public IndexInfo(
           java.lang.String BCS,
           java.lang.Integer CSoCu,
           java.lang.Integer CSoMoi,
           java.lang.Integer HSN,
           java.util.Calendar ngayCKy,
           java.util.Calendar ngayDKy,
           java.lang.Integer sanLuong) {
           this.BCS = BCS;
           this.CSoCu = CSoCu;
           this.CSoMoi = CSoMoi;
           this.HSN = HSN;
           this.ngayCKy = ngayCKy;
           this.ngayDKy = ngayDKy;
           this.sanLuong = sanLuong;
    }


    /**
     * Gets the BCS value for this IndexInfo.
     * 
     * @return BCS
     */
    public java.lang.String getBCS() {
        return BCS;
    }


    /**
     * Sets the BCS value for this IndexInfo.
     * 
     * @param BCS
     */
    public void setBCS(java.lang.String BCS) {
        this.BCS = BCS;
    }


    /**
     * Gets the CSoCu value for this IndexInfo.
     * 
     * @return CSoCu
     */
    public java.lang.Integer getCSoCu() {
        return CSoCu;
    }


    /**
     * Sets the CSoCu value for this IndexInfo.
     * 
     * @param CSoCu
     */
    public void setCSoCu(java.lang.Integer CSoCu) {
        this.CSoCu = CSoCu;
    }


    /**
     * Gets the CSoMoi value for this IndexInfo.
     * 
     * @return CSoMoi
     */
    public java.lang.Integer getCSoMoi() {
        return CSoMoi;
    }


    /**
     * Sets the CSoMoi value for this IndexInfo.
     * 
     * @param CSoMoi
     */
    public void setCSoMoi(java.lang.Integer CSoMoi) {
        this.CSoMoi = CSoMoi;
    }


    /**
     * Gets the HSN value for this IndexInfo.
     * 
     * @return HSN
     */
    public java.lang.Integer getHSN() {
        return HSN;
    }


    /**
     * Sets the HSN value for this IndexInfo.
     * 
     * @param HSN
     */
    public void setHSN(java.lang.Integer HSN) {
        this.HSN = HSN;
    }


    /**
     * Gets the ngayCKy value for this IndexInfo.
     * 
     * @return ngayCKy
     */
    public java.util.Calendar getNgayCKy() {
        return ngayCKy;
    }


    /**
     * Sets the ngayCKy value for this IndexInfo.
     * 
     * @param ngayCKy
     */
    public void setNgayCKy(java.util.Calendar ngayCKy) {
        this.ngayCKy = ngayCKy;
    }


    /**
     * Gets the ngayDKy value for this IndexInfo.
     * 
     * @return ngayDKy
     */
    public java.util.Calendar getNgayDKy() {
        return ngayDKy;
    }


    /**
     * Sets the ngayDKy value for this IndexInfo.
     * 
     * @param ngayDKy
     */
    public void setNgayDKy(java.util.Calendar ngayDKy) {
        this.ngayDKy = ngayDKy;
    }


    /**
     * Gets the sanLuong value for this IndexInfo.
     * 
     * @return sanLuong
     */
    public java.lang.Integer getSanLuong() {
        return sanLuong;
    }


    /**
     * Sets the sanLuong value for this IndexInfo.
     * 
     * @param sanLuong
     */
    public void setSanLuong(java.lang.Integer sanLuong) {
        this.sanLuong = sanLuong;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof IndexInfo)) return false;
        IndexInfo other = (IndexInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BCS==null && other.getBCS()==null) || 
             (this.BCS!=null &&
              this.BCS.equals(other.getBCS()))) &&
            ((this.CSoCu==null && other.getCSoCu()==null) || 
             (this.CSoCu!=null &&
              this.CSoCu.equals(other.getCSoCu()))) &&
            ((this.CSoMoi==null && other.getCSoMoi()==null) || 
             (this.CSoMoi!=null &&
              this.CSoMoi.equals(other.getCSoMoi()))) &&
            ((this.HSN==null && other.getHSN()==null) || 
             (this.HSN!=null &&
              this.HSN.equals(other.getHSN()))) &&
            ((this.ngayCKy==null && other.getNgayCKy()==null) || 
             (this.ngayCKy!=null &&
              this.ngayCKy.equals(other.getNgayCKy()))) &&
            ((this.ngayDKy==null && other.getNgayDKy()==null) || 
             (this.ngayDKy!=null &&
              this.ngayDKy.equals(other.getNgayDKy()))) &&
            ((this.sanLuong==null && other.getSanLuong()==null) || 
             (this.sanLuong!=null &&
              this.sanLuong.equals(other.getSanLuong())));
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
        if (getBCS() != null) {
            _hashCode += getBCS().hashCode();
        }
        if (getCSoCu() != null) {
            _hashCode += getCSoCu().hashCode();
        }
        if (getCSoMoi() != null) {
            _hashCode += getCSoMoi().hashCode();
        }
        if (getHSN() != null) {
            _hashCode += getHSN().hashCode();
        }
        if (getNgayCKy() != null) {
            _hashCode += getNgayCKy().hashCode();
        }
        if (getNgayDKy() != null) {
            _hashCode += getNgayDKy().hashCode();
        }
        if (getSanLuong() != null) {
            _hashCode += getSanLuong().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(IndexInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "IndexInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BCS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "BCS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CSoCu");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "CSoCu"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CSoMoi");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "CSoMoi"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("HSN");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "HSN"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ngayCKy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "NgayCKy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ngayDKy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "NgayDKy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sanLuong");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/PaymentGatewayEVNSPC", "SanLuong"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
