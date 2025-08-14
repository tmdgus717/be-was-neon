package Service;

import http.HttpBody;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import model.UserRegistration;
import utils.RequestConstants;

public class CreateService implements Service{
    @Override
    public HttpResponse doPost(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId)
        throws IOException {
        HttpBody httpBody = httpRequest.getHttpBody();
        UserRegistration.register(httpBody.getHttpBody());
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.INDEX_HTML, sessionId);

        return httpResponse;
    }
}
