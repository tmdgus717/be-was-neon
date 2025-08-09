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
        var httpBody = parseBody(requestStream, httpHeader);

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
        Map<String, String> headers = new HashMap<>();
        StringBuilder stringBuilder = new StringBuilder();
        int currentByte;
        while (true) {

            currentByte = requestStream.read();
            stringBuilder.append((char) currentByte);

            if (stringBuilder.toString().equals(CRLF)) break;
            if (stringBuilder.toString().endsWith(CRLF)){
                stringBuilder.setLength(stringBuilder.length() - CRLF.length());
                String[] parts = stringBuilder.toString().replaceAll(SPACE, "").split(COLON);
                headers.put(parts[0], parts[1]);
                stringBuilder.setLength(0);
            }
        }

        return new HttpHeader(headers);
    }

    private static HttpBody parseBody(BufferedInputStream requestStream,HttpHeader httpHeader) throws IOException {
        int contentLength = httpHeader.getContentLength();
        if(contentLength == 0) return null;
        List<Byte> buffer = new ArrayList<>(contentLength);
        int flag = 0;
        while (flag < contentLength) {
//        while ((tmp = bufferedInputStream.read()) != -1) { 에러 발생
            // bytesRead 변수에는 실제로 읽은 바이트 수가 저장됩니다.
            flag++;
            buffer.add((byte) requestStream.read());
        }
        byte[] bytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bytes[i] = buffer.get(i);
        }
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
