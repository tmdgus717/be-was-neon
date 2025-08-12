package Service;

import http.HttpBody;
import http.HttpRequest;
import http.HttpRequestLine;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import java.util.Map;
import model.UserRegistration;
import utils.RequestConstants;
import webserver.SessionManager;

public class LoginService implements Service {

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId)
        throws IOException {
        HttpRequestLine httpRequestLine = httpRequest.getHttpRequestLine();
        String requestPath = httpRequestLine.getPath();

        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML);

        return httpResponse;
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId)
        throws IOException {
        HttpBody httpBody = httpRequest.getHttpBody();
        Map<String, String> userInfo = httpBody.getHttpBody();
        String id = userInfo.get("id");
        String password = userInfo.get("password");
        //contentLength만큼 httpBody를 가져온다
        if (UserRegistration.login(id, password)) {
            // todo : session id를 생성하는 로직 구현
            HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
                RequestConstants.REDIRECT + RequestConstants.INDEX_HTML);

            // todo : session id를 생성하는 로직 구현
            SessionManager sessionManager = new SessionManager();
            String sid = sessionManager.createSession();
            sessionManager.addSessionStore(sid, id);

            // todo : session값을 response에 넣어서 세팅하는 코드
            httpResponse.getHttpHeader()
                .addHeader(RequestConstants.SET_COOKIE, "sid=" + sid + "; Path=/");

            return httpResponse;
        }
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.LOGIN_FAILED);
        return httpResponse;
    }
}
