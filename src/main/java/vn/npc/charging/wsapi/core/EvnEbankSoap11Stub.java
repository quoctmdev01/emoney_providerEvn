/**
 * EvnEbankSoap11Stub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package vn.npc.charging.wsapi.core;

public class EvnEbankSoap11Stub extends org.apache.axis.client.Stub implements vn.npc.charging.wsapi.core.EvnEbank {
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();

    static org.apache.axis.description.OperationDesc [] _operations;

    static {
        _operations = new org.apache.axis.description.OperationDesc[11];
        _initOperationDesc1();
        _initOperationDesc2();
    }

    private static void _initOperationDesc1(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("Bank_Request_HoaDon_Status");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusRequest"), vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[0] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("BankRequestDL");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLRequest"), vn.npc.charging.wsapi.core.BankRequestDLRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.BankRequestDLResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[1] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CancelTransConfirm");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmRequest"), vn.npc.charging.wsapi.core.CancelTransConfirmRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.CancelTransConfirmResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[2] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CancelTransConfirmCmis");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisRequest"), vn.npc.charging.wsapi.core.CancelTransConfirmCmisRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[3] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("QueryBillInfo");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoRequest"), vn.npc.charging.wsapi.core.QueryBillInfoRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.QueryBillInfoResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[4] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("QueryCustomerAddress");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressRequest"), vn.npc.charging.wsapi.core.QueryCustomerAddressRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.QueryCustomerAddressResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[5] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("QueryCustomerInfo");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoRequest"), vn.npc.charging.wsapi.core.QueryCustomerInfoRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.QueryCustomerInfoResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[6] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransConfirm");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmRequest"), vn.npc.charging.wsapi.core.TransConfirmRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.TransConfirmResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[7] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("QueryCustomerInfoDetails");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsRequest"), vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[8] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("QueryBillInfoDetails");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsRequest"), vn.npc.charging.wsapi.core.QueryBillInfoDetailsRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[9] = oper;

    }

    private static void _initOperationDesc2(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransConfirmExternal");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalRequest"), vn.npc.charging.wsapi.core.TransConfirmExternalRequest.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalResponse"));
        oper.setReturnClass(vn.npc.charging.wsapi.core.TransConfirmExternalResponse.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalResponse"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[10] = oper;

    }

    public EvnEbankSoap11Stub() throws org.apache.axis.AxisFault {
         this(null);
    }

    public EvnEbankSoap11Stub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
         this(service);
         super.cachedEndpoint = endpointURL;
    }

    public EvnEbankSoap11Stub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
        if (service == null) {
            super.service = new org.apache.axis.client.Service();
        } else {
            super.service = service;
        }
        ((org.apache.axis.client.Service)super.service).setTypeMappingVersion("1.2");
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_StatusResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.BankRequestDLRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDLResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.BankRequestDLResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.CancelTransConfirmCmisRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmisResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.CancelTransConfirmRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.CancelTransConfirmResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryBillInfoDetailsRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetailsResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryBillInfoRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryBillInfoResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerAddressRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddressResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerAddressResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetailsResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerInfoRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.QueryCustomerInfoResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.TransConfirmExternalRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternalResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.TransConfirmExternalResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmRequest");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.TransConfirmRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmResponse");
            cachedSerQNames.add(qName);
            cls = vn.npc.charging.wsapi.core.TransConfirmResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }

    protected org.apache.axis.client.Call createCall() throws java.rmi.RemoteException {
        try {
            org.apache.axis.client.Call _call = super._createCall();
            if (super.maintainSessionSet) {
                _call.setMaintainSession(super.maintainSession);
            }
            if (super.cachedUsername != null) {
                _call.setUsername(super.cachedUsername);
            }
            if (super.cachedPassword != null) {
                _call.setPassword(super.cachedPassword);
            }
            if (super.cachedEndpoint != null) {
                _call.setTargetEndpointAddress(super.cachedEndpoint);
            }
            if (super.cachedTimeout != null) {
                _call.setTimeout(super.cachedTimeout);
            }
            if (super.cachedPortName != null) {
                _call.setPortName(super.cachedPortName);
            }
            java.util.Enumeration keys = super.cachedProperties.keys();
            while (keys.hasMoreElements()) {
                java.lang.String key = (java.lang.String) keys.nextElement();
                _call.setProperty(key, super.cachedProperties.get(key));
            }
            // All the type mapping information is registered
            // when the first call is made.
            // The type mapping information is actually registered in
            // the TypeMappingRegistry of the service, which
            // is the reason why registration is only needed for the first call.
            synchronized (this) {
                if (firstCall()) {
                    // must set encoding style before registering serializers
                    _call.setEncodingStyle(null);
                    for (int i = 0; i < cachedSerFactories.size(); ++i) {
                        java.lang.Class cls = (java.lang.Class) cachedSerClasses.get(i);
                        javax.xml.namespace.QName qName =
                                (javax.xml.namespace.QName) cachedSerQNames.get(i);
                        java.lang.Object x = cachedSerFactories.get(i);
                        if (x instanceof Class) {
                            java.lang.Class sf = (java.lang.Class)
                                 cachedSerFactories.get(i);
                            java.lang.Class df = (java.lang.Class)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                        else if (x instanceof javax.xml.rpc.encoding.SerializerFactory) {
                            org.apache.axis.encoding.SerializerFactory sf = (org.apache.axis.encoding.SerializerFactory)
                                 cachedSerFactories.get(i);
                            org.apache.axis.encoding.DeserializerFactory df = (org.apache.axis.encoding.DeserializerFactory)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                    }
                }
            }
            return _call;
        }
        catch (java.lang.Throwable _t) {
            throw new org.apache.axis.AxisFault("Failure trying to get the Call object", _t);
        }
    }

    public vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse bank_Request_HoaDon_Status(vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusRequest bank_Request_HoaDon_StatusRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[0]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("Bank_Request_HoaDon_Status");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "Bank_Request_HoaDon_Status"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {bank_Request_HoaDon_StatusRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.Bank_Request_HoaDon_StatusResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.BankRequestDLResponse bankRequestDL(vn.npc.charging.wsapi.core.BankRequestDLRequest bankRequestDLRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[1]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("BankRequestDL");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "BankRequestDL"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {bankRequestDLRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.BankRequestDLResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.BankRequestDLResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.BankRequestDLResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.CancelTransConfirmResponse cancelTransConfirm(vn.npc.charging.wsapi.core.CancelTransConfirmRequest cancelTransConfirmRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[2]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("CancelTransConfirm");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirm"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cancelTransConfirmRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.CancelTransConfirmResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.CancelTransConfirmResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.CancelTransConfirmResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse cancelTransConfirmCmis(vn.npc.charging.wsapi.core.CancelTransConfirmCmisRequest cancelTransConfirmCmisRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[3]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("CancelTransConfirmCmis");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "CancelTransConfirmCmis"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cancelTransConfirmCmisRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.CancelTransConfirmCmisResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.QueryBillInfoResponse queryBillInfo(vn.npc.charging.wsapi.core.QueryBillInfoRequest queryBillInfoRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[4]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("QueryBillInfo");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfo"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {queryBillInfoRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.QueryBillInfoResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.QueryBillInfoResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.QueryBillInfoResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.QueryCustomerAddressResponse queryCustomerAddress(vn.npc.charging.wsapi.core.QueryCustomerAddressRequest queryCustomerAddressRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[5]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("QueryCustomerAddress");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerAddress"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {queryCustomerAddressRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.QueryCustomerAddressResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.QueryCustomerAddressResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.QueryCustomerAddressResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.QueryCustomerInfoResponse queryCustomerInfo(vn.npc.charging.wsapi.core.QueryCustomerInfoRequest queryCustomerInfoRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[6]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("QueryCustomerInfo");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfo"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {queryCustomerInfoRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.QueryCustomerInfoResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.QueryCustomerInfoResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.QueryCustomerInfoResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.TransConfirmResponse transConfirm(vn.npc.charging.wsapi.core.TransConfirmRequest transConfirmRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[7]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("TransConfirm");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirm"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transConfirmRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.TransConfirmResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.TransConfirmResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.TransConfirmResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse queryCustomerInfoDetails(vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsRequest queryCustomerInfoDetailsRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[8]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("QueryCustomerInfoDetails");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryCustomerInfoDetails"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {queryCustomerInfoDetailsRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.QueryCustomerInfoDetailsResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse queryBillInfoDetails(vn.npc.charging.wsapi.core.QueryBillInfoDetailsRequest queryBillInfoDetailsRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[9]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("QueryBillInfoDetails");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "QueryBillInfoDetails"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {queryBillInfoDetailsRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.QueryBillInfoDetailsResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public vn.npc.charging.wsapi.core.TransConfirmExternalResponse transConfirmExternal(vn.npc.charging.wsapi.core.TransConfirmExternalRequest transConfirmExternalRequest) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[10]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("TransConfirmExternal");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://core.wsapi.charging.npc.vn", "TransConfirmExternal"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transConfirmExternalRequest});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (vn.npc.charging.wsapi.core.TransConfirmExternalResponse) _resp;
            } catch (java.lang.Exception _exception) {
                return (vn.npc.charging.wsapi.core.TransConfirmExternalResponse) org.apache.axis.utils.JavaUtils.convert(_resp, vn.npc.charging.wsapi.core.TransConfirmExternalResponse.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

}
