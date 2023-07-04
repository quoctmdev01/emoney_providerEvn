/**
 * 
 */
package vn.paytech.provider.gateway.provider.sawaco;

import javax.annotation.PostConstruct;

import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.beans.factory.annotation.Value;

/**
 * @author Admin
 *
 */

@Component
public class TokenManager {
	
	@Value("${sawaco.baseUrl}")
	private String baseUrl;
	@Value("${sawaco.username}")
	private String username;
	@Value("${sawaco.password}")
	private String password;
	@Value("${sawaco.tokenExpired}")
	private int tokenExpired;


	public String token;
	private static long expirationTime;
	private long TOKEN_EXPIRATION_DURATION ; 
	
	@PostConstruct
	private void init() {
	    TOKEN_EXPIRATION_DURATION = tokenExpired * 60 * 60 * 1000; // 2 hours in milliseconds
	}
	
	public String getToken() {
		if (token == null || isTokenExpired()) {
			// Gọi API login để lấy token mới
			token = fetchTokenV2();
			expirationTime = System.currentTimeMillis() + TOKEN_EXPIRATION_DURATION;
		}
		return token;
	}

	private static boolean isTokenExpired() {
		return System.currentTimeMillis() >= expirationTime;
	}


    public String fetchTokenV2() {
    	String url = baseUrl+"/api/User/Login";
		RestTemplate rest = new RestTemplate();
		
		UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
                .queryParam("username", username)
                .queryParam("password", password);
		
        HttpHeaders headers = new HttpHeaders();

        // Tạo HttpEntity (nếu cần)
        HttpEntity<?> entity = new HttpEntity<>(headers);

        // Thực hiện yêu cầu POST
        ResponseEntity<String> responseEntity = rest.exchange(
                builder.toUriString(),
                HttpMethod.POST,
                entity,
                String.class
        );
        
        int statusCode = responseEntity.getStatusCode().value();
        if (statusCode == 200) {
            // Đọc nội dung phản hồi
            String jsonResponse = responseEntity.getBody();

            // Trích xuất token từ phản hồi JSON
            String token = extractTokenFromJsonResponse(jsonResponse);

            // Trả về token
            return token;
        } else {
            // Xử lý lỗi, ví dụ: log lỗi, thông báo người dùng, v.v.
            System.err.println("Error occurred. Status code: " + statusCode);
        }

        return null;
    }
	
    
    private static String extractTokenFromJsonResponse(String jsonResponse) {
        try {
            JSONObject responseJson = new JSONObject(jsonResponse);

            // Kiểm tra mã code
            String code = responseJson.getString("code");
            if (!code.equals("200")) {
                System.err.println("Error occurred. Code: " + code);
                return null;
            }

            // Kiểm tra sự tồn tại của param "data"
            if (!responseJson.has("data")) {
                System.err.println("Error occurred. Missing 'data' parameter.");
                return null;
            }

            // Lấy giá trị của param "data"
            String data = responseJson.getString("data");

            // Kiểm tra sự tồn tại và tính hợp lệ của giá trị token
            if (data == null || data.isEmpty()) {
                System.err.println("Error occurred. Invalid or missing 'data' value.");
                return null;
            }

            String token = data;

            // Trả về giá trị token
            return token;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
	public static void main(String[] args) {
		//System.out.println("-----------Token: "+ tokenManager.getToken());
	}
	
}
