/**
 * Bankrequestduration_dichvu.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequestduration_dichvu  implements java.io.Serializable {
    private java.lang.String ma_dviqly;

    private int bankid;

    private java.util.Calendar tuthoidiem;

    private java.util.Calendar denthoidiem;

    private java.lang.String pass_conn;

    public Bankrequestduration_dichvu() {
    }

    public Bankrequestduration_dichvu(
           java.lang.String ma_dviqly,
           int bankid,
           java.util.Calendar tuthoidiem,
           java.util.Calendar denthoidiem,
           java.lang.String pass_conn) {
           this.ma_dviqly = ma_dviqly;
           this.bankid = bankid;
           this.tuthoidiem = tuthoidiem;
           this.denthoidiem = denthoidiem;
           this.pass_conn = pass_conn;
    }


    /**
     * Gets the ma_dviqly value for this Bankrequestduration_dichvu.
     * 
     * @return ma_dviqly
     */
    public java.lang.String getMa_dviqly() {
        return ma_dviqly;
    }


    /**
     * Sets the ma_dviqly value for this Bankrequestduration_dichvu.
     * 
     * @param ma_dviqly
     */
    public void setMa_dviqly(java.lang.String ma_dviqly) {
        this.ma_dviqly = ma_dviqly;
    }


    /**
     * Gets the bankid value for this Bankrequestduration_dichvu.
     * 
     * @return bankid
     */
    public int getBankid() {
        return bankid;
    }


    /**
     * Sets the bankid value for this Bankrequestduration_dichvu.
     * 
     * @param bankid
     */
    public void setBankid(int bankid) {
        this.bankid = bankid;
    }


    /**
     * Gets the tuthoidiem value for this Bankrequestduration_dichvu.
     * 
     * @return tuthoidiem
     */
    public java.util.Calendar getTuthoidiem() {
        return tuthoidiem;
    }


    /**
     * Sets the tuthoidiem value for this Bankrequestduration_dichvu.
     * 
     * @param tuthoidiem
     */
    public void setTuthoidiem(java.util.Calendar tuthoidiem) {
        this.tuthoidiem = tuthoidiem;
    }


    /**
     * Gets the denthoidiem value for this Bankrequestduration_dichvu.
     * 
     * @return denthoidiem
     */
    public java.util.Calendar getDenthoidiem() {
        return denthoidiem;
    }


    /**
     * Sets the denthoidiem value for this Bankrequestduration_dichvu.
     * 
     * @param denthoidiem
     */
    public void setDenthoidiem(java.util.Calendar denthoidiem) {
        this.denthoidiem = denthoidiem;
    }


    /**
     * Gets the pass_conn value for this Bankrequestduration_dichvu.
     * 
     * @return pass_conn
     */
    public java.lang.String getPass_conn() {
        return pass_conn;
    }


    /**
     * Sets the pass_conn value for this Bankrequestduration_dichvu.
     * 
     * @param pass_conn
     */
    public void setPass_conn(java.lang.String pass_conn) {
        this.pass_conn = pass_conn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequestduration_dichvu)) return false;
        Bankrequestduration_dichvu other = (Bankrequestduration_dichvu) obj;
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
            this.bankid == other.getBankid() &&
            ((this.tuthoidiem==null && other.getTuthoidiem()==null) || 
             (this.tuthoidiem!=null &&
              this.tuthoidiem.equals(other.getTuthoidiem()))) &&
            ((this.denthoidiem==null && other.getDenthoidiem()==null) || 
             (this.denthoidiem!=null &&
              this.denthoidiem.equals(other.getDenthoidiem()))) &&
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
        _hashCode += getBankid();
        if (getTuthoidiem() != null) {
            _hashCode += getTuthoidiem().hashCode();
        }
        if (getDenthoidiem() != null) {
            _hashCode += getDenthoidiem().hashCode();
        }
        if (getPass_conn() != null) {
            _hashCode += getPass_conn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequestduration_dichvu.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestduration_dichvu"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ma_dviqly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ma_dviqly"));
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
        elemField.setFieldName("tuthoidiem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "tuthoidiem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("denthoidiem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "denthoidiem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
