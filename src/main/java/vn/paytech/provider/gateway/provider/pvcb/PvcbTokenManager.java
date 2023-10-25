/**
 * 
 */
package vn.paytech.provider.gateway.provider.pvcb;

import java.util.concurrent.TimeUnit;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import vn.paytech.provider.gateway.io.pvcb.ResponseToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;

/**
 * @author Admin
 *
 */

@Component
public class PvcbTokenManager {
	
	@Value("${pvcb.tokenUrl}")
	private String tokenUrl;
	
	@Value("${pvcb.grantType}")
	private String grantType;
	
	@Value("${pvcb.clientId}")
	private String clientId;
	
	@Value("${pvcb.clientSecret}")
	private String clientSecret;
	
	@Value("${pvcb.timeout}")
	private int timeout;
	
	@Value("${pvcb.tokenExpired}")
	private int tokenExpired;
	
	@Autowired
	private RedisTemplate<String, String> redisTemplate;
	
	@Autowired
	protected ObjectMapper mapper;
	
	public String getToken() {
		//GetToken từ KEY = TOKEN_KEY_PVCB
		String token = redisTemplate.opsForValue().get("ACCESS_TOKEN_PVCB");
		
		if (token == null) {
			// Gọi API login để lấy token mới
			token = fetchTokenV2();
			//redisTemplate.opsForValue().set("ACCESS_TOKEN_PVCB", token, tokenExpired, TimeUnit.SECONDS);
		}
		return token;
	}

    public String fetchTokenV2() {
    	String url = tokenUrl+"/auth/realms/pvcombank/protocol/openid-connect/token";
		RestTemplate rest = new RestTemplate();
		
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        
        // Tạo HttpEntity (nếu cần)
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("grant_type", grantType);
        map.add("client_id", clientId);
        map.add("client_secret", clientSecret);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

        // Thực hiện yêu cầu POST
        ResponseEntity<String> responseEntity = rest.exchange(
        		url,
                HttpMethod.POST,
                entity,
                String.class
        );
        
        int statusCode = responseEntity.getStatusCode().value();
        if (statusCode == 200) {
            // Đọc nội dung phản hồi
            String jsonResponse = responseEntity.getBody();

            // Convert object
            ResponseToken res = null;
            try {
            	res = mapper.readValue(jsonResponse, ResponseToken.class);
			} catch (JsonProcessingException e) {
				e.printStackTrace();
				return null;
			}
            
            // Trích xuất token từ phản hồi JSON
            String token = res.getAccessToken();
            int tokenExpired = res.getExpiresIn();
            
            // Set token vào redis
            redisTemplate.opsForValue().set("ACCESS_TOKEN_PVCB", token, tokenExpired, TimeUnit.SECONDS);

            // Trả về token
            return token;
        } else {
            // Xử lý lỗi, ví dụ: log lỗi, thông báo người dùng, v.v.
            System.err.println("Error occurred. Status code: " + statusCode);
        }
        return null;
    }
	
    
//    private static String extractTokenFromJsonResponse(String jsonResponse) {
//        try {
//            JSONObject responseJson = new JSONObject(jsonResponse);
//
//            // Kiểm tra mã code
//            String code = responseJson.getString("code");
//            if (!code.equals("200")) {
//                System.err.println("Error occurred. Code: " + code);
//                return null;
//            }
//
//            // Kiểm tra sự tồn tại của param "data"
//            if (!responseJson.has("access_token")) {
//                System.err.println("Error occurred. Missing 'access_token' parameter.");
//                return null;
//            }
//
//            // Lấy giá trị của param "data"
//            String access_token = responseJson.getString("access_token");
//
//            // Kiểm tra sự tồn tại và tính hợp lệ của giá trị token
//            if (access_token == null || access_token.isEmpty()) {
//                System.err.println("Error occurred. Invalid or missing 'access_token' value.");
//                return null;
//            }
//
//            String token = access_token;
//
//            // Trả về giá trị token
//            return token;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return null;
//    }
    
	public static void main(String[] args) {
		//System.out.println("-----------Token: "+ tokenManager.getToken());
	}
	
}
