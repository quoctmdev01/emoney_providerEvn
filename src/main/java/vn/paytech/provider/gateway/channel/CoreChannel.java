package vn.paytech.provider.gateway.channel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
@Scope("prototype")
public abstract class CoreChannel {
	@Autowired
	protected ObjectMapper mapper;
	
	@Autowired
	protected RestTemplate restTemplate;
	
	@Autowired
	protected Environment env;
}
