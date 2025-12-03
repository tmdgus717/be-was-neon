package service;

import db.SessionStore;
import html.TemplateEngine;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import http.util.HttpHeaderName;
import java.io.IOException;
import java.util.Map;
import model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;
import utils.SessionUtils;

public class LoginService implements Service {
    private static final Logger logger = LoggerFactory.getLogger(LoginService.class);

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId)
        throws IOException {
        var httpRequestLine = httpRequest.getHttpRequestLine();
        var requestPath = httpRequestLine.getPath();

        String templatePath = RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML;
        //동적 HTML
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, null);

        HttpResponse httpResponse = HttpResponseFactory.forward(templatePath, rendered);

        return httpResponse;
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId)
        throws IOException {

        var httpBody = httpRequest.getHttpBody();
        Map<String, String> userInfo = httpBody.parseFormUrlEncoded();

        String userId = userInfo.get("id");
        String password = userInfo.get("password");

        //contentLength만큼 httpBody를 가져온다
        if (User.login(userId, password)) {
            return loginSuccess(userId);
        }

        return loginFail();
    }

    private static HttpResponse loginSuccess(String userId)
        throws IOException {

        HttpResponse httpResponse = HttpResponseFactory.redirect(
            "/index");

        // todo : session id를 생성하는 로직 구현
        var sid = SessionUtils.createSessionId();
        SessionStore.add(sid, userId);
        logger.info(sid);

        var cookieValue = String.format("sid=%s; Path=/;", sid);
        var httpHeader = httpResponse.getHttpHeader();
        httpHeader.addHeader(HttpHeaderName.SET_COOKIE.getKey(), cookieValue);

        logger.info(HttpHeaderName.SET_COOKIE.getKey());
        logger.info(httpHeader.toString());
        logger.debug(HttpHeaderName.SET_COOKIE.getKey());

        return httpResponse;
    }

    private static HttpResponse loginFail() throws IOException {
        return HttpResponseFactory.redirect(
            RequestConstants.REDIRECT + RequestConstants.LOGIN_FAILED_HTML);
    }

}
