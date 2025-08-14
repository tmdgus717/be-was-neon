package Service;

import http.HttpRequest;
import http.HttpRequestLine;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import utils.RequestConstants;

public class UserRegistrationService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder, String sessionId)
        throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpRequestLine();
        String requestPath = httpRequestLine.getPath();

        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML, sessionId);
        return httpResponse;

    }
}
