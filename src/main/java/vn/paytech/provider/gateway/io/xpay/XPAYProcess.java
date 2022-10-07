package vn.paytech.provider.gateway.io.xpay;


import java.math.BigInteger;
import java.rmi.RemoteException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.xml.bind.JAXBException;
import javax.xml.rpc.ServiceException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;
//import java.util.Base64;
//import java.util.Base64.Decoder;
//import java.util.Base64.Encoder;
import vn.paytech.provider.gateway.io.xpay.partner.PartnerServiceSoap;


public class XPAYProcess {

    private static final Logger log = LoggerFactory.getLogger(XPAYProcess.class);

    private String username;
    private String password;
    private String version;
    private String partner_code;
    PartnerServiceSoap soap;
    private String token;
    public XPAYProcess(PartnerServiceSoap soap, String username, String password, String version, String partner_code) {
		this.username = username;
		this.password = password;
		this.version = version;
		this.partner_code = partner_code;
		this.soap = soap;
	}

    public String GetMD5Hash(String encTarget) {
        MessageDigest mdEnc = null;
        try {
            mdEnc = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            log.info("Exception while encrypting to md5");
            e.printStackTrace();
        } // Encryption algorithm
        mdEnc.update(encTarget.getBytes(), 0, encTarget.length());
        String md5 = new BigInteger(1, mdEnc.digest()).toString(16);
        while (md5.length() < 32) {
            md5 = "0" + md5;
        }
        return md5;
    }

    public String Sign(Request request) {
        String signRules = "";
        String sign;

        if (request.reqtype.equals(RequestType.LOGIN))
            signRules = request.reqtype + "|" + request.username + "|" + request.password + "|" + request.version + "|" + request.partnercode;
        else if (request.reqtype.equals(RequestType.LOGOUT))
            signRules = request.reqtype + "|" + request.sessionid;
        else if (request.reqtype.equals(RequestType.CHANGE_PASSWORD))
            signRules = request.reqtype + "|" + request.sessionid + "|" + request.password + "|" + request.new_pass;
        else if (request.reqtype.equals(RequestType.BALANCE))
            signRules = request.reqtype + "|" + request.sessionid;
        else if (request.reqtype.equals(RequestType.TOPUP))
            signRules = request.reqtype + "|" + request.sessionid + "|" + request.product_type + "|" + request.topup_account + "|" + request.amount;
        else if (request.reqtype.equals(RequestType.POSTPAID))
            signRules = request.reqtype + "|" + request.sessionid + "|" + request.product_type + "|" + request.topup_account + "|" + request.amount;
        else if (request.reqtype.equals(RequestType.PREPAID))
            signRules = request.reqtype + "|" + request.sessionid + "|" + request.product_type + "|" + request.quantity;
        else
            signRules = request.reqtype + "|" + request.sessionid;

        sign = GetMD5Hash(signRules);

        return sign;
    }

    @SuppressWarnings("restriction")
    public String base64Encode(String inputString) {
        String result = "";
        BASE64Encoder encoder = new BASE64Encoder();
        //Encoder encoder = Base64.getEncoder();

        try {
            byte[] byteArray = inputString.getBytes("UTF-8");
            //result = encoder.encodeToString(byteArray);
            result = encoder.encodeBuffer(byteArray);
        } catch (Exception ex) {

        }

        result = result.replaceAll("\r\n", "");
        return result;
    }

    public String base64Decode(String inputString) {
        String result = "";
        BASE64Decoder decoder = new BASE64Decoder();
        // Decoder decoder = Base64.getDecoder();

        try {
            byte[] byteArray = inputString.getBytes("UTF-8");
            // byteArray = decoder.decode(inputString);
            byteArray = decoder.decodeBuffer(inputString);
            result = new String(byteArray);
        } catch (Exception ex) {

        }
        return result;
    }

    public String About() throws ServiceException, RemoteException {
        
        return soap.about();
    }

    public String Echo() throws ServiceException, RemoteException {
        
        return soap.echo();
    }

    public String Login() throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.LOGIN;
        request.username = username;
        request.password = GetMD5Hash(password);
        request.version = "3.0.1.5";
        request.appid = "partner";
        request.partnercode = partner_code;
        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        
        return result;
    }

    public String Logout(String sessionid) throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.LOGOUT;
        request.sessionid = sessionid;
        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        return result;
    }

    public String Prepaid(String sessionid, String product_type, int quantity) throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.PREPAID;
        request.sessionid = sessionid;
        request.product_type = product_type;
        request.quantity = quantity + "";

        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        return result;
    }

    public String Topup(String sessionid, String product_type, String topup_account, int topup_value, String requestId) throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.TOPUP;
        request.sessionid = sessionid;
        request.product_type = product_type;
        request.topup_account = topup_account;
        request.amount = topup_value + "";
        request.requestid = requestId;
        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        return result;
    }

    public String Postpaid(String sessionid, String product_type, String topup_account, int topup_value) throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.POSTPAID;
        request.sessionid = sessionid;
        request.product_type = product_type;
        request.topup_account = topup_account;
        request.amount = topup_value + "";

        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        return result;
    }

    public String GetTelco(String sessionid, String topup_account) throws ServiceException, RemoteException, JAXBException {
        Request request;
        String result;

        request = new Request();
        request.reqtype = RequestType.TELCO;
        request.sessionid = sessionid;
        request.topup_account = topup_account;
        //request.amount = topup_value+"";

        request.sign = Sign(request);

        result = soap.userRequest(base64Encode(request.toXMLString()));
        result = base64Decode(result);
        return result;
    }


}
