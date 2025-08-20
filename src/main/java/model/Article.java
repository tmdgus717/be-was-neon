package model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Article {
    private static final Logger logger = LoggerFactory.getLogger(Article.class);

    private String userId;
    private String userName;
    private String content;

    public Article(String userId, String userName, String content) {
        this.userId = userId;
        this.userName = userName;
        this.content = content;
    }

    @Override
    public String toString() {
        return "Article{" +
            "userId='" + userId + '\'' +
            ", userName='" + userName + '\'' +
            ", content='" + content + '\'' +
            '}';
    }
}
