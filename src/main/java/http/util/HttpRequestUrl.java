package http.util;

import java.util.List;
import java.util.Map;

public class HttpRequestUrl {

    private static final String QUERY_STRING_DELIM = "?";
    private static final String QUERY_PARAM_DELIM = "&";
    private static final String KEY_VALUE_DELIM = "=";

    private final String path;
    private final Map<String, List<String>> queryParams;

    public HttpRequestUrl(String requestUrl) {
        this.path = parsePath(requestUrl);
        this.queryParams = parseParams(requestUrl);
    }

    private String parsePath(String requestUrl) {
        return null;
    }

    private Map<String, List<String>> parseParams(String requestUrl) {
        return null;
    }

    public String getPath() {
        return path;
    }

    public Map<String, List<String>> getQueryParams() {
        return queryParams;
    }
}
