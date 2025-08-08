package http;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class HttpRequestFactory {

    private static final String SPACE = " ";
    private static final String COLON = ":";
    private static final String CRLF = "\r\n";
//    private static final String CONTENT_LENGTH = "Content-Length";
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    private HttpRequestFactory() {
        // 인스턴스 생성 방지
        throw new AssertionError();
    }

    public static HttpRequest create(BufferedInputStream bis) throws IOException {
        HttpStartLine httpStartLine = getHttpStartLine(bis);
        HttpHeader httpHeader = getHttpHeader(bis);
        HttpBody httpBody = getHttpBody(bis, httpHeader);

        // null을 넣는게 불편한데 어떻게 할 방법이 있을까?
        return new HttpRequest(httpStartLine, httpHeader, httpBody);
    }
    //HttpStartLine 생성
    private static HttpStartLine getHttpStartLine(BufferedInputStream bufferedInputStream) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        int currentByte;
        while (!stringBuilder.toString().endsWith(CRLF)) {
            currentByte = bufferedInputStream.read();
            stringBuilder.append((char) currentByte);
        }
        //전체에서 캐리지리턴 전까지만
        stringBuilder.setLength(stringBuilder.length() - CRLF.length());

        String httpStartLine = String.valueOf(stringBuilder);
        String[] startLineParts = httpStartLine.split(SPACE);

        return new HttpStartLine(startLineParts[0],startLineParts[1],startLineParts[2]);
    }

    //HttpHeader 생성
    private static HttpHeader getHttpHeader(BufferedInputStream bufferedInputStream) throws IOException {
        Map<String, String> headers = new HashMap<>();
        StringBuilder stringBuilder = new StringBuilder();
        int currentByte;
        while (true) {

            currentByte = bufferedInputStream.read();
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

    private static HttpBody getHttpBody(BufferedInputStream bufferedInputStream,HttpHeader httpHeader) throws IOException {
        Integer contentLength = httpHeader.getContentLength();
        if(contentLength == null || contentLength == 0) return null;
        List<Byte> buffer = new ArrayList<>();
        int flag = 0;
        while (flag < contentLength) {
//        while ((tmp = bufferedInputStream.read()) != -1) { 에러 발생
            // bytesRead 변수에는 실제로 읽은 바이트 수가 저장됩니다.
            flag++;
            buffer.add((byte) bufferedInputStream.read());
        }
        byte[] bytes = new byte[buffer.size()];
        for (int i = 0; i < buffer.size(); i++) {
            bytes[i] = buffer.get(i);
        }
        return new HttpBody(bytes);
    }

}
