package webserver;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import http.HttpBody;
import http.HttpHeader;
import http.HttpResponse;
import http.HttpStatusLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResponseSender {
    private static final Logger logger = LoggerFactory.getLogger(ResponseSender.class);
    private static final String SPACE = " ";
    private static final String COLON = ":";
    private static final String CRLF = "\r\n";

    private ResponseSender() {
        throw new AssertionError();
    }

    public static void send(OutputStream out, HttpResponse httpResponse) throws IOException {
        var dataOutputStream= new DataOutputStream(out);

        responseStatusLine(dataOutputStream, httpResponse.getHttpStatusLine());
        responseHeader(dataOutputStream,httpResponse.getHttpHeader());
        responseBody(dataOutputStream, httpResponse.getHttpBody());
        dataOutputStream.flush();
    }

    //statusLine 생성
    private static void responseStatusLine(DataOutputStream dos, HttpStatusLine httpStatusLine)
        throws IOException {
        // 캐릭터 라인을 기본이 되는 출력 스트림에 일련의 바이트로서 출력합니다.
        StringBuilder sb = new StringBuilder()
            .append(httpStatusLine.getHttpVersion())
            .append(SPACE)
            .append(httpStatusLine.getStatusCode())
            .append(SPACE)
            .append(httpStatusLine.getStatusText())
            .append(CRLF);

        dos.writeBytes(sb.toString());
    }

    //header 생성
    private static void responseHeader(DataOutputStream dos, HttpHeader httpHeader) throws IOException {
        for (Map.Entry<String, String> head : httpHeader.getHeaders().entrySet()) {
            dos.writeBytes(head.getKey() + COLON + SPACE + head.getValue() + CRLF);
        }
        dos.writeBytes(CRLF);
    }

    //body 생성
    private static void responseBody(DataOutputStream dos, HttpBody httpBody) throws IOException {
        //지정된 바이트 배열의 오프셋(offset) 위치 off로 부터 시작되는 len 바이트를 기본이 되는 출력 스트림에 출력합니다.
        if(httpBody == null) {
            return;
        }

        byte[] body = httpBody.getBody();
        dos.write(body, 0, body.length);
    }
}
