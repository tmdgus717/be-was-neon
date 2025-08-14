package Service;

import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import http.util.HttpHeaderName;
import java.io.IOException;
import utils.RequestConstants;

public class LogoutService implements Service{

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, HttpResponseBuilder httpResponseBuilder,
        String sessionId) throws IOException {
        HttpResponse httpResponse = httpResponseBuilder.getHttpResponse(
            RequestConstants.REDIRECT + RequestConstants.INDEX_HTML, sessionId);
        //TODO:여기서 세션에 있는지 확인하는 로직이랑 세션스토에이 있는 값 삭제하는 로직 추가
        httpResponse.getHttpHeader().addHeader(HttpHeaderName.SET_COOKIE.getKey(), "sid="+sessionId+"+; Max-Age=0");
        return httpResponse;
    }
}
