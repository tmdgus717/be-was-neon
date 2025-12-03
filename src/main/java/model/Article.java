package model;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Article {
    private static final Logger logger = LoggerFactory.getLogger(Article.class);

    private Long id;
    private String userId;
    private String userName;
    private String content;
    private byte[] image;
    private final List<Comment> comments = new ArrayList<>();

    public Article(String userId, String userName, String content, byte[] image) {
        this.userId = userId;
        this.userName = userName;
        this.content = content;
        this.image = image;
    }

    public Long getId() {
        return id;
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

    public byte[] getImage() {
        return image;
    }

    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public String toString() {
        return "Article{" +
            "userId='" + userId + '\'' +
            ", userName='" + userName + '\'' +
            ", content='" + content + '\'' +
            ", image=" + image +
            '}';
    }
}
