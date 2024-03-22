package webserver;

import java.io.UnsupportedEncodingException;
import model.HttpBody;
import model.HttpRequest;
import model.HttpStartLine;
import model.UserRegistration;

public class ResponseHandler {
    private static final String DEFAULT_PATH = "src/main/resources/static";
    private static final String INDEX_HTML = "/index.html";
    private static final String REGISTRATION = "/registration";
    private static final String CREATE = "/create";
    private static final String LOGIN = "/login";
    private static final String REDIRECT = "redirect:";
    private static final String GET = "GET";
    private static final String POST = "POST";
    public String select(HttpRequest httpRequest)
        throws UnsupportedEncodingException {

        HttpStartLine httpStartLine = httpRequest.getHttpStartLine();

        String requestPath = httpStartLine.getPath();
        String httpMethod = httpStartLine.getHttpMethod();

        if(httpMethod.equals(GET) && requestPath.contains(INDEX_HTML)){
            return DEFAULT_PATH + requestPath;
        }

        if (httpMethod.equals(GET) && requestPath.contains(REGISTRATION)) {
            return DEFAULT_PATH + requestPath + INDEX_HTML;
        }

        if (httpMethod.equals(GET) && requestPath.contains(LOGIN)) {
            return DEFAULT_PATH + requestPath + INDEX_HTML;
        }

        if (httpMethod.equals(GET) && requestPath.equals("/")) {
            return DEFAULT_PATH + INDEX_HTML;
        }

        if(httpMethod.equals(POST) && requestPath.contains(CREATE)){
            HttpBody httpBody = httpRequest.getHttpBody();
            UserRegistration.register(httpBody.getBody());
            return REDIRECT+INDEX_HTML;
        }

        if (httpMethod.equals(POST) && requestPath.contains(LOGIN)) {
            HttpBody httpBody = httpRequest.getHttpBody();
            if(UserRegistration.login(httpBody.getBody())){
                //여기서
                return REDIRECT+INDEX_HTML;
            }
            return REDIRECT+INDEX_HTML;
        }

        return DEFAULT_PATH + requestPath;
    }
}
