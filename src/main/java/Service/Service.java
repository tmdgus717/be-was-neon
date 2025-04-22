package handler;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.HttpStartLine;
import java.io.IOException;
import utils.RequestConstants;

public interface Service {
    default public void service(HttpRequest httpRequest){
        HttpStartLine httpStartLine = httpRequest.getHttpStartLine();
        if(httpStartLine.getHttpMethod().equals(RequestConstants.GET)){
            doGet(httpRequest);
        }
        if (httpStartLine.getHttpMethod().equals(RequestConstants.POST)){
            doPost(httpRequest);
        }
    };
    default public HttpResponse doGet(HttpRequest httpRequest){
        return null;
    };
    default public void doPost(HttpRequest httpRequest){};

    HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder)
        throws IOException;
}
