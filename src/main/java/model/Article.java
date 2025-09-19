package model;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Article {
    private static final Logger logger = LoggerFactory.getLogger(Article.class);

    private final String userId;
    private final String userName;
    private final String content;
    private final List<byte[]> images = new ArrayList<>();

    public Article(String userId, String userName, String content, List<byte[]> images) {
        this.userId = userId;
        this.userName = userName;
        this.content = content;
        images.stream()
            .map(bytes -> bytes.clone())
            .forEach(this.images::add);
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getContent() {
        return content;
    }

    public List<byte[]> getImages() {
        return images;
    }

    @Override
    public String toString() {
        return "Article{" +
            "userId='" + userId + '\'' +
            ", userName='" + userName + '\'' +
            ", content='" + content + '\'' +
            ", images=" + images +
            '}';
    }
}
