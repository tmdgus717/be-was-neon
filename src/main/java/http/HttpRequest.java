package http;

public class HttpRequest {
    private HttpRequestLine httpRequestLine;
    private HttpHeader httpHeader;
    private HttpBody httpBody;
    public HttpRequest(HttpRequestLine httpRequestLine, HttpHeader httpHeader, HttpBody httpBody) {
        this.httpRequestLine = httpRequestLine;
        this.httpHeader = httpHeader;
        this.httpBody = httpBody;
    }

    public HttpRequestLine getHttpRequestLine() {
        return httpRequestLine;
    }
    public HttpHeader getHttpHeader() {
        return httpHeader;
    }
    public HttpBody getHttpBody() {
        return httpBody;
    }
}
