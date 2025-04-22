package Service;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.HttpStartLine;
import java.io.IOException;
import utils.RequestConstants;

public class UserRegistrationService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder, String sessionId)
        throws IOException {
        HttpStartLine httpStartLine = httpRequest.getHttpStartLine();
        String requestPath = httpStartLine.getPath();

        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML);
        return httpResponse;

    }
}