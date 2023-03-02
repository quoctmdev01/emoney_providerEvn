package vn.paytech.provider.gateway;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import lombok.Getter;
import lombok.Setter;
import vn.paytech.provider.gateway.provider.evn.EvnspcProvider;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import java.io.StringReader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.client.RestTemplate;


@SpringBootApplication(exclude= {UserDetailsServiceAutoConfiguration.class})
//@EnableFeignClients
@ComponentScan
@EnableJpaRepositories
@EnableAutoConfiguration
public class Application {
	
//	@Value("${redis.host}")
//    private String redisHost;
//
//    @Value("${redis.port}")
//    private int redisPort;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		
//		try {
//			test2();
//		} catch (ParserConfigurationException e) {
//			e.printStackTrace();
//		}
	}
	
	private static void test() throws ParserConfigurationException {
		Logger log = LoggerFactory.getLogger(Application.class.getName());
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
		
		String[] customerList = new String[] {"PB03030001321","PB03030001395","PB03030001396","PB03030001401","PB03030001466","PB03030001475","PB03030001793","PB03030001794","PB03030001823","PB03030001831","PB03030001832","PB03030001834","PB03030001840","PB03030001841","PB03030001847","PB03030001848","PB03030001849","PB03030001853","PB03030001871","PB03030001872","PB03030001875","PB03030002194","PB03030003640","PB03030006408","PB03030006429","PB03030006607","PB03030008887","PB03030009112","PB03030011000","PB03030015020","PB03030017957","PB03030018943","PB03030018955","PB03030018981","PB03030019013","PB03030019056","PB03030019805","PB03030020017","PB03030020773","PB03030021201","PB03030021823","PB03030023720","PB03030024759","PB03030025059","PB03030027211","PB03030027515","PB03030028812","PB03030031149","PB03030032818","PB03030033278","PB03030033985","PB03030034197","PB03030034322","PB03030034854","PB03030035253","PB03030035256","PB03030036427","PB03030036766","PB03030039747","PB03040010130","PB03040010132","PB03040010133","PB03040010135","PB03040010154","PB03040010159","PB03040010161","PB03040010162","PB03040010163","PB03040010164","PB03040010165","PB03040010168","PB03040010179","PB03040010185","PB03040017007","PB03040017011","PB03040022616","PB03040022955","PB03040025109","PB03040026258","PB03040029277","PB03040030882","PB03040030883","PB03040030884","PB03040030886","PB03040030895","PB03040030896","PB03040030897","PB03040034900","PB03040034901","PB03040036843","PB03040037413","PB03040038533","PB03040042274","PB03040046911","PB03040047686","PB03040051448","PB03040054949","PB03040056268","PB03040057160","PB19050008348","PB19050008349","PB19050008350","PB19050008351","PB19050008354","PB19050008357","PB19050008360","PB19050008366","PB19050008375","PB19050008376","PB19050009170","PB19050010174","PB19050011120","PB19050011498","PB19050012278","PB19050027229","PB19050029210","PB19050030620","PB19050032452"};
		
		for (String customerId: customerList) {
			try {
				File folder = new File("C:\\Users\\PC\\Documents\\temp\\PEN");
		        String searchPattern1 = "v.p.p.g.provider.evn.EvnspcProvider:293 - approve request: <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>970482</tem:BankID><tem:CustomerCode>" + customerId;
		        String searchPattern2 = "v.p.p.g.provider.evn.EvnspcProvider:349 - approve request: <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>970482</tem:BankID><tem:CustomerCode>" + customerId;
		        
		        for (File file : folder.listFiles()) {
		            int lineNumber = 1;
		            List<String> lines = Files.readAllLines(file.toPath());
		            for (String line : lines) {
		                if (line.contains(searchPattern1) || line.contains(searchPattern2)) {
	                		String xml = getXml(lines.get(lineNumber-1));
	                		String traceId = getTraceId(lines.get(lineNumber-1));
//	                		System.out.println(traceId);
	                		int lineNumber2 = 1;
	                		String invoiceId = "";
	                		for (String line2 : lines) {
	                			if (line2.contains(traceId) && line2.contains("v.p.p.gateway.transaction.EvnAction:114 - customerId " + customerId)) {
	                				invoiceId = getInvoiceId(lines.get(lineNumber2-1));
	                				lineNumber2++;
	                				continue;
	                			}
	                			lineNumber2++;
	                		}
	                		
	                		Document doc = builder.parse(new InputSource(new StringReader(xml)));
	                		
	                		RequestSpc requestSpc = getXmlObject(doc);
	                		
	                		System.out.println(invoiceId + "," + customerId + "," + requestSpc.getTransactionCode() + "," + requestSpc.getBillCode());
		                }
		                lineNumber++;
		            }
		        }
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("END!!!");
	}
	
	private static void test2() throws ParserConfigurationException {
		Logger log = LoggerFactory.getLogger(Application.class.getName());
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
		
		String[] customerList = new String[] {"PB03030001321","PB03030001395","PB03030001396","PB03030001401","PB03030001466","PB03030001475","PB03030001793","PB03030001794","PB03030001823","PB03030001831","PB03030001832","PB03030001834","PB03030001840","PB03030001841","PB03030001847","PB03030001848","PB03030001849","PB03030001853","PB03030001871","PB03030001872","PB03030001875","PB03030002194","PB03030003640","PB03030006408","PB03030006429","PB03030006607","PB03030008887","PB03030009112","PB03030011000","PB03030015020","PB03030017957","PB03030018943","PB03030018955","PB03030018981","PB03030019013","PB03030019056","PB03030019805","PB03030020017","PB03030020773","PB03030021201","PB03030021823","PB03030023720","PB03030024759","PB03030025059","PB03030027211","PB03030027515","PB03030028812","PB03030031149","PB03030032818","PB03030033278","PB03030033985","PB03030034197","PB03030034322","PB03030034854","PB03030035253","PB03030035256","PB03030036427","PB03030036766","PB03030039747","PB03040010130","PB03040010132","PB03040010133","PB03040010135","PB03040010154","PB03040010159","PB03040010161","PB03040010162","PB03040010163","PB03040010164","PB03040010165","PB03040010168","PB03040010179","PB03040010185","PB03040017007","PB03040017011","PB03040022616","PB03040022955","PB03040025109","PB03040026258","PB03040029277","PB03040030882","PB03040030883","PB03040030884","PB03040030886","PB03040030895","PB03040030896","PB03040030897","PB03040034900","PB03040034901","PB03040036843","PB03040037413","PB03040038533","PB03040042274","PB03040046911","PB03040047686","PB03040051448","PB03040054949","PB03040056268","PB03040057160","PB19050008348","PB19050008349","PB19050008350","PB19050008351","PB19050008354","PB19050008357","PB19050008360","PB19050008366","PB19050008375","PB19050008376","PB19050009170","PB19050010174","PB19050011120","PB19050011498","PB19050012278","PB19050027229","PB19050029210","PB19050030620","PB19050032452"};
		
		for (String customerId: customerList) {
			try {
				File folder = new File("C:\\Users\\PC\\Documents\\temp\\PEN");
		        String searchPattern1 = "v.p.p.g.provider.evn.EvnspcProvider:176 - authorize request: <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\"><soapenv:Header/><soapenv:Body><tem:GetCustomerFeeInfo><!--Optional:--><tem:BankID>970482</tem:BankID><!--Optional:--><tem:CustomerCode>" + customerId;
		        
		        for (File file : folder.listFiles()) {
		            int lineNumber = 1;
		            List<String> lines = Files.readAllLines(file.toPath());
		            for (String line : lines) {
		                if (line.contains(searchPattern1)) {
//	                		String xml = getXml(lines.get(lineNumber-1));
	                		String traceId = getTraceId(lines.get(lineNumber-1));
//	                		System.out.println(traceId);
	                		int lineNumber2 = 1;
	                		List<String> listTraceFailed = new ArrayList<>();
	                		String invoiceId = "";
	                		for (String line2 : lines) {
	                			if (line2.contains(traceId) && line2.contains("v.p.p.g.provider.evn.EvnspcProvider:245 - Failed to connect to")) {
//	                				invoiceId = getInvoiceId2(lines.get(lineNumber2-1));
	                				listTraceFailed.add(traceId);
	                				 int lineNumber3 = 1;
	                				for(String line3 : lines ) {
	                					if (line3.contains(traceId) && line3.contains("v.p.p.gateway.transaction.EvnAction:79 - authorize")) {
	                						invoiceId = getInvoiceId2(lines.get(lineNumber3-1));
	                					}
	                					lineNumber3++;
	                				}
	                				System.out.println(invoiceId + "," + customerId + ",update provider_gw_schema.invoice set ref_id = 'IN1095542868120773TEST' where id = '" + invoiceId + "';");
	                				lineNumber2++;
	                				continue;
	                			}
	                			lineNumber2++;
	                		}
	                		
	                		
//	                		Document doc = builder.parse(new InputSource(new StringReader(xml)));
//	                		
//	                		RequestSpc requestSpc = getXmlObject(doc);
	                		
//	                		System.out.println(invoiceId + "," + customerId + ",update provider_gw_schema.invoice set ref_id = 'IN1095542868120773TEST' where id = '" + invoiceId + "';");
		                }
		                lineNumber++;
		            }
		        }
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("END!!!");
	}
	
	private static String getInvoiceId2(String lineTxt) {
		String[] lineAr = lineTxt.split("v.p.p.gateway.transaction.EvnAction:79 - authorize \\[id=");
		
//		System.out.println(lineAr[1].replace("]", ""));
		
		return lineAr[1].replace("]", "");
	}

	private static String getInvoiceId(String lineTxt) {
		String[] lineAr = lineTxt.split("start approve invoice: \\[id=");
		
//		System.out.println(lineAr[1].replace("]", ""));
		
		return lineAr[1].replace("]", "");
	}

	private static String getTraceId(String lineTxt) {
		String[] lineAr = lineTxt.split("]");
		
		String[] line0Ar = lineAr[0].split("\\[");
		
		String[] traceAr = line0Ar[1].split(", ");
		
//		System.out.println(traceAr[0]);
		
		return traceAr[1];
	}

	private static String getXml(String lineTxt) {
		String[] lineAr = lineTxt.split("approve request: ");
		return lineAr[1];
	}
	
	private static RequestSpc getXmlObject(Document doc) {
		NodeList transactionCodeNodeList = doc.getElementsByTagName("tem:TransactionCode");
        Element transactionCodeElement = (Element) transactionCodeNodeList.item(0);
        String transactionCode = transactionCodeElement.getElementsByTagName("arr:string").item(0).getTextContent();
        
        NodeList billCodeNodeList = doc.getElementsByTagName("tem:BillCodes");
        Element billCodeElement = (Element) billCodeNodeList.item(0);
        String billCode = billCodeElement.getElementsByTagName("arr:string").item(0).getTextContent();
        
        NodeList amountNodeList = doc.getElementsByTagName("tem:Amount");
        Element amountElement = (Element) amountNodeList.item(0);
        String amount = amountElement.getElementsByTagName("arr:long").item(0).getTextContent();
        
        return new RequestSpc(transactionCode, billCode, amount);
	}
	
	@Getter
	@Setter
	private static class RequestSpc {
		String traceId;
		String transactionCode;
		String billCode;
		String amount;
		
		public RequestSpc(String transactionCode, String billCode, String amount) {
			this.transactionCode = transactionCode;
			this.billCode = billCode;
			this.amount = amount;
		}
	}

	@Bean
	public RestTemplate getRestTemplate() {
		return new RestTemplate();
	}

	
//	@Bean
//	JedisConnectionFactory jedisConnectionFactory() {
//	    RedisStandaloneConfiguration config = new RedisStandaloneConfiguration(redisHost, redisPort);
//	    //config.setPassword(RedisPassword.of("yourRedisPasswordIfAny"));
//	    return new JedisConnectionFactory(config);
//	}
//	
//
//	@Bean
//	@Primary
//	public RedisTemplate<String, Object> redisTemplate() {
//		RedisTemplate<String, Object> template = new RedisTemplate<String, Object>();
//		template.setConnectionFactory(jedisConnectionFactory());
//		return template;
//	}
}
