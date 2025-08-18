package service;

import db.SessionStore;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.util.HttpHeaderName;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;
import webserver.ResponseHandler;

public class LogoutService implements Service{

    private static final Logger logger = LoggerFactory.getLogger(LogoutService.class);

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        HttpResponse httpResponse = HttpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.INDEX_HTML, sessionId);
        //TODO:여기서 세션에 있는지 확인하는 로직이랑 세션스토에이 있는 값 삭제하는 로직 추가
        httpResponse.getHttpHeader().addHeader(HttpHeaderName.SET_COOKIE.getKey(), "sid="+sessionId+"+; Max-Age=0");
        SessionStore.delete(sessionId);
        return httpResponse;
    }
}
