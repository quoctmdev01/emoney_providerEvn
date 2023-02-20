/**
 * PayBillFeesByCustomerCode.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class PayBillFeesByCustomerCode  implements java.io.Serializable {
    private java.lang.String bankID;

    private java.lang.String customerCode;

    private java.lang.String[] billCodes;

    private long[] amount;

    private java.util.Calendar payDate;

    private java.lang.String[] transactionCode;

    private java.lang.String kyHieuHoaDon;

    private java.lang.String departCode;

    private java.lang.String daInHD;

    public PayBillFeesByCustomerCode() {
    }

    public PayBillFeesByCustomerCode(
           java.lang.String bankID,
           java.lang.String customerCode,
           java.lang.String[] billCodes,
           long[] amount,
           java.util.Calendar payDate,
           java.lang.String[] transactionCode,
           java.lang.String kyHieuHoaDon,
           java.lang.String departCode,
           java.lang.String daInHD) {
           this.bankID = bankID;
           this.customerCode = customerCode;
           this.billCodes = billCodes;
           this.amount = amount;
           this.payDate = payDate;
           this.transactionCode = transactionCode;
           this.kyHieuHoaDon = kyHieuHoaDon;
           this.departCode = departCode;
           this.daInHD = daInHD;
    }


    /**
     * Gets the bankID value for this PayBillFeesByCustomerCode.
     * 
     * @return bankID
     */
    public java.lang.String getBankID() {
        return bankID;
    }


    /**
     * Sets the bankID value for this PayBillFeesByCustomerCode.
     * 
     * @param bankID
     */
    public void setBankID(java.lang.String bankID) {
        this.bankID = bankID;
    }


    /**
     * Gets the customerCode value for this PayBillFeesByCustomerCode.
     * 
     * @return customerCode
     */
    public java.lang.String getCustomerCode() {
        return customerCode;
    }


    /**
     * Sets the customerCode value for this PayBillFeesByCustomerCode.
     * 
     * @param customerCode
     */
    public void setCustomerCode(java.lang.String customerCode) {
        this.customerCode = customerCode;
    }


    /**
     * Gets the billCodes value for this PayBillFeesByCustomerCode.
     * 
     * @return billCodes
     */
    public java.lang.String[] getBillCodes() {
        return billCodes;
    }


    /**
     * Sets the billCodes value for this PayBillFeesByCustomerCode.
     * 
     * @param billCodes
     */
    public void setBillCodes(java.lang.String[] billCodes) {
        this.billCodes = billCodes;
    }


    /**
     * Gets the amount value for this PayBillFeesByCustomerCode.
     * 
     * @return amount
     */
    public long[] getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this PayBillFeesByCustomerCode.
     * 
     * @param amount
     */
    public void setAmount(long[] amount) {
        this.amount = amount;
    }


    /**
     * Gets the payDate value for this PayBillFeesByCustomerCode.
     * 
     * @return payDate
     */
    public java.util.Calendar getPayDate() {
        return payDate;
    }


    /**
     * Sets the payDate value for this PayBillFeesByCustomerCode.
     * 
     * @param payDate
     */
    public void setPayDate(java.util.Calendar payDate) {
        this.payDate = payDate;
    }


    /**
     * Gets the transactionCode value for this PayBillFeesByCustomerCode.
     * 
     * @return transactionCode
     */
    public java.lang.String[] getTransactionCode() {
        return transactionCode;
    }


    /**
     * Sets the transactionCode value for this PayBillFeesByCustomerCode.
     * 
     * @param transactionCode
     */
    public void setTransactionCode(java.lang.String[] transactionCode) {
        this.transactionCode = transactionCode;
    }


    /**
     * Gets the kyHieuHoaDon value for this PayBillFeesByCustomerCode.
     * 
     * @return kyHieuHoaDon
     */
    public java.lang.String getKyHieuHoaDon() {
        return kyHieuHoaDon;
    }


    /**
     * Sets the kyHieuHoaDon value for this PayBillFeesByCustomerCode.
     * 
     * @param kyHieuHoaDon
     */
    public void setKyHieuHoaDon(java.lang.String kyHieuHoaDon) {
        this.kyHieuHoaDon = kyHieuHoaDon;
    }


    /**
     * Gets the departCode value for this PayBillFeesByCustomerCode.
     * 
     * @return departCode
     */
    public java.lang.String getDepartCode() {
        return departCode;
    }


    /**
     * Sets the departCode value for this PayBillFeesByCustomerCode.
     * 
     * @param departCode
     */
    public void setDepartCode(java.lang.String departCode) {
        this.departCode = departCode;
    }


    /**
     * Gets the daInHD value for this PayBillFeesByCustomerCode.
     * 
     * @return daInHD
     */
    public java.lang.String getDaInHD() {
        return daInHD;
    }


    /**
     * Sets the daInHD value for this PayBillFeesByCustomerCode.
     * 
     * @param daInHD
     */
    public void setDaInHD(java.lang.String daInHD) {
        this.daInHD = daInHD;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PayBillFeesByCustomerCode)) return false;
        PayBillFeesByCustomerCode other = (PayBillFeesByCustomerCode) obj;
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
            ((this.customerCode==null && other.getCustomerCode()==null) || 
             (this.customerCode!=null &&
              this.customerCode.equals(other.getCustomerCode()))) &&
            ((this.billCodes==null && other.getBillCodes()==null) || 
             (this.billCodes!=null &&
              java.util.Arrays.equals(this.billCodes, other.getBillCodes()))) &&
            ((this.amount==null && other.getAmount()==null) || 
             (this.amount!=null &&
              java.util.Arrays.equals(this.amount, other.getAmount()))) &&
            ((this.payDate==null && other.getPayDate()==null) || 
             (this.payDate!=null &&
              this.payDate.equals(other.getPayDate()))) &&
            ((this.transactionCode==null && other.getTransactionCode()==null) || 
             (this.transactionCode!=null &&
              java.util.Arrays.equals(this.transactionCode, other.getTransactionCode()))) &&
            ((this.kyHieuHoaDon==null && other.getKyHieuHoaDon()==null) || 
             (this.kyHieuHoaDon!=null &&
              this.kyHieuHoaDon.equals(other.getKyHieuHoaDon()))) &&
            ((this.departCode==null && other.getDepartCode()==null) || 
             (this.departCode!=null &&
              this.departCode.equals(other.getDepartCode()))) &&
            ((this.daInHD==null && other.getDaInHD()==null) || 
             (this.daInHD!=null &&
              this.daInHD.equals(other.getDaInHD())));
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
        if (getCustomerCode() != null) {
            _hashCode += getCustomerCode().hashCode();
        }
        if (getBillCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBillCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBillCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAmount() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAmount());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAmount(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPayDate() != null) {
            _hashCode += getPayDate().hashCode();
        }
        if (getTransactionCode() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransactionCode());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransactionCode(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getKyHieuHoaDon() != null) {
            _hashCode += getKyHieuHoaDon().hashCode();
        }
        if (getDepartCode() != null) {
            _hashCode += getDepartCode().hashCode();
        }
        if (getDaInHD() != null) {
            _hashCode += getDaInHD().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PayBillFeesByCustomerCode.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">PayBillFeesByCustomerCode"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bankID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BankID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("customerCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CustomerCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("billCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BillCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        elemField.setItemQName(new javax.xml.namespace.QName("http://schemas.microsoft.com/2003/10/Serialization/Arrays", "string"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        elemField.setItemQName(new javax.xml.namespace.QName("http://schemas.microsoft.com/2003/10/Serialization/Arrays", "long"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("payDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PayDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TransactionCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        elemField.setItemQName(new javax.xml.namespace.QName("http://schemas.microsoft.com/2003/10/Serialization/Arrays", "string"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("kyHieuHoaDon");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "KyHieuHoaDon"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DepartCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("daInHD");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DaInHD"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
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
