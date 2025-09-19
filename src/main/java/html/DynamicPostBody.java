package html;

import db.Database;
import db.SessionStore;
import java.nio.charset.StandardCharsets;
import java.util.List;
import model.Article;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DynamicPostBody {
    private static final Logger logger = LoggerFactory.getLogger(DynamicHeader.class);
    public static byte[] create(byte[] body, Long articleId) {

        Article article = Database.getArticleByID(articleId);
        String author = article.getUserName();
        String content = article.getContent();
        List<byte[]> images = article.getImages();

        String htmlString = new String(body, StandardCharsets.UTF_8);

        //여기에 동적으로 가져오는 코드 구현
        //comment는 제외하고

        // 문자열을 바이트 배열로 변환
        byte[] updatedBody = htmlString.getBytes(StandardCharsets.UTF_8);

        return updatedBody;
    }
}
