package http;

import http.util.HttpStatusCode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.ContentType;
import utils.DynamicHtmlCreator;
import webserver.RequestHandler;

// HTTP RESPONSE 를 생성해 주는 역할을 한다.
public class HttpResponseBuilder {
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    private static final String REDIRECT_PATH = "redirect:";
    private final String sessionId;

    public HttpResponseBuilder(String sessionId) {
        this.sessionId = sessionId;
    }

    public HttpResponse getHttpResponse(String filePath) throws IOException {
//        if(!hasFile(filePath)) : 404 에러 response
        //todo list
        // 1. httpStatusline 생성
        //  - 200 : OK
        //  - 302 : FOUND
        //  - 404 : NOT FOUND
        // 2. httpHeader 생성
        //  - body 길이 필요
        // 3. httpBody 생성
        //  - 파일을 읽어서 byte 코드로 변환 필요
        // 4. 생성 위치? : ResponseHandler 다음 경로를 통해 해당 경로에 파일이 있는지 확인 후
        if (hasRedirect(filePath)) { //리다이렉트 처리
            var httpStatusLine = getHttpStatusLine(HttpStatusCode.FOUND);
            var httpHeader = redirectHeader(filePath);
            var httpBody = new HttpBody(new byte[0]);
            return new HttpResponse(httpStatusLine, httpHeader, httpBody);
        }

        String contentType = ContentType.getContentType(filePath);
        byte[] body = readFile(filePath);
        body = DynamicHtmlCreator.createDynamicHtml(body,sessionId);

        //HttpResponse 메시지 구조
        var httpStatusLine = getHttpStatusLine(HttpStatusCode.OK);
        var httpHeader = getHttpHeader(contentType,body.length);
        var httpBody = getHttpBody(body);

        // null을 넣는게 불편한데 어떻게 할 방법이 있을까?
        return new HttpResponse(httpStatusLine, httpHeader, httpBody);
    }

    private boolean hasFile(String filePath) {
        File file = new File(filePath);

        if (file.exists()) {
            return true;
        } else {
            return false;
        }
    }

    private boolean hasRedirect(String filePath) {
        return filePath.startsWith(REDIRECT_PATH);
    }

    private HttpStatusLine getHttpStatusLine(HttpStatusCode httpStatusCode) {
        String HTTP_VERSION = "HTTP/1.1";
        return new HttpStatusLine(HTTP_VERSION, httpStatusCode.getStatusCode(), httpStatusCode.getReasonPhrase());
    }

    private HttpHeader getHttpHeader(String contentType, int lengthOfBodyContent) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type:", contentType);
        headers.put("Content-Length:", String.valueOf(lengthOfBodyContent));
        return new HttpHeader(headers);
    }

    private HttpHeader redirectHeader(String filePath) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Location:", filePath.substring(filePath.indexOf(":")+1));
        logger.debug(filePath.substring(filePath.indexOf(":")+1));
        return new HttpHeader(headers);
    }

    private HttpBody getHttpBody(byte[] body) {
        return new HttpBody(body);
    }

    private byte[] readFile(String path) {

        File file = new File(path);
        byte[] byteArray = new byte[(int) file.length()];
        try (FileInputStream inputStream = new FileInputStream(file)) {
            inputStream.read(byteArray);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return byteArray;
    }
}
