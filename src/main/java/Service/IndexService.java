package Service;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import utils.RequestConstants;

public class IndexService implements Service {
    @Override
    public HttpResponse doGet(HttpRequest httpRequest,HttpResponseBuilder httpResponseBuilder, String sessionId)
        throws IOException {
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + RequestConstants.INDEX_HTML, sessionId);

        return httpResponse;
    }
}
