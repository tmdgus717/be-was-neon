package http;

import http.util.HttpMethod;
import http.util.HttpRequestUrl;
import java.util.List;
import java.util.Map;

public class HttpRequestLine {
    private HttpMethod httpMethod;
    private HttpRequestUrl httpRequestUrl;
    private String httpVersion;
    public HttpRequestLine(String httpMethod, String HttpRequestUrl, String httpVersion) {
        this.httpMethod = HttpMethod.from(httpMethod);
        this.httpRequestUrl = new HttpRequestUrl(HttpRequestUrl);
        this.httpVersion = httpVersion;
    }
    public HttpMethod getHttpMethod() {
        return httpMethod;
    }
    public HttpRequestUrl getHttpRequestUrl() {
        return httpRequestUrl;
    }
    public String getHttpVersion() {
        return httpVersion;
    }

    public String getPath() {
        return httpRequestUrl.getPath();
    }

    public Map<String, List<String>> getQueryString() {
        return httpRequestUrl.getQueryParams();
    }

    @Override
    public String toString() {
        return "HttpRequestLine{" +
            "httpMethod='" + httpMethod + '\'' +
            ", httpRequestUrl='" + httpRequestUrl + '\'' +
            ", httpVersion='" + httpVersion + '\'' +
            '}';
    }
}
