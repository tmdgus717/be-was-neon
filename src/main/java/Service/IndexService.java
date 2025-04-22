package handler;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import utils.RequestConstants;

public class IndexService implements Service {
    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder)
        throws IOException {
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + RequestConstants.INDEX_HTML);
        return httpResponse;
    }
}