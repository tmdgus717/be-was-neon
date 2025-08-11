package http.util;

import java.util.ArrayList;
import java.util.HashMap;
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
        if (requestUrl == null || requestUrl.isEmpty()) return "/";
        int index = requestUrl.indexOf(QUERY_STRING_DELIM);
        if (index < 0) return requestUrl;   // 쿼리 없음 → 전체가 path
        if (index == 0) return "/";         // 경로 없이 쿼리만 있는 경우
        return requestUrl.substring(0, index);
    }


    private Map<String, List<String>> parseParams(String requestUrl) {
        if (requestUrl == null || !requestUrl.contains(QUERY_STRING_DELIM)) {
            return Map.of();
        }

        Map<String, List<String>> params = new HashMap<>();

        String queryString = requestUrl.substring(requestUrl.indexOf(QUERY_STRING_DELIM) + 1);
        if (queryString.isEmpty()) {
            return params;
        }

        String[] paramPairs = queryString.split(QUERY_PARAM_DELIM);
        for (String pair : paramPairs) {
            if (pair.isEmpty()) continue;
            String[] keyValue = pair.split(KEY_VALUE_DELIM, 2);
            if (keyValue.length != 2) continue;
            String key = keyValue[0];
            String value = keyValue[1];
            params.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
        }
        return params;
    }

    public String getPath() {
        return path;
    }

    public Map<String, List<String>> getQueryParams() {
        return queryParams;
    }

    public String getQueryParamValue(String key) { //첫번째 파라미터 가져오는 메서드
        List<String> values = queryParams.get(key);
        return values != null && !values.isEmpty() ? values.get(0) : null;
    }

    @Override
    public String toString() {
        return "HttpRequestUrl{" +
            "path='" + path + '\'' +
            ", queryParams=" + queryParams +
            '}';
    }
}
