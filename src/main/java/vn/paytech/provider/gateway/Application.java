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
		
		String[] customerList = new String[] {"PB18020033276","PB18020035215","PB18020006011","PB18020019595","PB03030001834","PB03030001872","PB03030001875","PB03030001823","PB03030001871","PB03030001840","PB03030019805","PB03030020773","PB03030001841","PB03030021823","PB03030039747","PB03030001848","PB03030001847","PB03030001849","PB03030001831","PB03030025059","PB03030001832","PB03030035256","PB03030001853","PB03030035253","PB18020034636","PB18020005951","PB18020033797","PB18020032114","PB18020038071","PB18020013329","PB03030023720","PB03030024759","PB03030036427","PB03030001793","PB03030032818","PB03030027515","PB03030002194","PB03030001794","PB03030011000","PB03040053995","PB03040010130","PB03040010132","PB03040010133","PB03040010135","PB03040029277","PB03040010154","PB03040022616","PB03040022955","PB03040010159","PB03040010161","PB03040010162","PB03040010163","PB03040010179","PB03040047578","PB03040010164","PB03040010165","PB03040017011","PB03040034901","PB03040010168","PB03040034900","PB03040026258","PB03040010185","PB03040025109","PB03040056268","PB03040042274","PB03040038533","PB03040030882","PB03040054949","PB03040030883","PB03040046911","PB03040030884","PB03040036843","PB03040030895","PB03040030886","PB03040057160","PB03040030896","PB03040030897","PB03040047686","PB03040051448","PB03040037413","PB03040017007","PB03030028830","PB03030004153","PB03030028913","PB03030004157","PB03030004158","PB03030039570","PB03030015049","PB03030042218","PB03030042217","PB03030040522","PB03030040523","PB03030011446","PB03030004175","PB03030004195","PB03030019570","PB03030030971","PB03030004200","PB03030030220","PB03030004201","PB03030033490","PB03030019836","PB03030041356","PB03020003710","PB03020006151","PB19050032452","PB03030018021","PB03030024031","PB03040004903","PB03040004911","PB19050012278","PB19050009170","PB19050008375","PB19050008360","PB19050027229","PB19050008349","PB19050008350","PB19050008366","PB19050008376","PB19050008357","PB19050008354","PB19050010174","PB19050011498","PB19050011120","PB19050008351","PB19050008348","PB03040016974","PB03040053496","PB03040039641","PB03040008000","PB03050002608","PB03050002615","PB03050002694","PB03050069119","PB19030042152","PB19050029210","PB03090011661","PB03090002113","PB03090006584","PB03090013517","PB03090002364","PB03030009112","PB03030018943","PB03030019010","PB03030018948","PB03030019013","PB03030020017","PB03030018955","PB03030019056","PB03030018981","PB03030034322","PB03030021201","PB03030006607","PB03030034854","PB03030008896","PB03030034197","PB03030031149","PB03030033278","PB03030008887","PB03030027211","PB03030028812","PB03030017957","PB03030015020","PB03030003640","PB03030003632","PB03030027998","PB03030042608","PB03030033985","PB03030001466","PB03030001395","PB03030001396","PB03030001321","PB03030001475","PB03030036766","PB03030001401","PB03030038602","PB03030034849","PB03030026042","PB03030006408","PB03030006429","PB03040005860","PB19050035307","PB19050014024","PB19050013753","PB19050008305","PB19050025456","PB03020087640","PB03020044808","PB03020045132","PB03020044940","PB03020044750","PB03020070729","PB03040054864","PB03040051602","PB03040054619","PB03040012533","PB03040000936","PB03040012539","PB03040055917","PB03040012544","PB03040054099","PB03040052960","PB03040016017","PB03040016027","PB03040051779","PB03040056482","PB03040012588","PB03040038484","PB03040000872","PB03040000876","PB03040046004","PB03040012545","PB03040012549","PB03040057159","PB03040000871","PB03040000867","PB03040000874","PB03040051591","PB03030007852","PB03030027835","PB03030029026","PB03030023095","PB03030030423","PB03030007532","PB03030039849","PB03030007515","PB03030019646","PB03030007530","PB03030032286","PB03030009819","PB03030009816","PB03030042479","PB03030029146","PB03030009814","PB03030009815","PB03030037355","PB03030038726","PB03030020572","PB03030037677","PB03030040632","PB03030010878","PB03030033984","PB03030010410","PB03030038498","PB03030010863","PB03030041585","PB03030009875","PB03030012179","PB03030038253","PB03030009874","PB03030041956","PB03030009881","PB03030040962","PB03030041772","PB03030026007","PB03030038750","PB03030009883","PB03030031679","PB03030041391","PB03030009885","PB03030010882","PB03030010887","PB03030009889","PB03030009900","PB03030009893","PB03030009892","PB03030009896","PB03030036708","PB03030009895","PB03030022969","PB03030009825","PB03030036305","PB03030009827","PB03030031314","PB03030022938","PB03030009832","PB03030009833","PB03030009834","PB03030009837","PB03030038130","PB03030038413","PB03030015798","PB03030009838","PB03030009841","PB03030038897","PB03030028056","PB03030025984","PB03030009845","PB03030009846","PB03030027351","PB03030009848","PB03030009852","PB03030029819","PB03030009894","PB03030009851","PB03030043605","PB03030033993","PB03030028974","PB03030009856","PB03030009857","PB03030020716","PB03030009861","PB03030009866","PB03030034877","PB03030042093","PB03030009864","PB03030009863","PB03030000334","PB03040015476"};
		
		for (String customerId: customerList) {
			try {
				File folder = new File("C:\\Users\\PC\\Documents\\temp\\PEN");
		        String searchPattern = "v.p.p.g.provider.evn.EvnspcProvider:349 - approve request: <soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tem=\"http://tempuri.org/\" xmlns:arr=\"http://schemas.microsoft.com/2003/10/Serialization/Arrays\"><soapenv:Header/><soapenv:Body><tem:PayBillFeesByCustomerCode><tem:BankID>970482</tem:BankID><tem:CustomerCode>" + customerId;
		        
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
