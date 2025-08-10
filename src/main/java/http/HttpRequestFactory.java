package http;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class HttpRequestFactory {

    private static final String SPACE = " ";
    private static final String COLON = ":";
    private static final String CRLF = "\r\n";
    private static final char CARRIAGE_RETURN = '\r';
    private static final char LINE_FEED = '\n';

//    private static final String CONTENT_LENGTH = "Content-Length";
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    private HttpRequestFactory() {
        throw new AssertionError();
    }

    public static HttpRequest create(BufferedInputStream requestStream) throws IOException {
        var httpRequestLine = parseRequestLine(requestStream);
        var httpHeader = parseHeaders(requestStream);
        var httpBody = parseBody(requestStream, httpHeader.getContentLength());

        logger.info("httpRequestLine : {}", httpRequestLine);
        logger.info("httpHeader : {}", httpHeader);
        logger.info("httpBody : {}", httpBody);

        return new HttpRequest(httpRequestLine, httpHeader, httpBody);
    }

    private static HttpRequestLine parseRequestLine(BufferedInputStream requestStream) throws IOException {
        logger.info("parseRequestLine Start");
        var startLine = readLine(requestStream);
        if (startLine == null || startLine.isEmpty()) {
            throw new IOException("잘못된 HTTP 리퀘스트 라인 요청");
        }

        StringTokenizer parts = new StringTokenizer(startLine, SPACE);
        if (parts.countTokens() != 3) {
            throw new IOException("잘못된 HTTP 리퀘스트 라인 요청");
        }

        var method = parts.nextToken();
        var url = parts.nextToken();
        var version = parts.nextToken();

         if (!version.startsWith("HTTP/")) {
             throw new IOException("HTTP 버전 형식 오류");
         }

        logger.info("parseRequestLine End [method : {}, url : {}, version : {}]", method, url, version);
        return new HttpRequestLine(method, url, version);
    }

    //HttpHeader 생성
    private static HttpHeader parseHeaders(BufferedInputStream requestStream) throws IOException {
        logger.info("parseHeaders Start");
        Map<String, String> headers = new HashMap<>();

        while (true){
            var headerLine = readLine(requestStream);
            if (headerLine == null || headerLine.isEmpty()) break; // EOF 빈 줄 = 헤더 종료

            int index = headerLine.indexOf(COLON);
            if (index <= 0) continue;
            var name = headerLine.substring(0, index).trim().toLowerCase();
            var value = headerLine.substring(index + 1).trim();
            headers.put(name, value);
        }

        logger.info("parseHeaders End");
        return new HttpHeader(headers);
    }
    private static HttpBody parseBody(BufferedInputStream requestStream, Integer contentLength) throws IOException {
        logger.info("parseBody Start - contentLength is {}", contentLength);

        if (contentLength == null || contentLength == 0) {
            return new HttpBody(new byte[0]);
        }

        byte[] bytes = new byte[contentLength];
        for (int i = 0; i < contentLength; i++) {
            bytes[i] = (byte) requestStream.read();
        }

        logger.info("parseBody End");
        return new HttpBody(bytes);
    }

    static String readLine(BufferedInputStream requestStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        int currentByte;
        while ((currentByte = requestStream.read()) != -1) {
            if (currentByte == LINE_FEED) {                   // LF 기준으로 라인 종료
                break;
            }
            if (currentByte == CARRIAGE_RETURN) {
                // CR 단독은 무시. 다음 문자가 LF면 다음 루프에서 종료됨.
                continue;
            }
            sb.append((char) currentByte);
        }
        if (currentByte == -1 && sb.length() == 0) return null; // EOF & 빈 라인
        return sb.toString();
    }
}
