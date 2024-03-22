package webserver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import model.HttpBody;
import model.HttpHeader;
import model.HttpRequest;
import model.HttpStartLine;

public class HttpRequestBuilder {

    private static final String SPACE = " ";
    private static final String COLON = ":";
    public static final String CONTENT_LENGTH = "Content-Length";
    private BufferedReader br;

    public HttpRequestBuilder(InputStream in) throws UnsupportedEncodingException {
        this.br = new BufferedReader(new InputStreamReader(in, "UTF-8"));
    }

    public HttpRequest getHttpRequest() throws IOException {
        HttpStartLine httpStartLine = getHttpStartLine();
        HttpHeader httpHeader = getHttpHeader();
        // 이게 별로 좋은 방법처럼 보이지 않아요!!!
        if (httpStartLine.getHttpMethod().equals("POST")){
            HttpBody httpBody = getHttpBody(httpHeader.getHeaders());
            return new HttpRequest(httpStartLine, httpHeader, httpBody);
        }
        // null을 넣는게 불편한데 어떻게 할 방법이 있을까?
        return new HttpRequest(httpStartLine, httpHeader, null);
    }
    //HttpStartLine 생성
    private HttpStartLine getHttpStartLine() throws IOException {
        String[] requestLineParts = br.readLine().split(SPACE);
        String method = requestLineParts[0];
        String path = requestLineParts[1];
        String httpVersion = requestLineParts[2];
        return new HttpStartLine(method, path, httpVersion);
    }

    //HttpHeader 생성
    private HttpHeader getHttpHeader() throws IOException {
        Map<String, String> headers = new HashMap<>();
        String line;
        while ((line = br.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.replaceAll("\\s+","").split(COLON, 2);
            headers.put(parts[0], parts[1]);
        }
        return new HttpHeader(headers);
    }

    //HttpBody생성
    private HttpBody getHttpBody(Map<String,String> header) throws IOException {
        int contentLength = Integer.parseInt(header.get(CONTENT_LENGTH));
        String key = "";
        String value = "";
        boolean flag = true;
        Map<String, String> keyValue = new HashMap<>();
        for (int index = 0; index < contentLength; index++) {
            int unicodeCodePoint = br.read();
            String bodyChar = String.valueOf(Character.toChars(unicodeCodePoint));
            if(flag && !bodyChar.equals("=") && !bodyChar.equals("&")) key += bodyChar;
            if(!flag && !bodyChar.equals("=") && !bodyChar.equals("&")) value += bodyChar;
            if (bodyChar.equals("=")) {
                flag = false;
            }
            if(bodyChar.equals("&")){
                keyValue.put(key, value);
                key = "";
                value = "";
                flag = true;
            }
        }
        keyValue.put(key, value);

        return new HttpBody(keyValue);
    }

}
