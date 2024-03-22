package model;

import java.util.Map;

public class HttpBody {
    Map<String,String> body;
    public HttpBody(Map<String,String> body){
        this.body = body;
    }

    public Map<String, String> getBody() {
        return body;
    }

}
