package http;

import http.util.HttpMethod;
import http.util.HttpRequestUrl;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class HttpRequestLine {
    private HttpMethod httpMethod;
    private HttpRequestUrl httpRequestUrl;
    private String httpVersion;
    public HttpRequestLine(String method, String url, String httpVersion) {
        this.httpMethod = HttpMethod.from(method);
        this.httpRequestUrl = new HttpRequestUrl(url);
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

    public Optional<String> getQueryParam(String parameter) {
        var values = getQueryString().get(parameter);

        if (values == null || values.isEmpty()) {
            return Optional.empty();
        }

        return Optional.ofNullable(values.get(0));
    }
}
