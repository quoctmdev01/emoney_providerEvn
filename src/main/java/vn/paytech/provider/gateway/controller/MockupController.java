package vn.paytech.provider.gateway.controller;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.extern.slf4j.Slf4j;
import vn.paytech.provider.gateway.common.URI;
import vn.paytech.provider.gateway.entity.Invoice;
import vn.paytech.provider.gateway.service.InvoiceService;

@RestController
@RequestMapping(URI.PROVIDER_GW + URI.API)
@Slf4j
public class MockupController extends BaseController {
	@Autowired
	InvoiceService invoiceService;
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = URI.MOCKUP + "/wait-60s", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity mockup60s() throws JsonProcessingException, InterruptedException {
		Thread.sleep(60000);
		return response("test");
	}
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = URI.MOCKUP + "/wait-120s", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity mockup120s() throws JsonProcessingException, InterruptedException {
		Thread.sleep(120000);
		return response("test");
	}
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = URI.MOCKUP + "/test", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity test() throws JsonProcessingException, InterruptedException {
		Invoice invoice = new Invoice();
		invoice.setAmount(111L);
		invoice.setBillId("test");
		invoice.setChannel("MOCK");
		invoice.setCustomerId("ABC");
		invoice.setOrderId("ORDER_TEST");
		invoice.setStatus("CREATED");
		
		invoice.setCreateDate(new Date());
		
		
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.MONTH, 8);
		
		invoice.setCreateDate(calendar.getTime());
		
		invoiceService.save(invoice);
		return response("test");
	}
}
