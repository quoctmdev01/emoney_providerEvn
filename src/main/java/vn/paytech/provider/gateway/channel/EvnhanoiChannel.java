package vn.paytech.provider.gateway.channel;

import javax.annotation.PostConstruct;
import javax.xml.rpc.ServiceException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.JConstants;
import vn.paytech.provider.gateway.config.LoggingInterceptor;
import vn.paytech.provider.gateway.io.evnhn.BaseRequest;
import vn.paytech.provider.gateway.io.evnhn.BaseResponse;
import vn.paytech.provider.gateway.io.evnhn.BillDetailDataResponse;
import vn.paytech.provider.gateway.io.evnhn.BillDetailRequest;
import vn.paytech.provider.gateway.io.evnhn.BillDetailResponse;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentDataResponse;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentRequest;
import vn.paytech.provider.gateway.io.evnhn.DailyPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentDataResponse;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentRequest;
import vn.paytech.provider.gateway.io.evnhn.DoPaymentResponse;
import vn.paytech.provider.gateway.io.evnhn.GetBillDataResponse;
import vn.paytech.provider.gateway.io.evnhn.GetBillRequest;
import vn.paytech.provider.gateway.io.evnhn.GetBillResponse;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeRequest;
import vn.paytech.provider.gateway.io.evnhn.GuaranteeResponse;
import vn.paytech.provider.gateway.io.evnhn.RevertRequest;
import vn.paytech.provider.gateway.io.evnhn.RevertResponse;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerDataResponse;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerRequest;
import vn.paytech.provider.gateway.io.evnhn.SearchCustomerResponse;
import vn.paytech.provider.gateway.utils.DateUtils;
import vn.paytech.provider.gateway.utils.Utils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Component
@Scope("prototype")
@Slf4j
@RefreshScope
public class EvnhanoiChannel extends CoreChannel {
	@Value("${evnhn_v2.baseUrl}")
	private String baseUrl;
	
	@Value("${evnhn_v2.apiAccId}")
	private int apiAccId;
	
	@Value("${evnhn_v2.apiKey}")
	private String apiKey;
	
	@Value("${evnhn_v2.bankCode}")
	private String bankCode;
	
	@PostConstruct
	public void init() {
		log.info("init evnhanoi channel!");
	}
	
	private String getMgrCodeByCustCode(String custCode) {
		String mgrCode = custCode.substring(0, 4) + "00";
		return mgrCode;
	}
	
	public SearchCustomerResponse searchCustomer(String custName, String custCode, String custAddress, String custSogcs, int maxResult) throws JsonMappingException, JsonProcessingException {
		// setup testcase
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000060":
				List<SearchCustomerDataResponse> data = new ArrayList<>();
				String src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000060\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				SearchCustomerResponse resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000101":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000101\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000100":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000100\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000005":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000005\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000009":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000009\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD29007366726":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD29007366726\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000006":
				data = new ArrayList<>();
				src = "{\"time\":1681438286029,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"4OOMKu18gvcSkQPsmOKKbQtk1X3BaSa/9/QROJZs8a5KY41Koktr11HlF6cnsmekz+0K8Q7EdPsvFsniqJy1LQ==\",\"data\":[{\"custCode\":\"PD01000000006\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
						
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD080080204":
				src = "{\"time\":1681444182061,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"UyURS/B20tCbgbVr+aCGPxnYDT+FMynGv1gGbenFw7zu1Jov/8S6PFtGS1WJyzvJMmoogRnYrMJTojifh1RK/g==\",\"data\":[{\"custCode\":\"PD080080204\",\"custName\":\"Công Ty TNHH Một Thành Viên Đầu Tư Phát Triển Thủy Lợi Hà Nội\",\"custAddress\":\"Thôn Cổ Dương, xã Tiên Dương, huyện Đông Anh, Thành Phố Hà Nội, Việt Nam.\",\"custSogcs\":\"D08826911\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD18007255149":
				src = "{\"time\":1681782426688,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"s4w/OIXi+69HD68wxXRHfI5Ja4PnxrM09AJNOysgdZnAELobnh/zqYV7h9I1li5bX+bi8FxabS8MCsGuIIIh3Q==\",\"data\":[{\"custCode\":\"PD18007255149\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\"}]}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD11000038042":
				src = "{" + 
						"  \"time\" : 1682302394407," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"VTbb3vgRa5oLt+M0nSzQexafZhxg0+W1O+igE2TQ2F96DYKlPMtCBGep70u+3XniUN157dZEVH2N/odqZU8rUg==\"," + 
						"  \"data\" : [ {" + 
						"    \"custCode\" : \"PD11000038042\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD11931\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD23008161337":
				src = "{" + 
						"  \"time\" : 1682302880064," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"J5hilnrW9xKJzy4y5jpGwrPG0kMpQ2fcGHHcXBKqfchzQ5C4mUBpfQ6+mGEVGH321Nx//Onz+me4py7+FwJMPw==\"," + 
						"  \"data\" : [ {" + 
						"    \"custCode\" : \"PD23008161337\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD27007685885":
				src = "{\r\n" + 
						"  \"time\" : 1682305664824,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"6TjWUkH41y2BxnwN4PrR6psMTlfdXXG0qTvkEGiS7UfVQuzjHsTW1Lb9Pt4nv+PQi6O0npZuyOcBDgds2BSGEg==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"custCode\" : \"PD27007685885\",\r\n" + 
						"    \"custName\" : \"Công Ty Môi Trường Đô Thị Xuân Mai\",\r\n" + 
						"    \"custAddress\" : \"Khu Đồng Vai, Thị trấn Xuân Mai, Huyện Chương Mỹ, thành phố Hà Nội, Việt Nam\",\r\n" + 
						"    \"custSogcs\" : \"D27815811\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD14000151173":
				src = "{\r\n" + 
						"  \"time\" : 1682308142961,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"SJaT40q0nB9AedGHPRtHKq6wV/FCVWr+IliX7dOv1C0OqdG+KG9ThAXH0IkELtOWbxsLe8GjtnX20dt4bqnflw==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"custCode\" : \"PD14000151173\",\r\n" + 
						"    \"custName\" : \"Nguyễn Văn Hùng\",\r\n" + 
						"    \"custAddress\" : \"P608 CT19A8 KĐT Việt Hưng, P.Giang Biên, Q.Long Biên\",\r\n" + 
						"    \"custSogcs\" : \"PD1427314\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD1100T036623":
				src="{\r\n" + 
						"  \"time\" : 1682646152631,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"mp5zdZ+3KZ1+Azh9Cmry/dbgmkuI85ITbTm+VfpIFWYmkw5ExD4mBPCgeKxCCC3Bzi90EPv/7x4uYH38J+cUtQ==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"custCode\" : \"PD1100T036623\",\r\n" + 
						"    \"custName\" : \"Vũ Quang Chiến\",\r\n" + 
						"    \"custAddress\" : \"105a Tổ 29 B11 Khương Trung\",\r\n" + 
						"    \"custSogcs\" : \"PD1150110\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000063":
			case "PD01000000010":
			case "PD02000000000":
			case "PD02000000001":
			case "PD01000000064":
			case "PD01000000065":
			case "PD01000000066":
			case "PD01000000067":
			case "PD01000000068":
			case "PD01000000069":
			case "PD01000000070":
			case "PD01000000071":
			case "PD01000000072":
			case "PD01000000073":
			case "PD01000000074":
			case "PD01000000075":
			case "PD01000000076":
			case "PD01000000077":
			case "PD01000000078":
			case "PD01000000079":
			case "PD01000000080":
			case "PD01000000081":
			case "PD01000000082":
			case "PD01000000083":
			case "PD01000000084":
			case "PD01000000085":
			case "PD01000000086":
			case "PD01000000087":
			case "PD01000000088":
			case "PD01000000089":
			case "PD01000000090":
			case "PD01000000091":
			case "PD01000000092":
			case "PD01000000093":
			case "PD01000000094":
			case "PD01000000095":
			case "PD01000000160":
			case "PD01000000161":
			case "PD01000000162":
			case "PD01000000163":
			case "PD01000000164":
			case "PD01000000165":
			case "PD01000000166":
			case "PD01000000167":
			case "PD01000000168":
			case "PD01000000169":
			case "PD29090001":
				
			case "PD01000000170":
			case "PD01000000171":
			case "PD01000000172":
			case "PD01000000173":
			case "PD01000000174":
			case "PD01000000175":
			case "PD01000000176":
				
			case "PD08001357935":
			case "PD1200T448501":
				src="{\r\n" + 
						"  \"time\" : 1682646152631,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"mp5zdZ+3KZ1+Azh9Cmry/dbgmkuI85ITbTm+VfpIFWYmkw5ExD4mBPCgeKxCCC3Bzi90EPv/7x4uYH38J+cUtQ==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"custCode\" : \""+custCode+"\",\r\n" + 
						"    \"custName\" : \"Vũ Quang Chiến\",\r\n" + 
						"    \"custAddress\" : \"105a Tổ 29 B11 Khương Trung\",\r\n" + 
						"    \"custSogcs\" : \"PD0150110\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, SearchCustomerResponse.class);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			
				
			case "PD06009999999":
			case "PD01000000001":
			case "PD01000000011":
			case "PD01000000012":
			case "PD01000000013":
			case "PD01000000014":
			case "PD01000000015":
			case "PD01000000016":
			case "PD01000000017":
			case "PD01000000018":
			case "PD01000000019":
			case "PD01000000020":
			case "PD01000000021":
			case "PD01000000022":
			case "PD01000000023":
			case "PD01000000024":
			case "PD01000000025":
			case "PD01000000026":
			case "PD01000000027":
			case "PD01000000028":
			case "PD01000000029":
			case "PD01000000030":
			case "PD01000000031":
			case "PD01000000032":
			case "PD01000000033":
			case "PD01000000034":
			case "PD01000000035":
			case "PD01000000036":
			case "PD01000000037":
			case "PD01000000038":
			case "PD01000000039":
			case "PD01000000040":
			case "PD01000000041":
			case "PD01000000042":
			case "PD01000000043":
			case "PD01000000044":
			case "PD01000000045":
			case "PD01000000046":
			case "PD01000000047":
			case "PD01000000048":
			case "PD01000000049":
			case "PD01000000050":
			case "PD01000000051":
			case "PD01000000052":
			case "PD01000000053":
			case "PD01000000054":
			case "PD01000000055":
			case "PD01000000056":
			case "PD01000000057":
			case "PD01000000058":
//			default:
				resp = new SearchCustomerResponse();
				data = new ArrayList<>();
				SearchCustomerDataResponse searchCustomerDataResponse1 = new SearchCustomerDataResponse();
				searchCustomerDataResponse1.setCustName("KH Test " + custCode);
				searchCustomerDataResponse1.setCustAddress("Addresst test " + custCode);
				searchCustomerDataResponse1.setCustCode(custCode);
				searchCustomerDataResponse1.setCustSogcs("123");
				
				data.add(searchCustomerDataResponse1);
				
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				
				return resp;
			
			default:
//				custCode = "PD08000013186";
				break;
			}
			
		}
		
		SearchCustomerRequest request = new SearchCustomerRequest();
		// Set BaseRequest properties
//		request.setTime(System.currentTimeMillis());
//        request.setApiAccId(apiAccId);
        
        request.setCustName(custName);
        request.setCustCode(custCode);
        request.setCustAddress(custAddress);
        request.setCustSogcs(custSogcs);
        request.setMaxResult(maxResult);
        
        
        String url = baseUrl + "/ws/evnpg/3.0/customers";
        
        SearchCustomerResponse response = requestEvnHanoi(HttpMethod.POST, SearchCustomerRequest.class, request, SearchCustomerResponse.class, url, true);
        
        return response;
	}
	
	public GetBillResponse getBill(String custCode) throws JsonProcessingException {
		if(Utils.isNotProduct(env)) {
			GetBillResponse resp = new GetBillResponse();
			switch (custCode) {
			case "PD06000044026":
				String src = "{\"time\":1680677170743,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"gvL/Yl+ogs1HzxhImoYdpeQzpQyuWxzp5END1uqYAz99X7GtXJQzF+QUyJ1Wgy466wajZdkQlR7InoK7KWBtNw==\",\"data\":[{\"mgrCode\":\"PD0600\",\"custCode\":\"PD06000044026\",\"billId\":\"1289506166\",\"totalAmount\":\"1809700\",\"custName\":\"Ngô Văn Hùng\",\"custAddress\":\"Đội 2 Tả Thanh Oai Xã Tả Thanh Oai(cộtI.12.4)\",\"custSogcs\":\"PD0624212\",\"custType\":\"TD\",\"custPeriodDate\":\"11/10/2022 10/11/2022\",\"month\":\"11\",\"year\":\"2022\",\"period\":\"1\"}]}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000060":
				src = "{\"time\":1680677170743,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"gvL/Yl+ogs1HzxhImoYdpeQzpQyuWxzp5END1uqYAz99X7GtXJQzF+QUyJ1Wgy466wajZdkQlR7InoK7KWBtNw==\",\"data\":[{\"mgrCode\":\"PD0600\",\"custCode\":\"PD01000000060\",\"billId\":\"1289506166\",\"totalAmount\":\"1809700\",\"custName\":\"Ngô Văn Hùng\",\"custAddress\":\"Đội 2 Tả Thanh Oai Xã Tả Thanh Oai(cộtI.12.4)\",\"custSogcs\":\"PD0624212\",\"custType\":\"TD\",\"custPeriodDate\":\"11/10/2022 10/11/2022\",\"month\":\"11\",\"year\":\"2022\",\"period\":\"1\"}]}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000051":
				src = "{\"time\":1681282045576,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"z3Su6RaBbgZ0ley5sdybsTnhhMVjtdJ6ciEDwUdVADTTaFF4j6YweBmsfgjd8pJDife2i9zBf3ABjh4mo8jC6w==\",\"data\":[{\"mgrCode\":\"PD0800\",\"custCode\":\"" + custCode + "\",\"billId\":\"123123\",\"totalAmount\":\"977233\",\"custName\":\"Công Ty TNHH Một Thanh Viên Đầu Tư Phát Triển Thủy Lợi Hà Nội\",\"custAddress\":\"Thôn Cổ Dương, xã Tiên Dương, huyện Đông Anh, Thành Phố Hà Nội (Cột 26 TBA Vạn Lộc 2)\",\"custSogcs\":\"D08861711\",\"custType\":\"TD\",\"custPeriodDate\":\"12/07/2022 11/08/2022\",\"month\":\"8\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD0800\",\"custCode\":\""+custCode+"\",\"billId\":\"456456\",\"totalAmount\":\"41855\",\"custName\":\"Công Ty TNHH Một Thanh Viên Đầu Tư Phát Triển Thủy Lợi Hà Nội\",\"custAddress\":\"Thôn Cổ Dương, xã Tiên Dương, huyện Đông Anh, Thành Phố Hà Nội (Cột 26 TBA Vạn Lộc 2)\",\"custSogcs\":\"D08861711\",\"custType\":\"TD\",\"custPeriodDate\":\"12/08/2022 11/09/2022\",\"month\":\"9\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD0800\",\"custCode\":\""+custCode+"\",\"billId\":\"789789\",\"totalAmount\":\"851666\",\"custName\":\"Công Ty TNHH Một Thanh Viên Đầu Tư Phát Triển Thủy Lợi Hà Nội\",\"custAddress\":\"Thôn Cổ Dương, xã Tiên Dương, huyện Đông Anh, Thành Phố Hà Nội (Cột 26 TBA Vạn Lộc 2)\",\"custSogcs\":\"D08861711\",\"custType\":\"TD\",\"custPeriodDate\":\"12/09/2022 11/10/2022\",\"month\":\"10\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD0800\",\"custCode\":\""+custCode+"\",\"billId\":\"000000\",\"totalAmount\":\"194719\",\"custName\":\"Công Ty TNHH Một Thanh Viên Đầu Tư Phát Triển Thủy Lợi Hà Nội\",\"custAddress\":\"Thôn Cổ Dương, xã Tiên Dương, huyện Đông Anh, Thành Phố Hà Nội (Cột 26 TBA Vạn Lộc 2)\",\"custSogcs\":\"D08861711\",\"custType\":\"TD\",\"custPeriodDate\":\"12/10/2022 11/11/2022\",\"month\":\"11\",\"year\":\"2022\",\"period\":\"1\"}]}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD29007366726":
				src = "{\"time\":1681438286102,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"yNf2Me5Z4KUBJgT3Dcg/S3d1fDMeZcWXCEyk5a99bpEPYr735DycS/gj9Kw/Vzw0/4kkspM/9JpESkw1ebjbDw==\",\"data\":[{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"123123\",\"totalAmount\":\"817859\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"3\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"456456\",\"totalAmount\":\"867144\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"4\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"789789\",\"totalAmount\":\"1151217\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"5\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1273864526\",\"totalAmount\":\"1423631\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"6\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1276974267\",\"totalAmount\":\"3164417\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"7\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1280113203\",\"totalAmount\":\"2299294\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"11/07/2022 10/08/2022\",\"month\":\"8\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1283121042\",\"totalAmount\":\"1525729\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"11/08/2022 10/09/2022\",\"month\":\"9\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1286294301\",\"totalAmount\":\"1158176\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"11/09/2022 10/10/2022\",\"month\":\"10\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD2900\",\"custCode\":\"PD29007366726\",\"billId\":\"1289491746\",\"totalAmount\":\"909801\",\"custName\":\"Công ty T.N.H.H một thành viên đầu tư phát triển thủy lợi Sông Nhuệ\",\"custAddress\":\"Tầng 4, tầng 5 Tòa nhà 21 tầng New House Xa La, Khu đô thị Xa La, Phường Phúc La, quận Hà Đông, Thành phố Hà Nội\",\"custSogcs\":\"D29839111\",\"custType\":\"TD\",\"custPeriodDate\":\"11/10/2022 10/11/2022\",\"month\":\"11\",\"year\":\"2022\",\"period\":\"1\"}]}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD18007255149":
				src = "{\"time\":1681462332151,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"TaG+DCcw7WxNcAQtBE59LPzpCzy+bE2LSbZfz3Zx+9m2Ga7IlsizH8VDTsj33IJ3ukptpSZcdocPtkQevFilFA==\",\"data\":[{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"123123\",\"totalAmount\":\"43096838\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"5\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"456456\",\"totalAmount\":\"100308845\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"6\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"789789\",\"totalAmount\":\"34623936\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"\",\"month\":\"7\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"1281510585\",\"totalAmount\":\"27005357\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"30/07/2022 29/08/2022\",\"month\":\"8\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"1284592355\",\"totalAmount\":\"2607898\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"30/08/2022 29/09/2022\",\"month\":\"9\",\"year\":\"2022\",\"period\":\"1\"},{\"mgrCode\":\"PD1800\",\"custCode\":\"PD18007255149\",\"billId\":\"1287714437\",\"totalAmount\":\"11760250\",\"custName\":\"Công ty TNHH MTV đầu tư phát triển thủy lợi Sông Đáy\",\"custAddress\":\"Đường Lê Trọng Tấn, Phường Dương Nội, Quận Hà Đông, TP Hà Nội, VN\",\"custSogcs\":\"PD18911\",\"custType\":\"TD\",\"custPeriodDate\":\"30/09/2022 29/10/2022\",\"month\":\"10\",\"year\":\"2022\",\"period\":\"1\"}]}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000101":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000101\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000101\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"2\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD08001357935":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"029\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : []" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000100":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000100\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000100\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"2\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD080080204":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0800\"," + 
						"    \"custCode\" : \"PD080080204\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0800\"," + 
						"    \"custCode\" : \"PD080080204\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"2\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000052":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000052\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000052\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000010":
			case "PD01000000063":
			case "PD01000000064":
			case "PD01000000065":
			case "PD01000000066":
			case "PD01000000067":
			case "PD01000000068":
			case "PD01000000069":
			case "PD01000000070":
			case "PD01000000071":
			case "PD01000000072":
			case "PD01000000073":
			case "PD01000000074":
			case "PD01000000075":
			case "PD01000000076":
			case "PD01000000077":
			case "PD01000000078":
			case "PD01000000079":
			case "PD01000000080":
			case "PD01000000081":
			case "PD01000000082":
			case "PD01000000083":
			case "PD01000000084":
			case "PD01000000085":
			case "PD01000000086":
			case "PD01000000087":
			case "PD01000000088":
			case "PD01000000089":
			case "PD01000000091":
			case "PD01000000092":
			case "PD01000000095":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"2\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000090":
			case "PD1200T448501":
			
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD01000000093":
			case "PD01000000094":
			case "PD01000000163":
			case "PD01000000166":
				
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			
			case "PD01000000053":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000053\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000053\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000054":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000054\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000054\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000055":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000055\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000055\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000056":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000056\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000056\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000057":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000057\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000057\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000160":
			case "PD01000000161":
			case "PD01000000162":
			case "PD01000000164":
			case "PD01000000165":
			case "PD01000000167":
			case "PD01000000168":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"DC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000058":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000058\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD0100\"," + 
						"    \"custCode\" : \"PD01000000058\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"80928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD01931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD11000038042":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD1100\"," + 
						"    \"custCode\" : \"PD11000038042\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"281357280\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD11931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD1100\"," + 
						"    \"custCode\" : \"PD11000038042\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"344780928\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD11931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD23008161337":
				src = "{" + 
						"  \"time\" : 1682302880149," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"qY3RiGO2qmcAoXFMUWtPe2RjxlXv0poBlxQzFLN1Wf3cIBdLjcKCsXtYlZLbHwYicnRE/qeqEiIdtbL5oThSSA==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD23008161337\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"175909212\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD23008161337\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"65895120\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"2\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD23008161337\"," + 
						"    \"billId\" : \"789789\"," + 
						"    \"totalAmount\" : \"65895120\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD27007685885":
				src = "{\r\n" + 
						"  \"time\" : 1682305754183,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"Lek1urocUVOe5PhcN9MAQC3ybpsCyFeDOToxptkIpwIRqMqxjovOjSwOU8pvNsxD/g5RbkEGQEuigew/Vhd72w==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"mgrCode\" : \"PD2700\",\r\n" + 
						"    \"custCode\" : \"PD27007685885\",\r\n" + 
						"    \"billId\" : \"123123\",\r\n" + 
						"    \"totalAmount\" : \"6047447\",\r\n" + 
						"    \"custName\" : \"Công Ty Môi Trường Đô Thị Xuân Mai\",\r\n" + 
						"    \"custAddress\" : \"Khu Đồng Vai, Thị trấn Xuân Mai, Huyện Chương Mỹ, thành phố Hà Nội, Việt Nam\",\r\n" + 
						"    \"custSogcs\" : \"D27815811\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"08/09/2022 07/10/2022\",\r\n" + 
						"    \"month\" : \"10\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD2700\",\r\n" + 
						"    \"custCode\" : \"PD27007685885\",\r\n" + 
						"    \"billId\" : \"456456\",\r\n" + 
						"    \"totalAmount\" : \"6702724\",\r\n" + 
						"    \"custName\" : \"Công Ty Môi Trường Đô Thị Xuân Mai\",\r\n" + 
						"    \"custAddress\" : \"Khu Đồng Vai, Thị trấn Xuân Mai, Huyện Chương Mỹ, thành phố Hà Nội, Việt Nam\",\r\n" + 
						"    \"custSogcs\" : \"D27815811\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"08/10/2022 07/11/2022\",\r\n" + 
						"    \"month\" : \"10\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"2\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD2700\",\r\n" + 
						"    \"custCode\" : \"PD27007685885\",\r\n" + 
						"    \"billId\" : \"456456\",\r\n" + 
						"    \"totalAmount\" : \"6702724\",\r\n" + 
						"    \"custName\" : \"Công Ty Môi Trường Đô Thị Xuân Mai\",\r\n" + 
						"    \"custAddress\" : \"Khu Đồng Vai, Thị trấn Xuân Mai, Huyện Chương Mỹ, thành phố Hà Nội, Việt Nam\",\r\n" + 
						"    \"custSogcs\" : \"D27815811\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"08/10/2022 07/11/2022\",\r\n" + 
						"    \"month\" : \"11\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD14000151173":
				src = "{\r\n" + 
						"  \"time\" : 1682308143034,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"zhO+CPEhEeBhozKyu68lwx9glGbXc0gmRPKMoT2ODHz6TN1br1RNi01xW5GWliWa1vuN0N7roaJ8xbWaYcVHbA==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"mgrCode\" : \"PD1400\",\r\n" + 
						"    \"custCode\" : \"PD14000151173\",\r\n" + 
						"    \"billId\" : \"123123\",\r\n" + 
						"    \"totalAmount\" : \"459276\",\r\n" + 
						"    \"custName\" : \"Nguyễn Văn Hùng\",\r\n" + 
						"    \"custAddress\" : \"P608 CT19A8 KĐT Việt Hưng, P.Giang Biên, Q.Long Biên\",\r\n" + 
						"    \"custSogcs\" : \"PD1427314\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"07/09/2022 06/10/2022\",\r\n" + 
						"    \"month\" : \"10\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD1400\",\r\n" + 
						"    \"custCode\" : \"PD14000151173\",\r\n" + 
						"    \"billId\" : \"456456\",\r\n" + 
						"    \"totalAmount\" : \"223400\",\r\n" + 
						"    \"custName\" : \"Nguyễn Văn Hùng\",\r\n" + 
						"    \"custAddress\" : \"P608 CT19A8 KĐT Việt Hưng, P.Giang Biên, Q.Long Biên\",\r\n" + 
						"    \"custSogcs\" : \"PD1427314\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"07/10/2022 06/11/2022\",\r\n" + 
						"    \"month\" : \"10\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"2\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD1400\",\r\n" + 
						"    \"custCode\" : \"PD14000151173\",\r\n" + 
						"    \"billId\" : \"789789\",\r\n" + 
						"    \"totalAmount\" : \"223400\",\r\n" + 
						"    \"custName\" : \"Nguyễn Văn Hùng\",\r\n" + 
						"    \"custAddress\" : \"P608 CT19A8 KĐT Việt Hưng, P.Giang Biên, Q.Long Biên\",\r\n" + 
						"    \"custSogcs\" : \"PD1427314\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"07/10/2022 06/11/2022\",\r\n" + 
						"    \"month\" : \"11\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  } ]\r\n" + 
						"}\r\n" + 
						"";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
			case "PD1100T036623":
				src="{\r\n" + 
						"  \"time\" : 1682646152867,\r\n" + 
						"  \"code\" : \"000\",\r\n" + 
						"  \"message\" : \"Thành công\",\r\n" + 
						"  \"signature\" : \"Z0vCkJQTPujN8Ph//EP0xc4TngWFuXryWHPsInC/RxToMTuXqpEPcBcticjbDObb2P0lj3qMslIupfaiUgdnqw==\",\r\n" + 
						"  \"data\" : [ {\r\n" + 
						"    \"mgrCode\" : \"PD1100\",\r\n" + 
						"    \"custCode\" : \"PD1100T036623\",\r\n" + 
						"    \"billId\" : \"1284290047\",\r\n" + 
						"    \"totalAmount\" : \"549660\",\r\n" + 
						"    \"custName\" : \"Vũ Quang Chiến\",\r\n" + 
						"    \"custAddress\" : \"105a Tổ 29 B11 Khương Trung\",\r\n" + 
						"    \"custSogcs\" : \"PD1150110\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"15/08/2022 14/09/2022\",\r\n" + 
						"    \"month\" : \"9\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD1100\",\r\n" + 
						"    \"custCode\" : \"PD1100T036623\",\r\n" + 
						"    \"billId\" : \"1287474122\",\r\n" + 
						"    \"totalAmount\" : \"404499\",\r\n" + 
						"    \"custName\" : \"Vũ Quang Chiến\",\r\n" + 
						"    \"custAddress\" : \"105a Tổ 29 B11 Khương Trung\",\r\n" + 
						"    \"custSogcs\" : \"PD1150110\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"15/09/2022 14/10/2022\",\r\n" + 
						"    \"month\" : \"10\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  }, {\r\n" + 
						"    \"mgrCode\" : \"PD1100\",\r\n" + 
						"    \"custCode\" : \"PD1100T036623\",\r\n" + 
						"    \"billId\" : \"1290594833\",\r\n" + 
						"    \"totalAmount\" : \"234276\",\r\n" + 
						"    \"custName\" : \"Vũ Quang Chiến\",\r\n" + 
						"    \"custAddress\" : \"105a Tổ 29 B11 Khương Trung\",\r\n" + 
						"    \"custSogcs\" : \"PD1150110\",\r\n" + 
						"    \"custType\" : \"TD\",\r\n" + 
						"    \"custPeriodDate\" : \"15/10/2022 14/11/2022\",\r\n" + 
						"    \"month\" : \"11\",\r\n" + 
						"    \"year\" : \"2022\",\r\n" + 
						"    \"period\" : \"1\"\r\n" + 
						"  } ]\r\n" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000001":
			case "PD01000000011":
			case "PD01000000012":
			case "PD01000000013":
			case "PD01000000014":
			case "PD01000000015":
			case "PD01000000016":
			case "PD01000000017":
			case "PD01000000018":
			case "PD01000000019":
			case "PD01000000020":
			case "PD01000000021":
			case "PD01000000022":
			case "PD01000000023":
			case "PD01000000024":
			case "PD01000000025":
			case "PD01000000026":
			case "PD01000000027":
			case "PD01000000028":
			case "PD01000000029":
			case "PD01000000030":
			case "PD01000000031":
			case "PD01000000032":
			case "PD01000000033":
			case "PD01000000034":
			case "PD01000000035":
			case "PD01000000036":
			case "PD01000000037":
			case "PD01000000038":
			case "PD01000000039":
			case "PD01000000040":
			case "PD01000000041":
			case "PD01000000042":
			case "PD01000000043":
			case "PD01000000044":
			case "PD01000000046":
			case "PD01000000047":
			case "PD01000000048":
			case "PD01000000049":
			case "PD01000000050":
			case "PD01000000061":
			case "PD01000000062":
				List<GetBillDataResponse> data = new ArrayList<>();
				GetBillDataResponse getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000002":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("009");
				resp.setMessage("Mã đơn vị quản lý không khớp");
				return resp;
			case "PD01000000006":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("027");
				resp.setMessage("Mã ngân hàng không tồn tại");
				return resp;

			case "PD01000000045":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				GetBillDataResponse getBillDataResponse2 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "456456", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				
//				GetBillDataResponse getBillDataResponse3 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "789789", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/04/2023", "04", "2023", "1");
				data.add(getBillDataResponse1);
				data.add(getBillDataResponse2);
//				data.add(getBillDataResponse3);
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
				
			case "PD02000000000":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("096");
				resp.setMessage("EVN lỗi không xác định. ErrorCode: 096");
				return resp;
				
			case "PD02000000001":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("9999");
				resp.setMessage("Test mã lỗi ko xác định");
				return resp;
				
			case "PD01000000003":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("050");
				resp.setMessage("Test chưa nhập thời gian hoặc nhập thời gian không đúng");
				return resp;
				
			case "PD01000000004":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("004");
				resp.setMessage("Test Chữ ký không khớp");
				return resp;
			case "PD01000000009":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("023");
				resp.setMessage("Test Mã ngân hàng chưa được nhập");
				return resp;
			case "PD01000000008":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("002");
				resp.setMessage("Test Chưa nhập mã đơn vị quản lý");
				return resp;
			case "PD01000000007":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("021");
				resp.setMessage("Test Mã khách hàng chưa được nhập");
				return resp;
			case "PD01000000005":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("007");
				resp.setMessage("Test Chưa nhập apiAccountId hoặc apiAccountId là không chính xác");
				return resp;
				
			case "PD01000000169":
			case "PD29090001":
				data = new ArrayList<>();
				getBillDataResponse1 = new GetBillDataResponse(getMgrCodeByCustCode(custCode), custCode, "123123", "100000", "Test KH" + custCode, "Address test " + custCode, "123", "TD", "01/03/2023", "03", "2023", "1");
				data.add(getBillDataResponse1);
				resp.setData(data);
				resp.setCode("026");
				resp.setMessage("hết hạn mức");
				return resp;
				
			case "PD01000000170":
				src = "{" + 
						"  \"time\" : 1682302880149," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"qY3RiGO2qmcAoXFMUWtPe2RjxlXv0poBlxQzFLN1Wf3cIBdLjcKCsXtYlZLbHwYicnRE/qeqEiIdtbL5oThSSA==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD01000000170\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"10000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD01000000170\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"10000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \"PD01000000170\"," + 
						"    \"billId\" : \"789789\"," + 
						"    \"totalAmount\" : \"10000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"DC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000171":
			case "PD01000000172":
				src = "{" + 
						"  \"time\" : 1682302395131," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"bmGyZsGgLPHpfaurtbhvT+uyN1FOf1F2jHG6B+kc0FJr6Df4gJZDwUl2qaMVmS6LO/fHiQf2mTbViH3J9EGMpw==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD1100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"200000\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD11931\"," + 
						"    \"custType\" : \"DC\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD1100\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"300000\"," + 
						"    \"custName\" : \"Công ty Đầu Tư Xây Dựng Số 2 Hà Nội\"," + 
						"    \"custAddress\" : \"Số 324, phố Tây Sơn, Phường Ngã Tư Sở, Quận Đống Đa, TP Hà Nội\"," + 
						"    \"custSogcs\" : \"PD11931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"12\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000173":
			case "PD01000000174":
				src = "{" + 
						"  \"time\" : 1682302880149," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"qY3RiGO2qmcAoXFMUWtPe2RjxlXv0poBlxQzFLN1Wf3cIBdLjcKCsXtYlZLbHwYicnRE/qeqEiIdtbL5oThSSA==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"250000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"07\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"100000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"CD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"08\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"789789\"," + 
						"    \"totalAmount\" : \"50000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"DC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"08\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"012012\"," + 
						"    \"totalAmount\" : \"12000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"VC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"09\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			case "PD01000000175":
			case "PD01000000176":
				src = "{" + 
						"  \"time\" : 1682302880149," + 
						"  \"code\" : \"000\"," + 
						"  \"message\" : \"Thành công\"," + 
						"  \"signature\" : \"qY3RiGO2qmcAoXFMUWtPe2RjxlXv0poBlxQzFLN1Wf3cIBdLjcKCsXtYlZLbHwYicnRE/qeqEiIdtbL5oThSSA==\"," + 
						"  \"data\" : [ {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"123123\"," + 
						"    \"totalAmount\" : \"10000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"30/10/2022 07/11/2022\"," + 
						"    \"month\" : \"07\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"456456\"," + 
						"    \"totalAmount\" : \"50000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"CD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"08\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"789789\"," + 
						"    \"totalAmount\" : \"60000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"DC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"08\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"012012\"," + 
						"    \"totalAmount\" : \"90000\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"VC\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"09\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"10000\"," + 
						"    \"totalAmount\" : \"65895120\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"DD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"10\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  }, {" + 
						"    \"mgrCode\" : \"PD2300\"," + 
						"    \"custCode\" : \""+custCode+"\"," + 
						"    \"billId\" : \"15000\"," + 
						"    \"totalAmount\" : \"65895120\"," + 
						"    \"custName\" : \"CÔNG TY TNHH NHỰA VICO VIỆT NAM\"," + 
						"    \"custAddress\" : \"Cụm công nghiệp Trường An - Xã An Khánh - Huyện Hoài Đức - Hà Nội.\"," + 
						"    \"custSogcs\" : \"PD23931\"," + 
						"    \"custType\" : \"TD\"," + 
						"    \"custPeriodDate\" : \"08/11/2022 17/11/2022\"," + 
						"    \"month\" : \"11\"," + 
						"    \"year\" : \"2022\"," + 
						"    \"period\" : \"1\"" + 
						"  } ]" + 
						"}";
				resp = mapper.readValue(src, GetBillResponse.class);
				return resp;
				
			default:
				break;
			}
		}
		
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		// testcase sai mgrCode
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000002":
				mgrCode = "PD0200";
				break;
			case "PD06000055394":
				mgrCode = "PD0700";
				break;
			default:
				break;
			}
		}
		
		GetBillRequest request = new GetBillRequest();
		// Set BaseRequest properties
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000003":
				// set time sai định dạng
				request.setTime(123L);
				break;
			case "PD0600T063776":
				
				break;
			default:
				request.setTime(System.currentTimeMillis());
				break;
			}
		} else {
			request.setTime(System.currentTimeMillis());
		}
		
        
        // testcase sai apiAccId
  		if(Utils.isNotProduct(env)) {
  			switch (custCode) {
  			case "PD01000000005":
  				request.setApiAccId(123);
  				break;
  			case "PD06000035534":
  				
  				break;
  			default:
  				request.setApiAccId(apiAccId);
  				break;
  			}
  		} else {
  			request.setApiAccId(apiAccId);
  		}
        
        
        // test ko có mgrCode
        if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000008":
			case "PD06000018898":
				
				break;

			default:
				request.setMgrCode(mgrCode);
				break;
			}
		} else {
			request.setMgrCode(mgrCode);
		}
        
        // testcase sai custCode
  		if(Utils.isNotProduct(env)) {
  			switch (custCode) {
  			case "PD01000000007":
  				// không truyền custCode
  				custCode = "";
  				break;

  			default:
  				request.setCustCode(custCode);
  				break;
  			}
  		} else {
  			request.setCustCode(custCode);
  		}
        
        
        // testcase sai bankCode
  		if(Utils.isNotProduct(env)) {
  			switch (custCode) {
  			case "PD01000000006":
  			case "PD06000063881":
  				bankCode= "123";
  				request.setBankCode(bankCode);
  				break;
  			case "PD01000000009":
  				// không truyền bankCode
  				bankCode= "";
  				request.setBankCode(bankCode);
  				break;
  			default:
  				request.setBankCode(bankCode);
  				break;
  			}
  		} else {
  			request.setBankCode(bankCode);
  		}
        
        // testcase sai mgrCode
 		if(Utils.isNotProduct(env)) {
 			switch (custCode) {
 			case "PD01000000004":
 				request.setSignature("123");
 				break;

 			default:
 				break;
 			}
 		}
        
        
        String url = baseUrl + "/ws/evnpg/3.0/bills";
        
        GetBillResponse response = requestEvnHanoi(HttpMethod.POST, GetBillRequest.class, request, GetBillResponse.class, url, true);
        
        return response;
	}
	
	public BillDetailResponse billDetail(String custCode, String billId) {
		if(Utils.isNotProduct(env)) {
			BillDetailResponse resp = new BillDetailResponse();
			switch (custCode) {
			case "PD06000044026":
				String src = "{\"time\":1680677171015,\"code\":\"000\",\"message\":\"Thành công\",\"signature\":\"3uo17KYSNAK8bXZSDtlab4xvSuYYN8LLDVsuhCSSXGAd1eHnIsjGZg67xVuelceLuYBYPmFlmmgpMwIejMSYsQ==\",\"data\":[{\"mgrCode\":\"PD0600\",\"billId\":\"1289506166\",\"typeBill\":\"TD\",\"typePS\":\"PS\",\"custCode\":\"PD06000044026\",\"custName\":\"Ngô Văn Hùng\",\"custAddr\":\"Đội 2 Tả Thanh Oai Xã Tả Thanh Oai(cộtI.12.4)\",\"year\":\"2022\",\"month\":\"11\",\"period\":\"1\",\"serial\":\"K22TAG_454695\",\"firstDatePeriod\":\"11/10/2022\",\"lastDatePeriod\":\"10/11/2022\",\"debt\":\"1675648\",\"debtTax\":\"134052\",\"meterNumber\":\"19432631\",\"hoNumber\":\"0\",\"consumeElectricity\":\"832\",\"firstIndexPeriod\":\"1444\",\"lastIndexPeriod\":\"2276\",\"detailPrice\":\"2014\",\"detailConsumeElectricity\":\"832\",\"detailAmount\":\"1675648\",\"paymentMethod\":\"TN\",\"custPhone\":\"0363661668\",\"custSogcs\":\"PD0624212\"}]}";
				try {
					resp = mapper.readValue(src, BillDetailResponse.class);
				} catch (JsonMappingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (JsonProcessingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return resp;
			case "PD01000000001":
			case "PD01000000011":
			case "PD01000000012":
			case "PD01000000013":
			case "PD01000000014":
			case "PD01000000015":
			case "PD01000000016":
			case "PD01000000017":
			case "PD01000000018":
			case "PD01000000019":
			case "PD01000000020":
			case "PD01000000021":
			case "PD01000000022":
			case "PD01000000023":
			case "PD01000000024":
			case "PD01000000025":
			case "PD01000000026":
			case "PD01000000027":
			case "PD01000000028":
			case "PD01000000029":
			case "PD01000000030":
			case "PD01000000031":
			case "PD01000000032":
			case "PD01000000033":
			case "PD01000000034":
			case "PD01000000035":
			case "PD01000000036":
			case "PD01000000037":
			case "PD01000000038":
			case "PD01000000039":
			case "PD01000000040":
			case "PD01000000041":
			case "PD01000000042":
			case "PD01000000043":
			case "PD01000000044":
			case "PD01000000046":
			case "PD01000000047":
			case "PD01000000048":
			case "PD01000000049":
			case "PD01000000050":
				List<BillDetailDataResponse> data = new ArrayList<>();
				
				BillDetailDataResponse billDetailDataResponse1 = new BillDetailDataResponse();
				billDetailDataResponse1.setBillId("123123");
				billDetailDataResponse1.setConsumeElectricity("123123");
				billDetailDataResponse1.setCustAddr("Address test " + custCode);
				billDetailDataResponse1.setCustCode(custCode);
				billDetailDataResponse1.setCustName("KH Test " + custCode);
				billDetailDataResponse1.setCustPhone("0123456789");
				billDetailDataResponse1.setCustSogcs("123123");
				billDetailDataResponse1.setDebt("123123");
				billDetailDataResponse1.setDebtTax("123123");
				billDetailDataResponse1.setDetailAmount("123123");
				billDetailDataResponse1.setDetailConsumeElectricity("123123");
				billDetailDataResponse1.setDetailPrice("123123");
				billDetailDataResponse1.setFirstDatePeriod("01/02/2023");
				billDetailDataResponse1.setFirstIndexPeriod("1");
				billDetailDataResponse1.setHoNumber("1");
				billDetailDataResponse1.setLastDatePeriod("02/02/2023");
				billDetailDataResponse1.setLastIndexPeriod("1");
				billDetailDataResponse1.setMeterNumber("1");
				billDetailDataResponse1.setMgrCode("PD0100");
				billDetailDataResponse1.setMonth("2");
				billDetailDataResponse1.setPaymentMethod("IN");
				billDetailDataResponse1.setPeriod("1");
				billDetailDataResponse1.setSerial("123123");
				billDetailDataResponse1.setTypeBill("TD");
				billDetailDataResponse1.setTypePS("PD");
				billDetailDataResponse1.setYear("2023");
				
				data.add(billDetailDataResponse1);
				
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
				
			case "PD01000000045":
				data = new ArrayList<>();
				
				billDetailDataResponse1 = new BillDetailDataResponse();
				billDetailDataResponse1.setBillId("123123");
				billDetailDataResponse1.setConsumeElectricity("123123");
				billDetailDataResponse1.setCustAddr("Address test " + custCode);
				billDetailDataResponse1.setCustCode(custCode);
				billDetailDataResponse1.setCustName("KH Test " + custCode);
				billDetailDataResponse1.setCustPhone("0123456789");
				billDetailDataResponse1.setCustSogcs("123123");
				billDetailDataResponse1.setDebt("123123");
				billDetailDataResponse1.setDebtTax("123123");
				billDetailDataResponse1.setDetailAmount("123123");
				billDetailDataResponse1.setDetailConsumeElectricity("123123");
				billDetailDataResponse1.setDetailPrice("123123");
				billDetailDataResponse1.setFirstDatePeriod("01/02/2023");
				billDetailDataResponse1.setFirstIndexPeriod("1");
				billDetailDataResponse1.setHoNumber("1");
				billDetailDataResponse1.setLastDatePeriod("02/02/2023");
				billDetailDataResponse1.setLastIndexPeriod("1");
				billDetailDataResponse1.setMeterNumber("1");
				billDetailDataResponse1.setMgrCode("PD0100");
				billDetailDataResponse1.setMonth("2");
				billDetailDataResponse1.setPaymentMethod("IN");
				billDetailDataResponse1.setPeriod("1");
				billDetailDataResponse1.setSerial("123123");
				billDetailDataResponse1.setTypeBill("TD");
				billDetailDataResponse1.setTypePS("PD");
				billDetailDataResponse1.setYear("2023");
				
				BillDetailDataResponse billDetailDataResponse2 = new BillDetailDataResponse();
				billDetailDataResponse2.setBillId("456456");
				billDetailDataResponse2.setConsumeElectricity("123123");
				billDetailDataResponse2.setCustAddr("Address test " + custCode);
				billDetailDataResponse2.setCustCode(custCode);
				billDetailDataResponse2.setCustName("KH Test " + custCode);
				billDetailDataResponse2.setCustPhone("0123456789");
				billDetailDataResponse2.setCustSogcs("123123");
				billDetailDataResponse2.setDebt("123123");
				billDetailDataResponse2.setDebtTax("123123");
				billDetailDataResponse2.setDetailAmount("123123");
				billDetailDataResponse2.setDetailConsumeElectricity("123123");
				billDetailDataResponse2.setDetailPrice("123123");
				billDetailDataResponse2.setFirstDatePeriod("01/02/2023");
				billDetailDataResponse2.setFirstIndexPeriod("1");
				billDetailDataResponse2.setHoNumber("1");
				billDetailDataResponse2.setLastDatePeriod("02/02/2023");
				billDetailDataResponse2.setLastIndexPeriod("1");
				billDetailDataResponse2.setMeterNumber("1");
				billDetailDataResponse2.setMgrCode("PD0100");
				billDetailDataResponse2.setMonth("2");
				billDetailDataResponse2.setPaymentMethod("IN");
				billDetailDataResponse2.setPeriod("1");
				billDetailDataResponse2.setSerial("123123");
				billDetailDataResponse2.setTypeBill("TD");
				billDetailDataResponse2.setTypePS("PD");
				billDetailDataResponse2.setYear("2023");
				
//				BillDetailDataResponse billDetailDataResponse3 = new BillDetailDataResponse();
//				billDetailDataResponse3.setBillId("789789");
//				billDetailDataResponse3.setConsumeElectricity("123123");
//				billDetailDataResponse3.setCustAddr("Address test " + custCode);
//				billDetailDataResponse3.setCustCode(custCode);
//				billDetailDataResponse3.setCustName("KH Test " + custCode);
//				billDetailDataResponse3.setCustPhone("0123456789");
//				billDetailDataResponse3.setCustSogcs("123123");
//				billDetailDataResponse3.setDebt("123123");
//				billDetailDataResponse3.setDebtTax("123123");
//				billDetailDataResponse3.setDetailAmount("123123");
//				billDetailDataResponse3.setDetailConsumeElectricity("123123");
//				billDetailDataResponse3.setDetailPrice("123123");
//				billDetailDataResponse3.setFirstDatePeriod("01/03/2023");
//				billDetailDataResponse3.setFirstIndexPeriod("1");
//				billDetailDataResponse3.setHoNumber("1");
//				billDetailDataResponse3.setLastDatePeriod("02/03/2023");
//				billDetailDataResponse3.setLastIndexPeriod("1");
//				billDetailDataResponse3.setMeterNumber("1");
//				billDetailDataResponse3.setMgrCode("PD0100");
//				billDetailDataResponse3.setMonth("3");
//				billDetailDataResponse3.setPaymentMethod("IN");
//				billDetailDataResponse3.setPeriod("2");
//				billDetailDataResponse3.setSerial("123123");
//				billDetailDataResponse3.setTypeBill("TD");
//				billDetailDataResponse3.setTypePS("PD");
//				billDetailDataResponse3.setYear("2023");
				
				data.add(billDetailDataResponse1);
				data.add(billDetailDataResponse2);
//				data.add(billDetailDataResponse3);
				
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;

			default:
				break;
			}
			
			
		}
		
		
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		BillDetailRequest request = new BillDetailRequest();
		request.setApiAccId(apiAccId);
		request.setTime(System.currentTimeMillis());
		
		request.setMgrCode(mgrCode);
		request.setCustCode(custCode);
		request.setBillId(billId);
		
		request.setBankCode(bankCode);
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		// Create plain text
		String plainText = String.valueOf(request.getMgrCode()) + "_" + String.valueOf(custCode) + "_" + String.valueOf(request.getBankCode()) + "_" + String.valueOf(request.getBillId()) + "_" + String.valueOf(request.getTime()) + "_" + String.valueOf(request.getApiAccId());
		log.info("plainText: " + plainText);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        // Set encoded signature to request
        request.setSignature(encodedResult);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        // Create request entity
        HttpEntity<BillDetailRequest> requestEntity = new HttpEntity<>(request, headers);
        
        String url = baseUrl + "/ws2/evng2/3.0/bill-details";
        
        try {
        	log.info("billDetail URL : " + url);
			log.info("billDetail Request: " + mapper.writeValueAsString(request));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        BillDetailResponse response = null;
        String responseStr = null;
        
        try {
            ResponseEntity<BillDetailResponse> responseEntity = restTemplate.exchange(url, HttpMethod.POST, requestEntity, BillDetailResponse.class);

            // Get response
            response = responseEntity.getBody();
            
            log.info("billDetail response: " + mapper.writeValueAsString(response));
            
            return response;
        } catch (HttpClientErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP client error
            log.error("HTTP client error: {}", e.getMessage());
        } catch (HttpServerErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP server error
            log.error("HTTP server error: {}", e.getMessage());
        } catch (ResourceAccessException e) {
            // Handle resource access error
        	response = null;
            log.error("Resource access error: {}", e.getMessage());
        } catch (HttpMessageNotReadableException e) {
            // Handle message not readable error
        	response = null;
            log.error("Message not readable error: {}", e.getMessage());
        } catch (Exception e) {
        	response = null;
            // Handle error
            log.error(e.getMessage(), e);
        }
        
        log.info("billDetail response: " + responseStr);
        
        if(responseStr != null) {
        	try {
        		response = mapper.readValue(responseStr, BillDetailResponse.class);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
        
        return response;
	}
	
	public DoPaymentResponse doPayment(String custCode, String transCode, String amount, String postType, String billId) throws JsonMappingException, JsonProcessingException {
		log.info("custCode: " + custCode + ", transCode: " + transCode + ", amount: " + amount + ", postType: " + postType + ", billId: " + billId);
		if(Utils.isNotProduct(env)) {
			DoPaymentResponse resp = new DoPaymentResponse();
			switch (custCode) {
			case "PD29007366726":
				List<DoPaymentDataResponse> dataRespList = new ArrayList<>();
				DoPaymentDataResponse doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					log.info("Test case hóa đơn đầu pending");
					resp = null;
					return resp;
				}
			case "PD01000000101":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123_test");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				dataRespList.add(doPaymentDataResponse1);
				
				resp.setData(dataRespList);
				resp.setCode("037");
				resp.setMessage("Test hóa đơn đã được bởi đơn vị khác");
				return resp;
			case "PD01000000100":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123_test");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				dataRespList.add(doPaymentDataResponse1);
				
				resp.setData(dataRespList);
				resp.setCode("025");
				resp.setMessage("Test hóa đơn đã được chấm nhưng chưa xóa");
				return resp;
			case "PD11000038042":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("456456")) {
					log.info("Test case hóa đơn cuối pending");
					resp = null;
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			case "PD080080204":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("456456")) {
					log.info("Test case hóa đơn cuối pending");
					resp = null;
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			case "PD18007255149":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("456456")) {
					log.info("Test case 1 hóa đơn giữa pending");
					resp = null;
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			
			case "PD01000000051":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					log.info("Test case hóa đơn đầu pending");
					resp = null;
					return resp;
				}
			case "PD01000000061":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				resp.setData(dataRespList);
				resp.setCode("99999");
				resp.setMessage("Test mã lỗi ko xác định");
				return resp;
			case "PD01000000062":
				
			case "PD01000000063":
			case "PD01000000064":
			case "PD01000000065":
			case "PD01000000066":
			case "PD01000000067":
			case "PD01000000068":
			case "PD01000000069":
			case "PD01000000070":
			case "PD01000000071":
			case "PD01000000072":
			case "PD01000000073":
			case "PD01000000074":
			case "PD01000000075":
			case "PD01000000076":
			case "PD01000000077":
			case "PD01000000078":
			case "PD01000000079":
			case "PD01000000080":
			case "PD01000000081":
			case "PD01000000082":
			case "PD01000000083":
			case "PD01000000084":
			case "PD01000000085":
			case "PD01000000086":
			case "PD01000000087":
			case "PD01000000088":
			case "PD01000000089":
			case "PD01000000090":
			case "PD01000000091":	
			case "PD01000000092":
			case "PD01000000095":
			case "PD01000000166":
			case "PD01000000167":
			case "PD01000000168":
			case "PD01000000171":
			case "PD01000000173":
			case "PD01000000175":
			case "PD1200T448501":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123_test");
				if(billId.equals("456456")) {
					doPaymentDataResponse1.setTransId("456456_test");
				}
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				dataRespList.add(doPaymentDataResponse1);
				
				resp.setData(dataRespList);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000094":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				resp.setData(dataRespList);
				resp.setCode("037");
				resp.setMessage("Hóa đơn đã được chấm bởi đơn vị khác");
				return resp;
			case "PD01000000052":
			case "PD01000000172":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 thất bại");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					dataRespList = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					resp.setData(dataRespList);
					resp.setCode("026");
					resp.setMessage("Quá hạn mức thanh toán");
					return resp;
				}
			case "PD01000000053":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 thất bại");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					dataRespList = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					resp.setData(dataRespList);
					resp.setCode("017");
					resp.setMessage("Khách hàng hết nợ");
					return resp;
				}
			case "PD01000000054":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 thất bại");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					dataRespList = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					resp.setData(dataRespList);
					resp.setCode("025");
					resp.setMessage("Hóa đơn đã được chấm nhưng chưa xóa");
					return resp;
				}
			case "PD01000000055":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 thất bại");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					dataRespList = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					resp.setData(dataRespList);
					resp.setCode("037");
					resp.setMessage("Hóa đơn đã được chấm bởi đơn vị khác");
					return resp;
				}
			case "PD01000000060":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				resp.setData(dataRespList);
				resp.setCode("027");
				resp.setMessage("Hóa đơn đã được chấm nhưng chưa xóa nợ");
				return resp;
			case "PD01000000056":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 thất bại");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					dataRespList = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					resp.setData(dataRespList);
					resp.setCode("096");
					resp.setMessage("Lỗi không xác định");
					return resp;
				}
			case "PD01000000093":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				resp.setData(dataRespList);
				resp.setCode("096");
				resp.setMessage("Lỗi không xác định");
				return resp;
			case "PD01000000057":
			case "PD01000000160":
			case "PD01000000161":
			case "PD01000000162":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 pending");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					resp = null;
					return resp;
				}
			case "PD01000000058":
				log.info("Test case hóa đơn đầu thành công, hóa đơn 2 pending");
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				} else if(billId.equals("456456")) {
					resp = null;
					return resp;
				}
			case "PD01000000010":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				resp.setData(dataRespList);
				resp.setCode("018");
				resp.setMessage("Khách hàng không tồn tại test");
				return resp;
				
			case "PD08000013186":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("1283709408")) {
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("037");
					resp.setMessage("Hoá đơn đã được chấm bởi đơn vị khác!!!");
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			case "PD23008161337":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("123123")) {
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("026");
					resp.setMessage("Giả lập hết hạn mức bảo lãnh");
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
				
			case "PD01000000174":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("789789")) {
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("026");
					resp.setMessage("Giả lập hết hạn mức bảo lãnh");
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
				
			case "PD01000000176":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("012012")) {
					
					resp = null;
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			
				
			case "PD27007685885":
			case "PD01000000164":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("456456")) {
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("026");
					resp.setMessage("Giả lập hết hạn mức bảo lãnh");
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
			case "PD14000151173":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				if(billId.equals("789789")) {
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("026");
					resp.setMessage("Giả lập hết hạn mức bảo lãnh");
					return resp;
				} else {
					doPaymentDataResponse1.setTransId("123123_test");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					dataRespList.add(doPaymentDataResponse1);
					
					resp.setData(dataRespList);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
				
			case "PD01000000031":
			case "PD01000000032":
			case "PD01000000033":
			case "PD01000000034":
			case "PD01000000035":
			case "PD01000000036":
			case "PD01000000038":
			case "PD01000000001":
			case "PD01000000039":
			case "PD01000000040":
			case "PD01000000041":
			case "PD01000000037":
			case "PD01000000042":
				List<DoPaymentDataResponse> data = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				data.add(doPaymentDataResponse1);
				
				resp.setData(data);
				resp.setCode("000");
				resp.setMessage("success");
				return resp;
			case "PD01000000045":
				if(billId.equals("123123")) {
					data = new ArrayList<>();
					doPaymentDataResponse1 = new DoPaymentDataResponse();
					doPaymentDataResponse1.setTransId("123123");
					doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
					
					data.add(doPaymentDataResponse1);
					
					resp.setData(data);
					resp.setCode("000");
					resp.setMessage("success");
					return resp;
				}
				break;
			case "PD01000000015":
				data = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				data.add(doPaymentDataResponse1);
				
				resp.setData(data);
				resp.setCode("004");
				resp.setMessage("Test chữ ký không khớp");
				return resp;
			case "PD01000000030":
				data = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				data.add(doPaymentDataResponse1);
				
				resp.setData(data);
				resp.setCode("027");
				resp.setMessage("Test mã ngân hàng ko tồn tại");
				return resp;
			case "PD01000000016":
			case "PD01000000017":
				data = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				doPaymentDataResponse1.setTransId("123123");
				doPaymentDataResponse1.setPaymentDate(DateUtils.toNow());
				
				data.add(doPaymentDataResponse1);
				
				resp.setData(data);
				resp.setCode("007");
				resp.setMessage("Test chưa nhập apiAccountId hoặc apiAccountId chưa chính xác");
				return resp;
			case "PD01000000163":
				dataRespList = new ArrayList<>();
				doPaymentDataResponse1 = new DoPaymentDataResponse();
				dataRespList.add(doPaymentDataResponse1);
				resp.setData(dataRespList);
				resp.setCode("026");
				resp.setMessage("Giả lập hết hạn mức bảo lãnh");
				return resp;
			default:
				break;
			}
		}
		
		String paymentDate = "";
		if(Utils.isNotProduct(env)) {
			paymentDate = DateUtils.toDateString(JConstants.yyyyMMddHHmmss);
			switch (custCode) {
			case "PD06000062598":
				Calendar calendar = Calendar.getInstance();

				// Thêm 1 ngày vào thời gian hiện tại
				calendar.add(Calendar.DAY_OF_YEAR, -2);

				// Lấy thời gian của ngày mai dưới dạng đối tượng Date
				Date dateCustom = calendar.getTime();
				paymentDate = DateUtils.formatDate(dateCustom, JConstants.yyyyMMddHHmmss);
				break;
			case "PD01000000018":
				calendar = Calendar.getInstance();

				// Thêm 1 ngày vào thời gian hiện tại
				calendar.add(Calendar.DAY_OF_YEAR, 1);

				// Lấy thời gian của ngày mai dưới dạng đối tượng Date
				Date tomorrow = calendar.getTime();
				paymentDate = DateUtils.formatDate(tomorrow, JConstants.yyyyMMddHHmmss);
				break;
			case "PD01000000019":
				// không truyền paymentDate
				paymentDate = "";
				break;
			case "PD01000000020":
				// sai định dạng paymentDate
				paymentDate = "123456";
				break;
			case "PD01000000036":
				calendar = Calendar.getInstance();

				// Thêm 1 ngày vào thời gian hiện tại
				calendar.add(Calendar.DAY_OF_YEAR, -1);

				// Lấy thời gian của ngày mai dưới dạng đối tượng Date
				Date yesterday = calendar.getTime();
				paymentDate = DateUtils.formatDate(yesterday, JConstants.yyyyMMddHHmmss);
				break;
			default:
				
				calendar = Calendar.getInstance();
				// trừ 1ph
				calendar.add(Calendar.MINUTE, -1);
				Date now = calendar.getTime();
				paymentDate = DateUtils.formatDate(now, JConstants.yyyyMMddHHmmss);
				break;
			}
		} else {
			Calendar calendar = Calendar.getInstance();
			// trừ 1ph
			calendar.add(Calendar.MINUTE, -1);
			Date now = calendar.getTime();
			paymentDate = DateUtils.formatDate(now, JConstants.yyyyMMddHHmmss);
//			paymentDate = DateUtils.toDateString(JConstants.yyyyMMddHHmmss);
		}
		
		String mgrCode = getMgrCodeByCustCode(custCode);
		
		DoPaymentRequest request = new DoPaymentRequest();
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000016":
			case "PD06000030030":
				// khÔng truyền apiAccId
				break;
			case "PD01000000017":
				// truyền sai apiAccId
				request.setApiAccId(1);
				break;
			default:
				request.setApiAccId(apiAccId);
				break;
			}
		} else {
			request.setApiAccId(apiAccId);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD06000034733":
				
				break;
			case "PD12000009235":
				request.setTime(123123L);
				break;
			default:
				request.setTime(System.currentTimeMillis());
				break;
			}
		} else {
			request.setTime(System.currentTimeMillis());
		}
		
		
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000024":
				custCode = "";
				request.setCustCode(custCode);
				break;

			default:
				request.setCustCode(custCode);
				break;
			}
		} else {
			request.setCustCode(custCode);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000025":
			case "PD14000155062":
				bankCode = null;
				request.setBankCode(bankCode);
				break;
			case "PD01000000030":
			case "PD06000096461":
				bankCode = "1";
				request.setBankCode(bankCode);
				break;
			default:
				request.setBankCode(bankCode);
				break;
			}
		} else {
			request.setBankCode(bankCode);
		}
		
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000021":
			case "PD14000153865":
				break;
			case "PD01000000023":
			case "PD13000024020":
				mgrCode = "PD0200";
				request.setMgrCode(mgrCode);
			default:
				request.setMgrCode(mgrCode);
				break;
			}
		} else {
			request.setMgrCode(mgrCode);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000022":
				transCode = "123";
				request.setTransCode(transCode);
				break;
			case "PD01000000026":
			case "PD13000018651":
				transCode = "";
				request.setTransCode(transCode);
				break;
			case "PD06000013547":
				transCode = "456";
				request.setTransCode(transCode);
				break;
			
			default:
				request.setTransCode(transCode);
				break;
			}
		} else {
			request.setTransCode(transCode);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000011":
			case "PD06000056327":
				amount = "1";
				request.setAmount(amount);
				break;
			case "PD01000000027":
			case "PD06000072513":
				amount = "";
				request.setAmount(amount);
				break;
			
			default:
				request.setAmount(amount);
				break;
			}
		} else {
			request.setAmount(amount);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000028":
			case "PD06000070166": // case thời gian không đúng định dạng 
				paymentDate = "123123";
				request.setPaymentDate(paymentDate);
				break;
			case "PD06000071245": // case ngày thanh toán lớn hơn ngày hiện tại
				Calendar calTemp = Calendar.getInstance();
				calTemp.add(Calendar.DAY_OF_YEAR, 1);
				paymentDate = DateUtils.formatDate(calTemp.getTime(), JConstants.yyyyMMddHHmmss);
				request.setPaymentDate(paymentDate);
				break;
			case "PD06000068684": // case không nhập ngày giao dịch
				break;
			default:
				request.setPaymentDate(paymentDate);
				break;
			}
		} else {
			request.setPaymentDate(paymentDate);
		}
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000029":
			case "PD02000041784":
//				postType = "";
//				request.setPostType(postType);
				break;

			default:
				request.setPostType(postType);
				break;
			}
		} else {
			request.setPostType(postType);
		}
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000012":
			case "PD06000077678":
				billId = "123456";
				request.setBillId(billId);
				break;
			case "PD01000000013":
			case "PD06000036853":
				// không nhập mã hóa đơn
				break;
			default:
				request.setBillId(billId);
				break;
			}
		} else {
			request.setBillId(billId);
		}
		
        if(Utils.isNotProduct(env)) {
        	switch (custCode) {
			case "PD01000000015":
				request.setSignature("123");
				break;

			default:
				break;
			}
        	
        }
        
        String url = baseUrl + "/ws/evnpg/3.0/payments";
        
        if(Utils.isNotProduct(env)) {
    		switch (custCode) {
			case "PD01000000043": // pending - thành công
			case "PD01000000044": // pending - thất bại
				url = urlMockup60s;
				break;
			case "PD01000000045":
				if(request.getBillId().equals("456456")) {
					url = urlMockup60s;
				}
			default:
				break;
			}
    	}
        
        DoPaymentResponse response = requestEvnHanoi(HttpMethod.POST, DoPaymentRequest.class, request, DoPaymentResponse.class, url, true);
        
        return response;
	}
	
	public RevertResponse revert(String custCode, String transId) throws NoSuchAlgorithmException, JsonProcessingException {
		String url = baseUrl + "/ws/evnpg/3.0/reverts";
		String cancelDate = DateUtils.toDateString(JConstants.yyyyMMddHHmmss);
		String transCancelCode = Utils.generateTransactionCode();
		
		if(Utils.isNotProduct(env)) {
			RevertResponse resp = new RevertResponse();
			switch (custCode) {
			case "PD01000000033":
				resp.setCode("004");
				resp.setMessage("Test chữ ký không khớp");
				return resp;
			case "PD01000000062":
				resp.setCode("9999");
				resp.setMessage("Test mã lỗi không xác định");
				return resp;
				
			case "PD01000000063":
				resp.setCode("096");
				resp.setMessage("Test mã lỗi 096");
				return resp;
			case "PD01000000064":
				resp.setCode("018");
				resp.setMessage("Test mã lỗi 018");
				return resp;
			case "PD01000000065":
				String code = "070";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000066":
				code = "017";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000067":
				code = "004";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000068":
				code = "007";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000069":
				code = "049";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000070":
				code = "089";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000071":
				code = "090";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000072":
				code = "106";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000073":
				code = "108";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000074":
				code = "021";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
			case "PD01000000075":
				code = "023";
				resp.setCode(code);
				resp.setMessage("Test mã lỗi " + code);
				return resp;
				
				
			case "PD01000000076":
			case "PD01000000167":
				if(transId.equals("456456_test")) {
					resp.setCode("096");
					resp.setMessage("Test mã lỗi 096");
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000077":
				if(transId.equals("456456_test")) {
					resp.setCode("018");
					resp.setMessage("Test mã lỗi 018");
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000078":
				if(transId.equals("456456_test")) {
					code = "070";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000079":
				if(transId.equals("456456_test")) {
					code = "017";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000080":
				if(transId.equals("456456_test")) {
					code = "004";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000081":
				if(transId.equals("456456_test")) {
					code = "007";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000082":
				if(transId.equals("456456_test")) {
					code = "072";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000083":
				if(transId.equals("456456_test")) {
					code = "089";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000084":
				if(transId.equals("456456_test")) {
					code = "090";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000085":
				if(transId.equals("456456_test")) {
					code = "106";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000086":
				if(transId.equals("456456_test")) {
					code = "108";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000087":
				if(transId.equals("456456_test")) {
					code = "021";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000088":
				if(transId.equals("456456_test")) {
					code = "023";
					resp.setCode(code);
					resp.setMessage("Test mã lỗi " + code);
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
				
			case "PD01000000089":
			case "PD01000000090":
				resp = null;
				return resp;
			case "PD01000000091":
			case "PD01000000168":
				if(transId.equals("456456_test")) {
					resp = null;
					return resp;
				} else {
					resp.setCode("000");
					resp.setMessage("thành công test");
					return resp;
				}
			case "PD01000000092":
				resp.setCode("047");
				resp.setMessage("Test chỉ có thể hủy hóa đơn tiền điện");
				return resp;
			case "PD01000000042":
				resp.setCode("023");
				resp.setMessage("Test mã ngân hàng chưa được nhập");
				return resp;
			case "PD01000000095":
				resp.setCode("046");
				resp.setMessage("Test không tồn tại hóa đơn hủy");
				return resp;
				
			case "PD01000000166":
				resp.setCode("072");
				resp.setMessage("Hết thời gian hủy");
				return resp;
			default:
				break;
			}
		}
		
		RevertRequest request = new RevertRequest();
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000034":
				apiAccId = 999999999;
				request.setApiAccId(apiAccId);
				break;
			case "PD01000000035":
			case "PD0100T36728":
				apiAccId = 0;
				request.setApiAccId(apiAccId);
				break;
			default:
				request.setApiAccId(apiAccId);
				break;
			}
		} else {
			request.setApiAccId(apiAccId);
		}
		request.setTime(System.currentTimeMillis());
		
		if(Utils.isNotProduct(env)) {
			switch (custCode) {
			case "PD01000000031":
				custCode = "PD09999999999";
				request.setCustCode(custCode);
				break;
			case "PD01000000041":
				custCode = null;
				request.setCustCode(custCode);
				break;

			default:
				request.setCustCode(custCode);
				break;
			}
		} else {
			request.setCustCode(custCode);
		}
		
		if(Utils.isNotProduct(env) && Utils.isNotEmpty(custCode)) {
			switch (custCode) {
			case "PD10000042737":
			case "PD01000000042":
				bankCode = null;
				request.setBankCode(bankCode);
				break;

			default:
				request.setBankCode(bankCode);
				break;
			}
		} else {
			request.setBankCode(bankCode);
		}
		
		if(Utils.isNotProduct(env) && Utils.isNotEmpty(custCode)) {
			switch (custCode) {
			case "PD01000000032":
				transId = "1";
				request.setTransId(transId);	
				break;
			case "PD01000000092":
				transId = null;
				request.setTransId(transId);	
				break;
			default:
				request.setTransId(transId);	
				break;
			}
		} else {
			request.setTransId(transId);	
		}
		
		if(Utils.isNotProduct(env) && Utils.isNotEmpty(custCode)) {
			switch (custCode) {
			case "PD10000016399":
			case "PD01000000037":
				transCancelCode = null;
				request.setTransCancelCode(transCancelCode);
				break;
			case "PD01000000038":
			case "PD02T116380":
				transCancelCode = "123123";
				request.setTransCancelCode(transCancelCode);
				break;
			default:
				request.setTransCancelCode(transCancelCode);
				break;
			}
		} else {
			request.setTransCancelCode(transCancelCode);
		}
		
		if(Utils.isNotProduct(env) && Utils.isNotEmpty(custCode)) {
			switch (custCode) {
			case "PD01000000039":
			case "PD0100T07825":
//				cancelDate = "";
//				request.setCancelDate(cancelDate);
				break;
			case "PD01000000040":
			case "PD05000061087":
				cancelDate = "123123";
				request.setCancelDate(cancelDate);
				break;
			default:
				request.setCancelDate(cancelDate);
				break;
			}
		} else {
			request.setCancelDate(cancelDate);
		}
        
        RevertResponse response = requestEvnHanoi(HttpMethod.POST, RevertRequest.class, request, RevertResponse.class, url, true);
        
        return response;
	}
	
	public DailyPaymentResponse dailyPayment(String dateFind, String dateTo, String custCode, String billId, String transCode, String page) {
		if(Utils.isNotProduct(env)) {
			DailyPaymentResponse resp = new DailyPaymentResponse();
			if(Utils.isNotEmpty(custCode))
			switch (custCode) {
			case "PD01000000051":
				List<DailyPaymentDataResponse> data = new ArrayList<>();
				DailyPaymentDataResponse dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "123123", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
				data.add(dailyPaymentDataResponse1);
				resp.setCode("000");
				resp.setMessage("success");
				resp.setData(data);
				return resp;
			case "PD080080204":
				data = new ArrayList<>();
				dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "456456", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
				data.add(dailyPaymentDataResponse1);
				resp.setCode("000");
				resp.setMessage("success");
				resp.setData(data);
				return resp;
				
			case "PD01000000043":
				data = new ArrayList<>();
				dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "123123", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
				data.add(dailyPaymentDataResponse1);
				resp.setCode("000");
				resp.setMessage("success");
				resp.setData(data);
				return resp;
			case "PD01000000057":
				if(billId.equals("123123")) {
					data = new ArrayList<>();
					dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "123123", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
					data.add(dailyPaymentDataResponse1);
					resp.setCode("000");
					resp.setMessage("success");
					resp.setData(data);
					return resp;
				} else if(billId.equals("456456")) {
					data = new ArrayList<>();
					dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "456456", billId, custCode, "Address Test" + custCode, "456456", "Đã chấm nợ");
					data.add(dailyPaymentDataResponse1);
					resp.setCode("000");
					resp.setMessage("success");
					resp.setData(data);
					return resp;
				}
			case "PD01000000058":
				if(billId.equals("123123")) {
					data = new ArrayList<>();
					dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "123123", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
					data.add(dailyPaymentDataResponse1);
					resp.setCode("000");
					resp.setMessage("success");
					resp.setData(data);
					return resp;
				}
			case "PD01000000044":
			case "PD29007366726":
			case "PD18007255149":
				resp.setCode("008");
				resp.setMessage("Không có hóa đơn phù hợp");
				break;
				
			case "PD01000000160":
				resp.setCode("999");
				resp.setMessage("Thích thì lỗi");
				return resp;
			case "PD01000000161":
				if(billId.equals("123123")) {
					data = new ArrayList<>();
					dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "123123", billId, custCode, "Address Test" + custCode, "123123", "Đã chấm nợ");
					data.add(dailyPaymentDataResponse1);
					resp.setCode("000");
					resp.setMessage("success");
					resp.setData(data);
					return resp;
				} else if(billId.equals("456456")) {
					data = new ArrayList<>();
					dailyPaymentDataResponse1 = new DailyPaymentDataResponse("1", "456456", billId, custCode, "Address Test" + custCode, "456456", "Đã chấm nợ");
					data.add(dailyPaymentDataResponse1);
					resp.setCode("000");
					resp.setMessage("success");
					resp.setData(data);
					return resp;
				}
			case "PD01000000162":
				resp.setCode("017");
				resp.setMessage("Không có hóa đơn phù hợp");
				return resp;
				
			default:
				break;
			}
		}
		
		DailyPaymentResponse response = null;
		String url = baseUrl + "/ws/evnpg/3.0/daily-payments";
		DailyPaymentRequest request = new DailyPaymentRequest();
		request.setApiAccId(apiAccId);
		request.setBankCode(bankCode);
		request.setTime(System.currentTimeMillis());
		
		request.setPage(page);
		
		request.setDateFrom(dateFind);
		request.setDateTo(dateTo);
		request.setCustCode(custCode);
		request.setBillId(billId);
		request.setTransCode(transCode);

        try {
			response = requestEvnHanoi(HttpMethod.POST, DailyPaymentRequest.class, request, DailyPaymentResponse.class, url, true);
		} catch (JsonProcessingException e) {
			log.info("error: " + e.getMessage(), e);
		}
		
		return response;
	}
	
	public GuaranteeResponse guarantee(String dateFrom, String dateTo) throws JsonMappingException {
		GuaranteeResponse response = null;
		String responseStr = null;
//		String mgrCode = "null";
		String url = baseUrl + "/ws/evnpg/3.0/notify-guarantee";
		
		GuaranteeRequest request = new GuaranteeRequest();
		request.setApiAccId(apiAccId);
		request.setBankCode(bankCode);
		request.setTime(System.currentTimeMillis());
		
		request.setDateFrom(dateFrom);
		request.setDateTo(dateTo);
		
		request.setMgrCode("");
		
		try {
			response = requestEvnHanoi(HttpMethod.POST, GuaranteeRequest.class, request, GuaranteeResponse.class, url, true);
		} catch (JsonProcessingException e) {
			log.info("error: " + e.getMessage(), e);
		}
		
		
		
		return response;
	}
	
	private <E extends BaseRequest, R extends BaseRequest, T extends BaseResponse> T requestEvnHanoi(HttpMethod httpMethod, Class<E> requestType, R requestObj, Class<T> responseType, String url, boolean enableLog) throws JsonProcessingException {
		LoggingInterceptor interceptor = new LoggingInterceptor(requestType, responseType, enableLog);
		
		List<ClientHttpRequestInterceptor> interceptors = restTemplate.getInterceptors();
		
		if (CollectionUtils.isEmpty(interceptors)) {
		    interceptors = new ArrayList<>();
		}
		
		interceptors.removeIf(i -> i instanceof LoggingInterceptor);
		
		interceptors.add(interceptor);
		restTemplate.setInterceptors(interceptors);
		
//		log.info("{} url: {}", requestType.getSimpleName(), url);
		
		String responseStr = null;
		T response = null;
		
		// Create HMAC instance with SHA-512 algorithm and API key
        Mac hmac = null;
		try {
			hmac = Mac.getInstance("HmacSHA512");
			SecretKeySpec keySpec = new SecretKeySpec(apiKey.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
			hmac.init(keySpec);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
		
		ZoneId timeZone = ZoneId.of("Asia/Ho_Chi_Minh");
        Instant instant = Instant.now().atZone(timeZone).toInstant();
        long timeStamp = instant.toEpochMilli();
		String plainText = mapper.writeValueAsString(requestObj).replaceAll("\\s+", "") + "_" + apiAccId + "_" + timeStamp;
		
		log.info("{} plainText for sign: {}", requestType.getSimpleName(), plainText);
		
		// Encode plain text with HMAC and Base64
        byte[] hmacResult = hmac.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        String encodedResult = Base64.getEncoder().encodeToString(hmacResult);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Timestamp", String.valueOf(timeStamp));
        headers.add("Consumer", String.valueOf(apiAccId));
        headers.add("Signature", encodedResult);
        
//        log.info("{} headers: {}", requestType.getSimpleName(), headers.toString());
        
//        log.info("{} body: {}", requestType.getSimpleName(), mapper.writeValueAsString(requestObj));
        
        // Create request entity
        HttpEntity<R> requestEntity = new HttpEntity<>(requestObj, headers);
        
//        log.info("{} body: {}", requestType.getSimpleName(), mapper.writeValueAsString(requestEntity.getBody()));
        
        try {
            ResponseEntity<T> responseEntity = restTemplate.exchange(url, httpMethod, requestEntity, responseType);

            // Get response
            response = responseEntity.getBody();
            
//            log.info("{} response: {}", responseType.getSimpleName(), mapper.writeValueAsString(response));
            
            return response;
        } catch (HttpClientErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP client error
            log.error("HTTP client error: {}", e.getMessage());
        } catch (HttpServerErrorException e) {
        	responseStr = e.getResponseBodyAsString();
            // Handle HTTP server error
            log.error("HTTP server error: {}", e.getMessage());
        } catch (ResourceAccessException e) {
            // Handle resource access error
        	response = null;
            log.error("Resource access error: {}", e.getMessage());
        } catch (HttpMessageNotReadableException e) {
            // Handle message not readable error
        	response = null;
            log.error("Message not readable error: {}", e.getMessage());
        } catch (Exception e) {
        	response = null;
            // Handle error
            log.error(e.getMessage(), e);
        }
		
//        log.info("{} response: {}", responseType.getSimpleName(), responseStr);
        
        if(responseStr != null) {
        	try {
				response = mapper.readValue(responseStr, responseType);
			} catch (JsonProcessingException e) {
				response = null;
				log.error(e.getMessage(), e);
			}
        }
		
		return response;
	}
}
