package service;

import html.TemplateEngine;
import http.HttpBody;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import model.UserRegistration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;

public class CreateService implements Service{
    private static final Logger logger = LoggerFactory.getLogger(CreateService.class);

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId)
        throws IOException {
        HttpBody httpBody = httpRequest.getHttpBody();
        UserRegistration.register(httpBody.parseFormUrlEncoded());

        return HttpResponseFactory.redirect(
            "/index");
    }
}
