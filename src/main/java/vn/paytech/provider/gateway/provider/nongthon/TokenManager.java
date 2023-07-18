/**
 * 
 */
package vn.paytech.provider.gateway.provider.nongthon;

import java.time.Instant;
import java.util.Base64;

import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import antlr.Token;
import vn.paytech.provider.gateway.io.nongthon.LoginRequest;
import vn.paytech.provider.gateway.io.nongthon.LoginResponse;


/**
 * @author Admin
 *
 */

@Component
public class TokenManager {
	
	@Value("${nongthon.urlAuthen}")
	private String urlAuthen;
	@Value("${nongthon.username}")
	private String username;
	@Value("${nongthon.password}")
	private String password;
	@Value("${nongthon.userId}")
	private String userId;
	@Value("${nongthon.timeout}")
	private String timeout;

	public String token;
	private static long startToken 	= 0;
	private static long expToken 	= 0;
	
	

	public String getToken() {
		if (token == null || isTokenExpired()) {
			// Gọi API login để lấy token mới
			token = fetchToken();
		}
		return token;
	}

	private static boolean isTokenExpired() {
		boolean checkExpired;
		
		long currentTime = Instant.now().getEpochSecond(); // Thời gian hiện tại

		if (currentTime >= startToken && currentTime <= expToken) {
			// Token is valid
			checkExpired = false;
		} else {
			// Token has expired
			checkExpired = true;
		}
		
		return checkExpired;
	}


	private static String fetchToken() {
        RestTemplate restTemplate = new RestTemplate();
        
        // Tạo request body
        LoginRequest request = new LoginRequest(username, password, userId);
        
        // Tạo headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        // Tạo entity
        HttpEntity<LoginRequest> entity = new HttpEntity<>(request, headers);
        
        // Gọi API login
        ResponseEntity<LoginResponse> response = restTemplate.exchange(urlAuthen, HttpMethod.POST, entity, LoginResponse.class);
        
        // Lấy token từ phản hồi
        if (response.getStatusCode() == HttpStatus.OK) {
            LoginResponse loginResponse = response.getBody();
            if (loginResponse == null) {
            	return null;
            }
            
            if (loginResponse.getStatus_code().equals("200")) {
            	// decode base64 token 
                String[] strArr = loginResponse.getAccess_token().split("."); 
                if (strArr.length == 3) {
                	
                	String encodedPayload = strArr[1];
                    byte[] decodedBytes = Base64.getUrlDecoder().decode(encodedPayload);
                    String decodedPayload = new String(decodedBytes);
                    
                	ObjectMapper mapper = new ObjectMapper();
                    JsonNode jsonNode = mapper.readTree(decodedPayload);
                    
                    startToken 	= jsonNode.get("nbf").asLong();
                    expToken 	= jsonNode.get("exp").asLong();
                }
                return loginResponse.getAccess_token();
			}
        }
        
        return null;
    }
	
    
	public static void main(String[] args) {
		//System.out.println("-----------Token: "+ tokenManager.getToken());
	}
	
}
