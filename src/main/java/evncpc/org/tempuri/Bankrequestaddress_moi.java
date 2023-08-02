/**
 * Bankrequestaddress_moi.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class Bankrequestaddress_moi  implements java.io.Serializable {
    private java.lang.String madl;

    private java.lang.String tenkh;

    private java.lang.String diachikh;

    private java.lang.String pass_conn;

    public Bankrequestaddress_moi() {
    }

    public Bankrequestaddress_moi(
           java.lang.String madl,
           java.lang.String tenkh,
           java.lang.String diachikh,
           java.lang.String pass_conn) {
           this.madl = madl;
           this.tenkh = tenkh;
           this.diachikh = diachikh;
           this.pass_conn = pass_conn;
    }


    /**
     * Gets the madl value for this Bankrequestaddress_moi.
     * 
     * @return madl
     */
    public java.lang.String getMadl() {
        return madl;
    }


    /**
     * Sets the madl value for this Bankrequestaddress_moi.
     * 
     * @param madl
     */
    public void setMadl(java.lang.String madl) {
        this.madl = madl;
    }


    /**
     * Gets the tenkh value for this Bankrequestaddress_moi.
     * 
     * @return tenkh
     */
    public java.lang.String getTenkh() {
        return tenkh;
    }


    /**
     * Sets the tenkh value for this Bankrequestaddress_moi.
     * 
     * @param tenkh
     */
    public void setTenkh(java.lang.String tenkh) {
        this.tenkh = tenkh;
    }


    /**
     * Gets the diachikh value for this Bankrequestaddress_moi.
     * 
     * @return diachikh
     */
    public java.lang.String getDiachikh() {
        return diachikh;
    }


    /**
     * Sets the diachikh value for this Bankrequestaddress_moi.
     * 
     * @param diachikh
     */
    public void setDiachikh(java.lang.String diachikh) {
        this.diachikh = diachikh;
    }


    /**
     * Gets the pass_conn value for this Bankrequestaddress_moi.
     * 
     * @return pass_conn
     */
    public java.lang.String getPass_conn() {
        return pass_conn;
    }


    /**
     * Sets the pass_conn value for this Bankrequestaddress_moi.
     * 
     * @param pass_conn
     */
    public void setPass_conn(java.lang.String pass_conn) {
        this.pass_conn = pass_conn;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Bankrequestaddress_moi)) return false;
        Bankrequestaddress_moi other = (Bankrequestaddress_moi) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.madl==null && other.getMadl()==null) || 
             (this.madl!=null &&
              this.madl.equals(other.getMadl()))) &&
            ((this.tenkh==null && other.getTenkh()==null) || 
             (this.tenkh!=null &&
              this.tenkh.equals(other.getTenkh()))) &&
            ((this.diachikh==null && other.getDiachikh()==null) || 
             (this.diachikh!=null &&
              this.diachikh.equals(other.getDiachikh()))) &&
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
        if (getMadl() != null) {
            _hashCode += getMadl().hashCode();
        }
        if (getTenkh() != null) {
            _hashCode += getTenkh().hashCode();
        }
        if (getDiachikh() != null) {
            _hashCode += getDiachikh().hashCode();
        }
        if (getPass_conn() != null) {
            _hashCode += getPass_conn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Bankrequestaddress_moi.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankrequestaddress_moi"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("madl");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "madl"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tenkh");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "tenkh"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("diachikh");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "diachikh"));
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
