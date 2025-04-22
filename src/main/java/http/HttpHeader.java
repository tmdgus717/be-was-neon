package http;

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
        if (headers.containsKey("Content-Length")) {
            return Integer.parseInt(headers.get("Content-Length"));
        }
        return null;
    }

    public String getCookie() {
        if (headers.containsKey("Cookie")) {
            return headers.get("Cookie");
        }
        return null;
    }

    public String toString() {
        return "HttpHeader{" +
            "headers=" + headers +
            '}';
    }
}