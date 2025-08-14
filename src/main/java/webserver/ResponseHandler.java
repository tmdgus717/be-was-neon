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
//        logger.info("Processing request: {}", httpRequestLine.getPath());
        logger.info("tmdgus {}",httpRequest.getHttpHeader().getCookie());
//        logger.info("SessionId is : {}",sessionId);

        return Router.match(httpRequest);
    }
}
