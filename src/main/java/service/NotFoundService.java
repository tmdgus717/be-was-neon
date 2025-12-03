package service;

import html.TemplateEngine;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import utils.RequestConstants;

public class NotFoundService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {

        String templatePath = RequestConstants.DEFAULT_PATH + RequestConstants.NOT_FOUND_HTML;
        //동적 HTML
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, null);

        HttpResponse httpResponse = HttpResponseFactory.forward(
            RequestConstants.DEFAULT_PATH + RequestConstants.NOT_FOUND_HTML, rendered);
        return httpResponse;
    }
}
