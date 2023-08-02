/**
 * Bankrequest_detail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequest_detail  implements java.io.Serializable {
    private java.lang.String ma_dviqly;

    private double id_hdon;

    private int bankid;

    private java.lang.String pass_conn;

    public Bankrequest_detail() {
    }

    public Bankrequest_detail(
           java.lang.String ma_dviqly,
           double id_hdon,
           int bankid,
           java.lang.String pass_conn) {
           this.ma_dviqly = ma_dviqly;
           this.id_hdon = id_hdon;
           this.bankid = bankid;
           this.pass_conn = pass_conn;
    }


    /**
     * Gets the ma_dviqly value for this Bankrequest_detail.
     * 
     * @return ma_dviqly
     */
    public java.lang.String getMa_dviqly() {
        return ma_dviqly;
    }


    /**
     * Sets the ma_dviqly value for this Bankrequest_detail.
     * 
     * @param ma_dviqly
     */
    public void setMa_dviqly(java.lang.String ma_dviqly) {
        this.ma_dviqly = ma_dviqly;
    }


    /**
     * Gets the id_hdon value for this Bankrequest_detail.
     * 
     * @return id_hdon
     */
    public double getId_hdon() {
        return id_hdon;
    }


    /**
     * Sets the id_hdon value for this Bankrequest_detail.
     * 
     * @param id_hdon
     */
    public void setId_hdon(double id_hdon) {
        this.id_hdon = id_hdon;
    }


    /**
     * Gets the bankid value for this Bankrequest_detail.
     * 
     * @return bankid
     */
    public int getBankid() {
        return bankid;
    }


    /**
     * Sets the bankid value for this Bankrequest_detail.
     * 
     * @param bankid
     */
    public void setBankid(int bankid) {
        this.bankid = bankid;
    }


    /**
     * Gets the pass_conn value for this Bankrequest_detail.
     * 
     * @return pass_conn
     */
    public java.lang.String getPass_conn() {
        return pass_conn;
    }


    /**
     * Sets the pass_conn value for this Bankrequest_detail.
     * 
     * @param pass_conn
     */
    public void setPass_conn(java.lang.String pass_conn) {
        this.pass_conn = pass_conn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequest_detail)) return false;
        Bankrequest_detail other = (Bankrequest_detail) obj;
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
            this.id_hdon == other.getId_hdon() &&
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
        _hashCode += new Double(getId_hdon()).hashCode();
        _hashCode += getBankid();
        if (getPass_conn() != null) {
            _hashCode += getPass_conn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequest_detail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequest_detail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ma_dviqly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ma_dviqly"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id_hdon");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "id_hdon"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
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
