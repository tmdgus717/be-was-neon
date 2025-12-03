package service;

import db.Database;
import html.TemplateEngine;
import http.HttpRequest;
import http.HttpResponse;
import http.HttpResponseFactory;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import model.Article;
import utils.RequestConstants;

public class IndexService implements Service {
    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId)
        throws IOException {

        // 1. articleId 가져오기 (쿼리 파라미터에서 id 추출)
        Optional<String> idParamOpt = httpRequest.getHttpRequestLine().getQueryParam("id");

        Long articleId = idParamOpt
            .map(Long::parseLong) // 값이 있으면 Long 변환
            .orElse(0L);          // 없으면 기본값 0L

        // 2. DB에서 데이터 조회
        Article article = Database.getArticleByID(articleId).orElse(null);

        // 3. 모델 데이터 구성
        Map<String, Object> model = new HashMap<>();
        if (article != null){
            model.put("nickname", article.getUserName());   // 작성자
            model.put("content", article.getContent());     // 글 본문
            model.put("image", article.getImage());         // 글 이미지
            model.put("comments", article.getComments()); //comments
            model.put("beforeArticle", article.getId() - 1L);
            model.put("afterArticle", article.getId() + 1L);
        }

        // 템플릿 경로
        String templatePath = RequestConstants.DEFAULT_PATH + "/main" + RequestConstants.INDEX_HTML;

        // 동적 HTML 생성
        byte[] rendered = TemplateEngine.render(templatePath, sessionId, model);

        // 응답 반환
        return HttpResponseFactory.forward(templatePath, rendered);
    }
}
