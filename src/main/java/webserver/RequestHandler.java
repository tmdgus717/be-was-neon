package webserver;

import http.HttpRequestBuilder;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import http.HttpRequest;
import http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RequestHandler implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    private Socket connection;

    public RequestHandler(Socket connectionSocket) {
        this.connection = connectionSocket;
    }

    public void run() {// Runnable : run 메서드를 구현
        logger.debug("New Client Connect! Connected IP : {}, Port : {}",
            connection.getInetAddress(),
            connection.getPort());

        try (InputStream in = connection.getInputStream(); OutputStream out = connection.getOutputStream()) {
            // TODO 사용자 요청에 대한 처리는 이 곳에 구현하면 된다.
            BufferedInputStream bis = new BufferedInputStream(in);
            //http Request 정보 설정
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            HttpRequest httpRequest = httpRequestBuilder.getHttpRequest(bis);
;
            //HTTP Response 정보 설정
            ResponseHandler responseHandler = new ResponseHandler();
            //requestUri 를 통해서 해당하는 동작 실행 + HttpMethod 를 통해 실행할 동작을 찾는다.
            HttpResponse httpResponse = responseHandler.select(httpRequest);
//            에러 발생 가능
//            sendResponse만 OutputStream 을 가지고 있는 객체
            ResponseSender responseSender = new ResponseSender();
            responseSender.send(out, httpResponse);

        } catch (IOException e) {
            logger.error(e.getMessage());
            e.printStackTrace();
        }
    }
}
