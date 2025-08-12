package webserver;

import Service.Service;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseBuilder;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import Service.*;

public class Router {
    private static final Map<String, Service> routeMap = new HashMap<>();
    private static final Service defaultService = new DefaultService();

    private Router() {
        throw new AssertionError();
    }
    // 정적 초기화로 경로와 서비스 매핑
    static {
        routeMap.put("/", new IndexService());
        routeMap.put("/registration", new UserRegistrationService());
        routeMap.put("/login", new LoginService());
        routeMap.put("/create", new CreateService());
        routeMap.put("/logout", new LogoutService());
    }

    public static HttpResponse match(HttpRequest httpRequest, HttpResponseBuilder builder) throws IOException {
        var path = httpRequest.getHttpRequestLine().getPath();
        var service = routeMap.getOrDefault(path, defaultService);
        return service.process(httpRequest, builder);
    }
}
