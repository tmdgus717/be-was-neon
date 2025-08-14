package Service;

import http.HttpHeader;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.util.HttpHeaderName;
import java.io.IOException;
import java.util.Map;
import model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;
import webserver.SessionManager;

public class LoginService implements Service {
    private static final Logger logger = LoggerFactory.getLogger(LoginService.class);

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId)
        throws IOException {
        var httpRequestLine = httpRequest.getHttpRequestLine();
        var requestPath = httpRequestLine.getPath();

        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML , sessionId);

        return httpResponse;
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId)
        throws IOException {

        var httpBody = httpRequest.getHttpBody();
        Map<String, String> userInfo = httpBody.getHttpBody();

        String userId = userInfo.get("id");
        String password = userInfo.get("password");

        //contentLength만큼 httpBody를 가져온다
        if (User.login(userId, password)) {
            return loginSuccess(httpResponseBuilder, userId, sessionId);
        }

        return loginFail(httpResponseBuilder, sessionId);
    }

    private static HttpResponse loginSuccess(HttpResponseBuilder httpResponseBuilder, String userId, String sessionId)
        throws IOException {
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.INDEX_HTML, sessionId);

        // todo : session id를 생성하는 로직 구현
        var sid = SessionManager.createSession();
        SessionManager.addSessionStore(SessionManager.createSession(), userId);
        logger.info(sid);

        var cookieValue = String.format("sid=%s; Path=/;", sid);
        var httpHeader = httpResponse.getHttpHeader();
        httpHeader.addHeader(HttpHeaderName.SET_COOKIE.getKey(), cookieValue);
        logger.info(HttpHeaderName.SET_COOKIE.getKey());
        logger.info(httpHeader.toString());

        logger.debug(HttpHeaderName.SET_COOKIE.getKey());
        return httpResponse;
    }

    private static HttpResponse loginFail(HttpResponseBuilder httpResponseBuilder, String sessionId) throws IOException {
        return httpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.LOGIN_FAILED, sessionId);
    }

}
