package webserver;

import Service.IndexService;
import Service.LoginService;
import Service.UserRegistrationService;
import Service.CreateService;
import Service.LogoutService;
import Service.DefaultService;
import Service.Service;
import http.HttpResponseBuilder;
import java.io.IOException;
import java.util.Map;
import http.HttpBody;
import http.HttpHeader;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpStartLine;
import model.UserRegistration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;

public class ResponseHandler {
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

   private Service service;

    public HttpResponse select(HttpRequest httpRequest)
        throws IOException {
        HttpStartLine httpStartLine = httpRequest.getHttpStartLine();
        String requestPath = httpStartLine.getPath();
        HttpHeader httpHeader = httpRequest.getHttpHeader();
        String sessionId = SessionManager.isLoggedIn(httpHeader);

        HttpResponseBuilder httpResponseBuilder = new HttpResponseBuilder(sessionId);
        if (requestPath.equals("/")) {
            service = new IndexService();
        }
        
        else if (requestPath.endsWith("/registration")) {
            service = new UserRegistrationService();
        }

        else if (requestPath.endsWith("/login")) {
            service = new LoginService();
        }

        else if(requestPath.endsWith("/create")){
            service = new CreateService();
        }

        else if (requestPath.endsWith("/logout")) {
            service = new LogoutService();
        }

        else{
            service = new DefaultService();
        }
        return service.service(httpRequest,httpResponseBuilder);
    }
}