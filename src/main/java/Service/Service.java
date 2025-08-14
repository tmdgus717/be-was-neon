package Service;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.util.HttpMethod;
import java.io.IOException;
import webserver.SessionManager;

public interface Service {

    default HttpResponse process(HttpRequest httpRequest)
        throws IOException {
        var httpRequestLine = httpRequest.getHttpRequestLine();
        var httpHeader = httpRequest.getHttpHeader();
        var sessionId = SessionManager.isLoggedIn(httpHeader);

        if (httpRequestLine.getHttpMethod() == HttpMethod.GET) {
            return doGet(httpRequest, sessionId);
        }
        if (httpRequestLine.getHttpMethod() == HttpMethod.POST) {
            return doPost(httpRequest, sessionId);
        }
        return null;
    }

    default HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder, String sessionId)
        throws IOException{
        return null;
    }
    default HttpResponse doPost(HttpRequest httpRequest,HttpResponseBuilder httpResponseBuilder, String sessionId)
        throws IOException{
        return null;
    }
}
