package service;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import http.HttpRequestLine;
import java.io.IOException;
import utils.RequestConstants;

public class NotFoundService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpRequestLine();
        String requestPath = httpRequestLine.getPath();
        HttpResponse httpResponse = HttpResponseFactory.create(
            RequestConstants.DEFAULT_PATH + RequestConstants.NOT_FOUND_HTML, sessionId);
        return httpResponse;
    }
}
