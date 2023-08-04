package vn.paytech.provider.gateway.config;

import org.springframework.http.HttpHeaders;

public class ResponseWrapper<T> {
    private HttpHeaders headers;
    private int statusCode;
    private T body;

    public ResponseWrapper(HttpHeaders headers, int statusCode, T body) {
        this.headers = headers;
        this.statusCode = statusCode;
        this.body = body;
    }

    public HttpHeaders getHeaders() {
        return headers;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public T getBody() {
        return body;
    }
}
