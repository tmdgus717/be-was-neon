package service;

import html.TemplateEngine;
import http.HttpRequest;
import http.HttpRequestLine;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import utils.RequestConstants;

public class UserRegistrationService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpRequestLine();
        String requestPath = httpRequestLine.getPath();

        String templatePath = RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML;
        //동적 HTML
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, null);

        HttpResponse httpResponse = HttpResponseFactory.forward(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML, rendered);
        return httpResponse;

    }
}
