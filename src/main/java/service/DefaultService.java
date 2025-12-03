package service;

import html.TemplateEngine;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import http.HttpRequestLine;
import java.io.IOException;
import utils.RequestConstants;

public class DefaultService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpRequestLine();
        String requestPath = httpRequestLine.getPath();

        String templatePath = RequestConstants.DEFAULT_PATH + requestPath;
        //동적 HTML
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, null);

        return HttpResponseFactory.forward(RequestConstants.DEFAULT_PATH + requestPath, rendered);
    }
}
