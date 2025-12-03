package webserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import service.Service;
import http.HttpRequest;
import http.HttpResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import service.*;

public class Router {
    private static final Logger logger = LoggerFactory.getLogger(Router.class);
    private static final Map<String, Service> routeMap = new HashMap<>();
    private static final Service defaultService = new DefaultService();
    private static final Service notFoundService = new NotFoundService();

    private Router() {
        throw new AssertionError();
    }

    // 화이트리스트 (favicon, css, js, img, robots.txt 등)
    private static final String[] WHITE_LIST = {
        "/favicon.ico",
        "/global.css",
        "/main.css",
        "/reset.css",
        "/img"
    };

    static {
        routeMap.put("/", new IndexService());
        routeMap.put("/index", new IndexService());
        routeMap.put("/registration", new UserRegistrationService());
        routeMap.put("/login", new LoginService());
        routeMap.put("/create", new CreateService());
        routeMap.put("/logout", new LogoutService());
        routeMap.put("/user/list", new UserListService());
        routeMap.put("/article", new ArticleService());
    }

    /**
     * HttpRequestLine 의 정보를 통해 서비스와 매치하고 서비스 실행
     * @param httpRequest
     * @param sid
     * @return httpResponse
     * @throws IOException
     */
    public static HttpResponse match(HttpRequest httpRequest, String sid) throws IOException {
        var path = httpRequest.getHttpRequestLine().getPath();

        //리소스 요청 처리
        for (String wl : WHITE_LIST) {
            if (path.startsWith(wl)) {
                return defaultService.process(httpRequest, sid);
            }
        }

        logger.debug("Router Path : {}", path);

        var service = routeMap.getOrDefault(path, notFoundService);
        return service.process(httpRequest, sid);
    }
}
