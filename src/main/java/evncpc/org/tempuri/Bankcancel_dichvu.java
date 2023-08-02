/**
 * Bankcancel_dichvu.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankcancel_dichvu  implements java.io.Serializable {
    private java.lang.String ma_dviqly;

    private java.lang.String ma_khang;

    private double hoadon_id;

    private java.lang.String loai_hdon;

    private double sotien;

    private java.lang.String magiaodich;

    private java.lang.String mahuygiaodich;

    private int bankid;

    private java.lang.String pass_conn;

    public Bankcancel_dichvu() {
    }

    public Bankcancel_dichvu(
           java.lang.String ma_dviqly,
           java.lang.String ma_khang,
           double hoadon_id,
           java.lang.String loai_hdon,
           double sotien,
           java.lang.String magiaodich,
           java.lang.String mahuygiaodich,
           int bankid,
           java.lang.String pass_conn) {
           this.ma_dviqly = ma_dviqly;
           this.ma_khang = ma_khang;
           this.hoadon_id = hoadon_id;
           this.loai_hdon = loai_hdon;
           this.sotien = sotien;
           this.magiaodich = magiaodich;
           this.mahuygiaodich = mahuygiaodich;
           this.bankid = bankid;
           this.pass_conn = pass_conn;
    }


    /**
     * Gets the ma_dviqly value for this Bankcancel_dichvu.
     * 
     * @return ma_dviqly
     */
    public java.lang.String getMa_dviqly() {
        return ma_dviqly;
    }


    /**
     * Sets the ma_dviqly value for this Bankcancel_dichvu.
     * 
     * @param ma_dviqly
     */
    public void setMa_dviqly(java.lang.String ma_dviqly) {
        this.ma_dviqly = ma_dviqly;
    }


    /**
     * Gets the ma_khang value for this Bankcancel_dichvu.
     * 
     * @return ma_khang
     */
    public java.lang.String getMa_khang() {
        return ma_khang;
    }


    /**
     * Sets the ma_khang value for this Bankcancel_dichvu.
     * 
     * @param ma_khang
     */
    public void setMa_khang(java.lang.String ma_khang) {
        this.ma_khang = ma_khang;
    }


    /**
     * Gets the hoadon_id value for this Bankcancel_dichvu.
     * 
     * @return hoadon_id
     */
    public double getHoadon_id() {
        return hoadon_id;
    }


    /**
     * Sets the hoadon_id value for this Bankcancel_dichvu.
     * 
     * @param hoadon_id
     */
    public void setHoadon_id(double hoadon_id) {
        this.hoadon_id = hoadon_id;
    }


    /**
     * Gets the loai_hdon value for this Bankcancel_dichvu.
     * 
     * @return loai_hdon
     */
    public java.lang.String getLoai_hdon() {
        return loai_hdon;
    }


    /**
     * Sets the loai_hdon value for this Bankcancel_dichvu.
     * 
     * @param loai_hdon
     */
    public void setLoai_hdon(java.lang.String loai_hdon) {
        this.loai_hdon = loai_hdon;
    }


    /**
     * Gets the sotien value for this Bankcancel_dichvu.
     * 
     * @return sotien
     */
    public double getSotien() {
        return sotien;
    }


    /**
     * Sets the sotien value for this Bankcancel_dichvu.
     * 
     * @param sotien
     */
    public void setSotien(double sotien) {
        this.sotien = sotien;
    }


    /**
     * Gets the magiaodich value for this Bankcancel_dichvu.
     * 
     * @return magiaodich
     */
    public java.lang.String getMagiaodich() {
        return magiaodich;
    }


    /**
     * Sets the magiaodich value for this Bankcancel_dichvu.
     * 
     * @param magiaodich
     */
    public void setMagiaodich(java.lang.String magiaodich) {
        this.magiaodich = magiaodich;
    }


    /**
     * Gets the mahuygiaodich value for this Bankcancel_dichvu.
     * 
     * @return mahuygiaodich
     */
    public java.lang.String getMahuygiaodich() {
        return mahuygiaodich;
    }


    /**
     * Sets the mahuygiaodich value for this Bankcancel_dichvu.
     * 
     * @param mahuygiaodich
     */
    public void setMahuygiaodich(java.lang.String mahuygiaodich) {
        this.mahuygiaodich = mahuygiaodich;
    }


    /**
     * Gets the bankid value for this Bankcancel_dichvu.
     * 
     * @return bankid
     */
    public int getBankid() {
        return bankid;
    }


    /**
     * Sets the bankid value for this Bankcancel_dichvu.
     * 
     * @param bankid
     */
    public void setBankid(int bankid) {
        this.bankid = bankid;
    }


    /**
     * Gets the pass_conn value for this Bankcancel_dichvu.
     * 
     * @return pass_conn
     */
    public java.lang.String getPass_conn() {
        return pass_conn;
    }


    /**
     * Sets the pass_conn value for this Bankcancel_dichvu.
     * 
     * @param pass_conn
     */
    public void setPass_conn(java.lang.String pass_conn) {
        this.pass_conn = pass_conn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankcancel_dichvu)) return false;
        Bankcancel_dichvu other = (Bankcancel_dichvu) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ma_dviqly==null && other.getMa_dviqly()==null) || 
             (this.ma_dviqly!=null &&
              this.ma_dviqly.equals(other.getMa_dviqly()))) &&
            ((this.ma_khang==null && other.getMa_khang()==null) || 
             (this.ma_khang!=null &&
              this.ma_khang.equals(other.getMa_khang()))) &&
            this.hoadon_id == other.getHoadon_id() &&
            ((this.loai_hdon==null && other.getLoai_hdon()==null) || 
             (this.loai_hdon!=null &&
              this.loai_hdon.equals(other.getLoai_hdon()))) &&
            this.sotien == other.getSotien() &&
            ((this.magiaodich==null && other.getMagiaodich()==null) || 
             (this.magiaodich!=null &&
              this.magiaodich.equals(other.getMagiaodich()))) &&
            ((this.mahuygiaodich==null && other.getMahuygiaodich()==null) || 
             (this.mahuygiaodich!=null &&
              this.mahuygiaodich.equals(other.getMahuygiaodich()))) &&
            this.bankid == other.getBankid() &&
            ((this.pass_conn==null && other.getPass_conn()==null) || 
             (this.pass_conn!=null &&
              this.pass_conn.equals(other.getPass_conn())));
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
        if (getMa_dviqly() != null) {
            _hashCode += getMa_dviqly().hashCode();
        }
        if (getMa_khang() != null) {
            _hashCode += getMa_khang().hashCode();
        }
        _hashCode += new Double(getHoadon_id()).hashCode();
        if (getLoai_hdon() != null) {
            _hashCode += getLoai_hdon().hashCode();
        }
        _hashCode += new Double(getSotien()).hashCode();
        if (getMagiaodich() != null) {
            _hashCode += getMagiaodich().hashCode();
        }
        if (getMahuygiaodich() != null) {
            _hashCode += getMahuygiaodich().hashCode();
        }
        _hashCode += getBankid();
        if (getPass_conn() != null) {
            _hashCode += getPass_conn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankcancel_dichvu.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankcancel_dichvu"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ma_dviqly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ma_dviqly"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ma_khang");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ma_khang"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hoadon_id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "hoadon_id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("loai_hdon");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "loai_hdon"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sotien");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "sotien"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("magiaodich");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "magiaodich"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mahuygiaodich");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "mahuygiaodich"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankid");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankid"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pass_conn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "pass_conn"));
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
