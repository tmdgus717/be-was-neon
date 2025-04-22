package model;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class HttpStartLine {
    private static final String QUESTION_MARK = "?";
    private static final String QUERY_STRING_DELIM = "&";
    private static final String KEY_VALUE_DELIM = "=";
    private String httpMethod;
    private String httpRequestTarget;
    private String httpVersion;
    public HttpStartLine(String httpMethod, String httpRequestTarget, String httpVersion) {
        this.httpMethod = httpMethod;
        this.httpRequestTarget = httpRequestTarget;
        this.httpVersion = httpVersion;
    }
    public String getHttpMethod() {
        return httpMethod;
    }
    public String getHttpRequestTarget() {
        return httpRequestTarget;
    }
    public String getHttpVersion() {
        return httpVersion;
    }

    public String getPath() {
        if(!httpRequestTarget.contains(QUESTION_MARK)) return httpRequestTarget;
        return httpRequestTarget.substring(0,httpRequestTarget.indexOf(QUESTION_MARK));
    }
    public Map<String, String> getQueryString() {
        HashMap<String, String> queryString = new HashMap();

        if(!httpRequestTarget.contains(QUESTION_MARK)) return queryString;

        StringTokenizer tokenizer = new StringTokenizer(
            httpRequestTarget.substring(httpRequestTarget.indexOf(QUESTION_MARK) + 1), QUERY_STRING_DELIM);

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            String[] keyValue = token.split(KEY_VALUE_DELIM);
            queryString.put(keyValue[0], keyValue[1]);
        }
        return queryString;
    }

    @Override
    public String toString() {
        return "HttpStartLine{" +
            "httpMethod='" + httpMethod + '\'' +
            ", httpRequestTarget='" + httpRequestTarget + '\'' +
            ", httpVersion='" + httpVersion + '\'' +
            '}';
    }
}
