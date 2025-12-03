package db;

import model.Article;
import model.User;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Database {

    private static Map<String, User> users = new HashMap<>();
    private static Map<Long, Article> articles = new HashMap<>();
    private static Long articleId = 0L;

    public static void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    public static User findUserById(String userId) {
        return users.get(userId);
    }

    public static Collection<User> findAll() {
        return users.values();
    }

    public static void addArticle(Article article) {
        articles.put(articleId++, article);
    }

    public static Optional<Article> getArticleByID(Long id) {
        return Optional.ofNullable(articles.get(id));
    }

    public static Optional<Article> findLatestArticle() {
        return articles.entrySet().stream()
            .max(Map.Entry.comparingByKey())
            .map(Map.Entry::getValue);
    }
}
