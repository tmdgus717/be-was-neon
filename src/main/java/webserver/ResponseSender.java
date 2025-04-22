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
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);
    private static final String SPACE = " ";
    private static final String CRLF = "\r\n";

    public void send(OutputStream out, HttpResponse httpResponse) throws IOException {
        DataOutputStream dos = new DataOutputStream(out);

        responseStatusLine(dos, httpResponse.getHttpStatusLine());
        responseHeader(dos,httpResponse.getHttpHeader());
        responseBody(dos, httpResponse.getHttpBody());
    }

    //statusLine 생성
    private void responseStatusLine(DataOutputStream dos, HttpStatusLine httpStatusLine)
        throws IOException {
        // 캐릭터 라인을 기본이 되는 출력 스트림에 일련의 바이트로서 출력합니다.
        String statusLine =
            httpStatusLine.getHttpVersion() + SPACE + httpStatusLine.getStatusCode() + SPACE +
                httpStatusLine.getStatusText() + CRLF;
        dos.writeBytes(statusLine);
    }

    //header 생성
    private void responseHeader(DataOutputStream dos, HttpHeader httpHeader) throws IOException {
        for (Map.Entry<String, String> head : httpHeader.getHeaders().entrySet()) {
            dos.writeBytes(head.getKey()+head.getValue()+CRLF);
        }
        dos.writeBytes(CRLF);
    }

    //body 생성
    private void responseBody(DataOutputStream dos, HttpBody httpBody) throws IOException {
        //지정된 바이트 배열의 오프셋(offset) 위치 off로 부터 시작되는 len 바이트를 기본이 되는 출력 스트림에 출력합니다.
        if(httpBody == null) {
            dos.flush();
            return;
        }

        byte[] body = httpBody.getBody();
        dos.write(body, 0, body.length);
        dos.flush();
    }
}