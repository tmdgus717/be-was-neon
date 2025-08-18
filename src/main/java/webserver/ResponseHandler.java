package webserver;

import java.io.IOException;
import http.HttpRequest;
import http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.CookieUtils;

public class ResponseHandler {
    private static final Logger logger = LoggerFactory.getLogger(ResponseHandler.class);

    private ResponseHandler() {
        throw new AssertionError();
    }

    public static HttpResponse handle(HttpRequest httpRequest) throws IOException {
        String cookieHeader = httpRequest.getHttpHeader().getCookie(); // ex) sid="abc%2D123"; theme=dark
        String sid = CookieUtils.getCookieValue(cookieHeader, "sid").orElse(null);
        logger.info("sid={}", sid);

        return Router.match(httpRequest,sid);
    }

}
