package http;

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

    private static final String REDIRECT_PATH = "redirect:";

    public static HttpResponse create(String filePath, String sessionId) throws IOException {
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
            return getHttpResponse(HttpStatusCode.FOUND, redirectHeader(filePath), new HttpBody(new byte[0], 0));
        }

        String contentType = ContentType.getContentType(filePath);
        byte[] body = readFile(filePath);
        //동적 html 을 생성하는 코드인데 흠.. 이게 어떻게 들어가야 할까 ??
        body = DynamicHeader.create(body, sessionId);

        return getHttpResponse(HttpStatusCode.OK, getHttpHeader(contentType, body.length), getHttpBody(body));
    }

    private boolean hasFile(String filePath) {
        File file = new File(filePath);

        if (file.exists()) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean hasRedirect(String filePath) {
        return filePath.startsWith(REDIRECT_PATH);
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

    private static byte[] readFile(String path) {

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
