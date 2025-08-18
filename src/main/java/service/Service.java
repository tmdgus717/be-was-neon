package service;

import http.HttpRequest;
import http.HttpResponse;
import http.util.HttpMethod;
import java.io.IOException;
import utils.SessionUtils;

public interface Service {

    default HttpResponse process(HttpRequest httpRequest, String sessionId)
        throws IOException {
        var httpRequestLine = httpRequest.getHttpRequestLine();

        if (httpRequestLine.getHttpMethod() == HttpMethod.GET) {
            return doGet(httpRequest, sessionId);
        }
        if (httpRequestLine.getHttpMethod() == HttpMethod.POST) {
            return doPost(httpRequest, sessionId);
        }
        return null;
    }

    default HttpResponse doGet(HttpRequest httpRequest, String sessionId)
        throws IOException{
        return null;
    }
    default HttpResponse doPost(HttpRequest httpRequest, String sessionId)
        throws IOException{
        return null;
    }
}
