package vn.paytech.provider.gateway;

import java.io.File;
import java.nio.file.Files;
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
//			test();
//		} catch (ParserConfigurationException e) {
//			e.printStackTrace();
//		}
	}
	
	private static void test() throws ParserConfigurationException {
		Logger log = LoggerFactory.getLogger(Application.class.getName());
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
		
		String[] customerList = new String[] {"PB03090012084","PB19050025276","PB03030018037","PB03030018021","PB03030024031","PB03030018834","PB03030018076","PB03030034570","PB03030008812","PD15000073216","PB03020008661","PB03020073563","PB03020076496","PB03020031726","PB03020042916","PB03020060582","PB03020063006","PB03020063002","PB03020008661","PB03020073563","PB03020076496","PB03020062916","PB03020031726","PB03020060166","PB03020007615","PB03030037803","PB03030037248","PB03030023910","PB03030023924","PB03030042109","PB03030037830","PB03030011433","PB03030023904","PB03030024670","PB03030042264","PB03030022994","PB03030032270","PB03030037220","PB03030037378","PB03030040743","PB03030031533","PB03030011310","PB03030023869","PB03030023950","PB03030042881","PB03030011297","PB03030011333","PB03030023955","PB03030011298","PB03030042220","PB03030033848","PB03030033293","PB03030040961","PB03030011229","PB03030030322","PB03030037653","PB03030029478","PB03030040026","PB19050027836","PB19050024435","PB19050024431","PB19050013745","PB19050009122","PB19050029535","PB19050021205","PB19050008804","PB19050034612","PB19050008803","PB19050008253","PB19050026767","PB19050013712","PB19050013223","PB19050020042","PB19050008237","PB19050037392","PB19050037427","PB19050037420","PB19050037420","PB19050037422","PB19050037480","PB19050008809","PB19050034600","PB19050013811","PB19050014063","PB19050007825","PB19050007829","PB19050007838","PB19050007840","PB19050007849","PB19050027748","PB19050007850","PB19050010739","PB19050007852","PB19050007848","PB19050007854","PB19050022498","PB03060052412","PB03060050749","PB03060048521","PB03060042720","PB03060000406","PB03060000337","PB03060042983","PB03060058347","PB03060000402","PB03060043818","PB03060025958","PB03060051525","PB03060050540","PB03060030089","PB03060038092","PB03060033132","PB03060049197","PB03060033103","PB03060042026","PB03060036214","PB03060005944","PB03060049006","PB03060045562","PB03060006069","PB03060040305","PB03030039166","PB03030000986","PB03030000965","PB03030000977","PB03030018641","PB03030000979","PB03030000964","PB03030030675","PB03030000978","PB03030000989","PB03030000994","PB03030033989","PB03030000984","PB03030000990","PB03030000980","PB03030001009","PB03030000981","PB03030000906","PB03030000907","PB03030000543","PB03030000969","PB03030000562","PB03030000556","PB03030000564","PB03030000563","PB03030000565","PB03030000828","PB03030000561","PB03030031900","PB03030000568","PB03030000831","PB03030000569","PB03030014285","PB03030000832","PB03030000570","PB03030000837","PB03030000797","PB03030000584","PB03030000585","PB03030000844","PB03030000588","PB03030000589","PB03030000841","PB03030000840","PB03030000592","PB03030000593","PB03030000847","PB03030033440","PB03030000848","PB03030000518","PB03030000519","PB03030000937","PB03030000522","PB03030000849","PB03030000754","PB03030030039","PB03030033114","PB03030029820","PB03030000695","PB03030000694","PB03030001029","PB03030000982","PB03020080578","PB03020086698","PB03020005271","PB03020052176","PB03020087314","PB03060006422","PB03060023855","PB03060006727","PB03060038417","PB19050036059","PB19050030285","PB03060006730","PB03060006581","PB03060006799","PB03060013556","PB19050030332","PB19050030255","PB19050030394","PB19050036884","PB03040000965","PB03040000778","PB03040000779","PB03040000759","PB03040000954","PB03040016016","PB03040014932","PB03040028396","PB03060020921","PB03060006127","PB03060006601","PB03060019391","PB03040016016","PB19050035307","PB19050014024","PB19050013753","PB03030029411","PB03030033056","PB03030009052","PB03030007783","PB03030023054","PB03030024933","PB19050008305","PB19050025456","PB19050000652","PB03020087640","PB03020044808","PB03020045132","PB03020044963","PB03020044940","PB03020044750","PB03020070729","PB03020051153","PB03020068602","PB03020025084","PB03020010683","PB03020010693","PB03020039848","PB03020010665","PB03020010817","PB03020010606","PB03020010673","PB03020010674","PB03020042448","PB03020063449","PB03020038127","PB03020063276","PB03020010731","PB03020010737","PB03020010734","PB03020010740","PB03020010820","PB03020039294","PB03020009905","PB03040054864","PB03040051602","PB03040054619","PB03040012533","PB03040000936","PB03040012539","PB03040055917","PB03040012544","PB03040054099","PB03040052960","PB03040016017","PB03040016027","PB03040051779","PB03040056482","PB03040012588","PB03040038484","PB03040000872","PB03040000876","PB03040046004","PB03040012545","PB03040012549","PB03040057159","PB03040000871","PB03040000867","PB03040000874","PB03040051591","PD18007195939","PB19050012316","PD0600T080831","PB03030007495","PB03030007842","PB03030033282","PB03030007852","PB03030007503","PB03030027835","PB03030029026","PB03030023095","PB03030030423","PB03030007532","PB03030039849","PB03030007515","PB03030019646","PB03030007530","PB03030032286","PB03030007543","PB03030009819","PB03030009816","PB03030042479","PB03030029146","PB03030009814","PB03030009815","PB03030037355","PB03030038726","PB03030020572","PB03030037677","PB03030040632","PB03030010878","PB03030033984","PB03030010410","PB03030020569","PB03030038498","PB03030010863","PB03030041585","PB03030009875","PB03030012179","PB03030038253","PB03030009874","PB03030041956","PB03030009881","PB03030040962","PB03030041772","PB03030026007","PB03030038750","PB03030009883","PB03030031679","PB03030041391","PB03030009885","PB03030010882","PB03030010887","PB03030009889","PB03030009900","PB03030009893","PB03030009892","PB03030009896","PB03030036708","PB03030009895","PB03030022969","PB03030009825","PB03030036305","PB03030009827","PB03030031314","PB03030022938","PB03030009832","PB03030009833","PB03030009834","PB03030009837","PB03030038130","PB03030038413","PB03030015798","PB03030009838","PB03030009841","PB03030038897","PB03030028056","PB03030025984","PB03030009845","PB03030009846","PB03030027351","PB03030009848","PB03030009852","PB03030029819","PB03030009894","PB03030009851","PB03030043605","PB03030033993","PB03030028974","PB03030009856","PB03030009857","PB03030020716","PB03030009861","PB03030009866","PB03030034877","PB03030042093","PB03030009864","PB03030009863","PB03030000334","PB03030025265","PB03030005806","PB03090009291","PB03090008437","PB03090009295","PB03090009296","PB03090008588","PB03040015476","PB03040017863","PB03040001054","PB03040054723","PB03040038878","PB03040043067","PB03040002378","PB03040039191","PB03040002551","PE12000209995","PE09000026687","PE09000203935","PD21007793341","PC12HH0127306","PC12HH0839628","PC12HH0833891","PB19050030620"};
		
		for (String customerId: customerList) {
			try {
				File folder = new File("C:\\Users\\PC\\Documents\\temp\\PEN");
		        String searchPattern = "v.p.p.g.provider.evn.EvnspcProvider:293 - approve request: <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>970482</tem:BankID><tem:CustomerCode>" + customerId;
		        
		        for (File file : folder.listFiles()) {
		            int lineNumber = 1;
		            List<String> lines = Files.readAllLines(file.toPath());
		            for (String line : lines) {
		                if (line.contains(searchPattern)) {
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
