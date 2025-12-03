package service;

import db.Database;
import db.SessionStore;
import html.TemplateEngine;
import http.HttpBody;
import http.HttpHeader;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import http.util.ContentType;
import http.util.Part;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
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

        String templatePath = RequestConstants.DEFAULT_PATH + requestPath + RequestConstants.INDEX_HTML;
        //동적 HTML
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, null);

        return HttpResponseFactory.forward(templatePath , rendered);
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId) throws IOException {
        var httpBody = httpRequest.getHttpBody();
        HttpHeader httpHeader = httpRequest.getHttpHeader();
        String contentType = httpHeader.getContentType();
        String boundary = extractBoundary(contentType);

        //parts 들을 가져옵니다.
        var parts = httpBody.parseMultiPartForm(boundary);

        //콘텐츠를 가져옵니다
        Part content = parts.stream()
            .filter(p -> "content".equals(p.getName()))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("content 파트 없음"));

        Part file = parts.stream()
            .filter(p -> "file".equals(p.getName()))
            .findFirst()
            .orElse(null);

        List<byte[]> images = new ArrayList<>();
        if (Objects.nonNull(file)){
            images.add(file.getContent());
        }

        var userId = SessionStore.get(sessionId).orElseThrow();
        var user = Database.findUserById(userId);
        var initArticle = new Article(user.getUserId(), user.getName(), new String(content.getContent()),
            images.get(0));

        logger.debug(initArticle.toString());
        Database.addArticle(initArticle);

        return HttpResponseFactory.redirect(
            "/index");
    }

    private static final Pattern BOUNDARY_REGEX =
        Pattern.compile("boundary=(?:\"([^\"]+)\"|([^;\\s]+))", Pattern.CASE_INSENSITIVE);

    public static String extractBoundary(String contentTypeHeader) {
        if (contentTypeHeader == null) return null;
        Matcher m = BOUNDARY_REGEX.matcher(contentTypeHeader);
        if (!m.find()) return null;
        String quoted = m.group(1);
        String unquoted = m.group(2);
        return (quoted != null ? quoted : unquoted).trim();
    }
}
