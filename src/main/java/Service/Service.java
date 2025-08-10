package Service;

import http.HttpHeader;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.HttpRequestLine;
import http.util.HttpMethod;
import java.io.IOException;
import utils.RequestConstants;
import webserver.SessionManager;

public interface Service {

    default HttpResponse service(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder)
        throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpStartLine();
        HttpHeader httpHeader = httpRequest.getHttpHeader();
        String sessionId = SessionManager.isLoggedIn(httpHeader);

        if (httpRequestLine.getHttpMethod().equals(HttpMethod.GET)) {
            return doGet(httpRequest, httpResponseBuilder, sessionId);
        }
        if (httpRequestLine.getHttpMethod().equals(HttpMethod.POST)) {
            return doPost(httpRequest, httpResponseBuilder, sessionId);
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
