package http;

import http.util.HttpHeaderName;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class HttpHeader {

    private Map<String, String> headers;
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    public HttpHeader(Map<String, String> headers) {
        this.headers = headers;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void addHeader(String key, String value) {
        headers.put(key, value);
    }

    public Integer getContentLength() {
        String value = headers.get(HttpHeaderName.CONTENT_LENGTH.getKey());
        logger.info("HttpHeader.getContent() is {}", value);
        return value != null ? Integer.parseInt(value.trim()) : null;
    }

    public String getCookie() {
        return headers.get(HttpHeaderName.COOKIE.getKey());
    }

    public String getContentType() {
        return headers.get(HttpHeaderName.CONTENT_TYPE.getKey());
    }

    public String toString() {
        return "HttpHeader{" +
            "headers=" + headers +
            '}';
    }
}
