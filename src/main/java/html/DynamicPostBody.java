package html;

import db.Database;
import db.SessionStore;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import model.Article;
import model.Comment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DynamicPostBody {
    private static final Logger logger = LoggerFactory.getLogger(DynamicPostBody.class);
    public static byte[] create(byte[] body, Map<String, Object> model) {

        String htmlString = new String(body, StandardCharsets.UTF_8);

        // 1. 이미지 처리
        Object imageObj = model.get("image");
        if (imageObj == null || imageObj.toString().isBlank()) {
            // <img class="post__img" src="${image}" /> 를 제거
            htmlString = htmlString.replaceAll(
                "<img class=\"post__img\" src=\\\"\\$\\{image}\\\" ?/?>",
                ""
            );
        } else {
            htmlString = htmlString.replace("${image}", imageObj.toString());
        }

        // 2. 단일 값 치환 (닉네임, 본문, before/afterArticle 등)
        for (Map.Entry<String, Object> entry : model.entrySet()) {
            String key = entry.getKey();
            if (key.equals("comments") || key.equals("image")) continue;
            Object value = entry.getValue();
            htmlString = htmlString.replace("${" + key + "}", value.toString());
        }

        // 3. 댓글 렌더링
        if (model.get("comments") != null) {
            List<Comment> comments = (List<Comment>) model.get("comments");
            StringBuilder commentHtml = new StringBuilder();

            for (Comment c : comments) {
                commentHtml.append("<li class=\"comment__item\">")
                    .append("<div class=\"comment__item__user\">")
                    .append("<img class=\"comment__item__user__img\" src=\"../img/user.png\" />")
                    .append("<p class=\"comment__item__user__nickname\">")
                    .append(c.getUserName())
                    .append("</p>")
                    .append("</div>")
                    .append("<p class=\"comment__item__article\">")
                    .append(c.getContent())
                    .append("</p>")
                    .append("</li>");
            }

            htmlString = htmlString.replaceAll("(?s)\\{\\{#comments}}.*?\\{\\{/comments}}", commentHtml.toString());
        } else {
            // comments 가 없으면 전체 블록 제거
            htmlString = htmlString.replaceAll("(?s)\\{\\{#comments}}.*?\\{\\{/comments}}", "");
        }

        // 문자열을 바이트 배열로 변환
        return htmlString.getBytes(StandardCharsets.UTF_8);
    }
}
