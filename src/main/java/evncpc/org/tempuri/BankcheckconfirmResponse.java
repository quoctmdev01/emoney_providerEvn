/**
 * BankcheckconfirmResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package evncpc.org.tempuri;

public class BankcheckconfirmResponse  implements java.io.Serializable {
    private evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult bankcheckconfirmResult;

    public BankcheckconfirmResponse() {
    }

    public BankcheckconfirmResponse(
           evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult bankcheckconfirmResult) {
           this.bankcheckconfirmResult = bankcheckconfirmResult;
    }


    /**
     * Gets the bankcheckconfirmResult value for this BankcheckconfirmResponse.
     * 
     * @return bankcheckconfirmResult
     */
    public evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult getBankcheckconfirmResult() {
        return bankcheckconfirmResult;
    }


    /**
     * Sets the bankcheckconfirmResult value for this BankcheckconfirmResponse.
     * 
     * @param bankcheckconfirmResult
     */
    public void setBankcheckconfirmResult(evncpc.org.tempuri.BankcheckconfirmResponseBankcheckconfirmResult bankcheckconfirmResult) {
        this.bankcheckconfirmResult = bankcheckconfirmResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BankcheckconfirmResponse)) return false;
        BankcheckconfirmResponse other = (BankcheckconfirmResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bankcheckconfirmResult==null && other.getBankcheckconfirmResult()==null) || 
             (this.bankcheckconfirmResult!=null &&
              this.bankcheckconfirmResult.equals(other.getBankcheckconfirmResult())));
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
        if (getBankcheckconfirmResult() != null) {
            _hashCode += getBankcheckconfirmResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BankcheckconfirmResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">bankcheckconfirmResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankcheckconfirmResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bankcheckconfirmResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>bankcheckconfirmResponse>bankcheckconfirmResult"));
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
