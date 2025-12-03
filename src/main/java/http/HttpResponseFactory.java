package http;

import html.DynamicPostBody;
import http.util.HttpStatusCode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import http.util.ContentType;
import html.DynamicHeader;
import webserver.RequestHandler;

public class HttpResponseFactory {
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    public static HttpResponse forward(String filePath, byte[] body) throws IOException {

        String contentType = ContentType.getContentType(filePath);
        return getHttpResponse(HttpStatusCode.OK, getHttpHeader(contentType, body.length), getHttpBody(body));
    }

    public static HttpResponse redirect(String filePath) throws IOException{
        return getHttpResponse(HttpStatusCode.FOUND, redirectHeader(filePath), new HttpBody(new byte[0], 0));
    }

    private boolean hasFile(String filePath) {
        File file = new File(filePath);

        if (file.exists()) {
            return true;
        } else {
            return false;
        }
    }

    private static HttpResponse getHttpResponse(HttpStatusCode found, HttpHeader filePath, HttpBody httpBody) {
        var httpStatusLine = getHttpStatusLine(found);
        var httpHeader = filePath;
        return new HttpResponse(httpStatusLine, httpHeader, httpBody);
    }

    private static HttpStatusLine getHttpStatusLine(HttpStatusCode httpStatusCode) {
        String HTTP_VERSION = "HTTP/1.1";
        return new HttpStatusLine(HTTP_VERSION, httpStatusCode.getStatusCode(), httpStatusCode.getReasonPhrase());
    }

    private static HttpHeader getHttpHeader(String contentType, int lengthOfBodyContent) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", contentType);
        headers.put("Content-Length", String.valueOf(lengthOfBodyContent));
        return new HttpHeader(headers);
    }

    private static HttpHeader redirectHeader(String filePath) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Location", filePath.substring(filePath.indexOf(":")+1));
        logger.debug(filePath.substring(filePath.indexOf(":")+1));
        return new HttpHeader(headers);
    }

    private static HttpBody getHttpBody(byte[] body) {
        return new HttpBody(body, body.length); // 리팩토링 필요
    }

}
