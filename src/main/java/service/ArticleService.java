package service;

import db.Database;
import db.SessionStore;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import java.util.Map;
import model.Article;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.RequestConstants;

public class ArticleService implements Service{
    private static final Logger logger = LoggerFactory.getLogger(ArticleService.class);

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        var httpRequestLine = httpRequest.getHttpRequestLine();
        var requestPath = httpRequestLine.getPath();

        return HttpResponseFactory.create(
            RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML , sessionId);
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId) throws IOException {
        var httpBody = httpRequest.getHttpBody();
        Map<String, String> articleInfo = httpBody.getHttpBody();
        var content = articleInfo.get("content");
        var userId = SessionStore.get(sessionId).orElseThrow();
        var user = Database.findUserById(userId);
        var initArticle = new Article(user.getUserId(), user.getName(), content);

        logger.debug(initArticle.toString());
        Database.addArticle(initArticle);

        return HttpResponseFactory.create(
            RequestConstants.DEFAULT_PATH + "/" + RequestConstants.INDEX_HTML, sessionId);
    }
}
