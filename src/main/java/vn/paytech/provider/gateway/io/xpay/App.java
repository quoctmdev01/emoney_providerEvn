//package vn.paytech.provider.xpay;
//
//import java.io.IOException;
//import javax.xml.bind.JAXBException;
//import javax.xml.parsers.ParserConfigurationException;
//import javax.xml.rpc.ServiceException;
//import org.xml.sax.SAXException;
//
///**
// * Hello world!
// *
// */
//public class App 
//{
//    public static void main( String[] args ) throws ServiceException, SAXException, IOException, ParserConfigurationException, JAXBException
//    {
//    	XPAYProcess xpay = new XPAYProcess();
//        System.out.println( "XPAY Process Examle !" );
//        String st, result, sessionid;
//        Response response;
//        
//        //st = xpay.About();
//        //System.out.println(st);
//
//        //st = xpay.Echo();
//        //System.out.println(st);
//        
//        // Login
//        result = xpay.Login();
//        System.out.println("Response : " + result);
//        response = new Response(result);
//        sessionid = response.sessionid;
//        System.out.println("state=" + response.state + "; message=" + response.message + "; sessionid=" + sessionid);
//        
//        // Prepaid
//        /*
//        result = xpay.Prepaid(sessionid, "VTEL0010", 2);
//        System.out.println("Response : " + result);
//        response = new Response(result);
//        System.out.println("state=" + response.state + "; message=" + response.message + "; trace=" + response.tracenumber);
//        if (response.state.equals("0"))
//        {
//		    if (response._products != null)
//		    {
//		    	for (int i=0; i<response._products.product.size(); i++)
//		    	{
//		    		Product pp = response._products.product.get(i);
//		    		System.out.println("Prepaid[" + i + "] serial=" + pp.serial + "; code=" + pp.code + "; expdate=" + pp.expdate);
//		    	}
//		    }
//        }
//        */
//
//        // Topup
//        result = xpay.Topup(sessionid, "VINA", "0913567999", 10000);
//        System.out.println("Response : " + result);
//        response = new Response(result);
//        System.out.println("state=" + response.state + "; message=" + response.message + "; trace=" + response.tracenumber);
//
//        // Pospaid
//        result = xpay.Postpaid(sessionid, "VINA", "0913567999", 10000);
//        System.out.println("Response : " + result);
//        response = new Response(result);
//        System.out.println("state=" + response.state + "; message=" + response.message + "; trace=" + response.tracenumber);
//
//        // Logout
//        result = xpay.Logout(sessionid);
//        System.out.println("Response : " + result);
//        response = new Response(result);
//        System.out.println("state=" + response.state + "; message=" + response.message);
//    }
//}
