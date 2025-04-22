package http;

import java.nio.file.Path;

public class HttpResponse {
    HttpStatusLine httpStatusLine;
    HttpHeader httpHeader;
    HttpBody httpBody;

    public HttpResponse(HttpStatusLine httpStatusLine, HttpHeader httpHeader, HttpBody httpBody) {
        this.httpStatusLine = httpStatusLine;
        this.httpHeader = httpHeader;
        this.httpBody = httpBody;
    }

    public HttpStatusLine getHttpStatusLine() {
        return httpStatusLine;
    }

    public HttpHeader getHttpHeader() {
        return httpHeader;
    }

    public HttpBody getHttpBody() {
        return httpBody;
    }
}
