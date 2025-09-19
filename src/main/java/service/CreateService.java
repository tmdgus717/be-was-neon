package service;

import http.HttpBody;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import model.UserRegistration;
import utils.RequestConstants;

public class CreateService implements Service{
    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId)
        throws IOException {
        HttpBody httpBody = httpRequest.getHttpBody();
        UserRegistration.register(httpBody.parseFormUrlEncoded());

        HttpResponse httpResponse = HttpResponseFactory.create(
            RequestConstants.REDIRECT + RequestConstants.INDEX_HTML, sessionId);

        return httpResponse;
    }
}
