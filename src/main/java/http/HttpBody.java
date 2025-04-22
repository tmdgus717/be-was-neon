package model;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class HttpBody {

    private byte[] body;
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);
    public HttpBody(byte[] body) {
        this.body = body;
    }

    public byte[] getBody() {
        return body;
    }

    //httpBody를 key&value 형태로 가지고 오는 함수
    public Map<String,String> getHttpBody() {

        String key = "";
        String value = "";
        boolean flag = true;
        Map<String, String> keyValue = new HashMap<>();

        String bodyString = new String(body, StandardCharsets.UTF_8);
        for (char bodyChar : bodyString.toCharArray()) {

            //이거 하고
            if (flag && bodyChar != '=' && bodyChar != '&') {
                key += bodyChar;
            }
            if (!flag && bodyChar != '=' && bodyChar != '&') {
                value += bodyChar;
            }
            if (bodyChar == '=') {
                flag = false;
            }
            if (bodyChar == '&') {
                keyValue.put(key, value);
                key = "";
                value = "";
                flag = true;
            }
        }
        keyValue.put(key, value);

        return keyValue;
    }
    @Override
    public String toString() {
        return "HttpBody{" +
            "body=" + Arrays.toString(body) +
            '}';
    }
}
