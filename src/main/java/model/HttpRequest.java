package model;

import java.io.IOException;
import java.util.Map;
import webserver.HttpRequestBuilder;

public class HttpRequest {
    private HttpStartLine httpStartLine;
    private HttpHeader httpHeader;
    private HttpBody httpBody;
    public HttpRequest(HttpStartLine httpStartLine, HttpHeader httpHeader, HttpBody httpBody) throws IOException {
        this.httpStartLine = httpStartLine;
        this.httpHeader = httpHeader;
        this.httpBody = httpBody;
    }

    public HttpStartLine getHttpStartLine() {
        return httpStartLine;
    }
    public HttpHeader getHttpHeader() {
        return httpHeader;
    }
    public HttpBody getHttpBody() {
        return httpBody;
    }

}
