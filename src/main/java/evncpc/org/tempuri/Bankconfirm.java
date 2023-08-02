/**
 * Bankconfirm.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankconfirm  implements java.io.Serializable {
    private java.lang.String ma_khang;

    private double hoadon_id;

    private double sotien;

    private java.util.Calendar ngaygio;

    private java.lang.String magiaodich;

    private java.lang.String macn;

    private java.lang.String kieuthu;

    private int bankid;

    private java.lang.String dainhd;

    private java.lang.String pass_conn;

    public Bankconfirm() {
    }

    public Bankconfirm(
           java.lang.String ma_khang,
           double hoadon_id,
           double sotien,
           java.util.Calendar ngaygio,
           java.lang.String magiaodich,
           java.lang.String macn,
           java.lang.String kieuthu,
           int bankid,
           java.lang.String dainhd,
           java.lang.String pass_conn) {
           this.ma_khang = ma_khang;
           this.hoadon_id = hoadon_id;
           this.sotien = sotien;
           this.ngaygio = ngaygio;
           this.magiaodich = magiaodich;
           this.macn = macn;
           this.kieuthu = kieuthu;
           this.bankid = bankid;
           this.dainhd = dainhd;
           this.pass_conn = pass_conn;
    }


    /**
     * Gets the ma_khang value for this Bankconfirm.
     * 
     * @return ma_khang
     */
    public java.lang.String getMa_khang() {
        return ma_khang;
    }


    /**
     * Sets the ma_khang value for this Bankconfirm.
     * 
     * @param ma_khang
     */
    public void setMa_khang(java.lang.String ma_khang) {
        this.ma_khang = ma_khang;
    }


    /**
     * Gets the hoadon_id value for this Bankconfirm.
     * 
     * @return hoadon_id
     */
    public double getHoadon_id() {
        return hoadon_id;
    }


    /**
     * Sets the hoadon_id value for this Bankconfirm.
     * 
     * @param hoadon_id
     */
    public void setHoadon_id(double hoadon_id) {
        this.hoadon_id = hoadon_id;
    }


    /**
     * Gets the sotien value for this Bankconfirm.
     * 
     * @return sotien
     */
    public double getSotien() {
        return sotien;
    }


    /**
     * Sets the sotien value for this Bankconfirm.
     * 
     * @param sotien
     */
    public void setSotien(double sotien) {
        this.sotien = sotien;
    }


    /**
     * Gets the ngaygio value for this Bankconfirm.
     * 
     * @return ngaygio
     */
    public java.util.Calendar getNgaygio() {
        return ngaygio;
    }


    /**
     * Sets the ngaygio value for this Bankconfirm.
     * 
     * @param ngaygio
     */
    public void setNgaygio(java.util.Calendar ngaygio) {
        this.ngaygio = ngaygio;
    }


    /**
     * Gets the magiaodich value for this Bankconfirm.
     * 
     * @return magiaodich
     */
    public java.lang.String getMagiaodich() {
        return magiaodich;
    }


    /**
     * Sets the magiaodich value for this Bankconfirm.
     * 
     * @param magiaodich
     */
    public void setMagiaodich(java.lang.String magiaodich) {
        this.magiaodich = magiaodich;
    }


    /**
     * Gets the macn value for this Bankconfirm.
     * 
     * @return macn
     */
    public java.lang.String getMacn() {
        return macn;
    }


    /**
     * Sets the macn value for this Bankconfirm.
     * 
     * @param macn
     */
    public void setMacn(java.lang.String macn) {
        this.macn = macn;
    }


    /**
     * Gets the kieuthu value for this Bankconfirm.
     * 
     * @return kieuthu
     */
    public java.lang.String getKieuthu() {
        return kieuthu;
    }


    /**
     * Sets the kieuthu value for this Bankconfirm.
     * 
     * @param kieuthu
     */
    public void setKieuthu(java.lang.String kieuthu) {
        this.kieuthu = kieuthu;
    }


    /**
     * Gets the bankid value for this Bankconfirm.
     * 
     * @return bankid
     */
    public int getBankid() {
        return bankid;
    }


    /**
     * Sets the bankid value for this Bankconfirm.
     * 
     * @param bankid
     */
    public void setBankid(int bankid) {
        this.bankid = bankid;
    }


    /**
     * Gets the dainhd value for this Bankconfirm.
     * 
     * @return dainhd
     */
    public java.lang.String getDainhd() {
        return dainhd;
    }


    /**
     * Sets the dainhd value for this Bankconfirm.
     * 
     * @param dainhd
     */
    public void setDainhd(java.lang.String dainhd) {
        this.dainhd = dainhd;
    }


    /**
     * Gets the pass_conn value for this Bankconfirm.
     * 
     * @return pass_conn
     */
    public java.lang.String getPass_conn() {
        return pass_conn;
    }


    /**
     * Sets the pass_conn value for this Bankconfirm.
     * 
     * @param pass_conn
     */
    public void setPass_conn(java.lang.String pass_conn) {
        this.pass_conn = pass_conn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankconfirm)) return false;
        Bankconfirm other = (Bankconfirm) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ma_khang==null && other.getMa_khang()==null) || 
             (this.ma_khang!=null &&
              this.ma_khang.equals(other.getMa_khang()))) &&
            this.hoadon_id == other.getHoadon_id() &&
            this.sotien == other.getSotien() &&
            ((this.ngaygio==null && other.getNgaygio()==null) || 
             (this.ngaygio!=null &&
              this.ngaygio.equals(other.getNgaygio()))) &&
            ((this.magiaodich==null && other.getMagiaodich()==null) || 
             (this.magiaodich!=null &&
              this.magiaodich.equals(other.getMagiaodich()))) &&
            ((this.macn==null && other.getMacn()==null) || 
             (this.macn!=null &&
              this.macn.equals(other.getMacn()))) &&
            ((this.kieuthu==null && other.getKieuthu()==null) || 
             (this.kieuthu!=null &&
              this.kieuthu.equals(other.getKieuthu()))) &&
            this.bankid == other.getBankid() &&
            ((this.dainhd==null && other.getDainhd()==null) || 
             (this.dainhd!=null &&
              this.dainhd.equals(other.getDainhd()))) &&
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
        if (getMa_khang() != null) {
            _hashCode += getMa_khang().hashCode();
        }
        _hashCode += new Double(getHoadon_id()).hashCode();
        _hashCode += new Double(getSotien()).hashCode();
        if (getNgaygio() != null) {
            _hashCode += getNgaygio().hashCode();
        }
        if (getMagiaodich() != null) {
            _hashCode += getMagiaodich().hashCode();
        }
        if (getMacn() != null) {
            _hashCode += getMacn().hashCode();
        }
        if (getKieuthu() != null) {
            _hashCode += getKieuthu().hashCode();
        }
        _hashCode += getBankid();
        if (getDainhd() != null) {
            _hashCode += getDainhd().hashCode();
        }
        if (getPass_conn() != null) {
            _hashCode += getPass_conn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankconfirm.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankconfirm"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
        elemField.setFieldName("sotien");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "sotien"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ngaygio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ngaygio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
        elemField.setFieldName("macn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "macn"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("kieuthu");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "kieuthu"));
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
        elemField.setFieldName("dainhd");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "dainhd"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
