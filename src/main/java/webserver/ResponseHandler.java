package webserver;

import http.HttpResponseBuilder;
import java.io.IOException;
import http.HttpRequest;
import http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResponseHandler {
    private static final Logger logger = LoggerFactory.getLogger(ResponseHandler.class);

    private ResponseHandler() {
        throw new AssertionError();
    }

    public static HttpResponse handle(HttpRequest httpRequest) throws IOException {

        var httpRequestLine = httpRequest.getHttpRequestLine();
        logger.info("Processing request: {}", httpRequestLine.getPath());

        var sessionId = SessionManager.isLoggedIn(httpRequest.getHttpHeader());
        logger.info("SessionId is : {}",sessionId);

        HttpResponseBuilder httpResponseBuilder = new HttpResponseBuilder(sessionId);

        return Router.match(httpRequest, httpResponseBuilder);
    }
}
