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

    private Router() {
        throw new AssertionError();
    }

    static {
        routeMap.put("/", new IndexService());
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
        logger.debug("Router Path : {}", path);

        var service = routeMap.getOrDefault(path, defaultService);
        return service.process(httpRequest, sid);
    }
}
