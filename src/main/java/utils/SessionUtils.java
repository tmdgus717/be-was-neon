package utils;

import db.Database;
import db.SessionStore;
import java.util.UUID;
import model.User;

public class SessionUtils {

//    public static boolean isLoggedIn(HttpHeader header) {
//        return getValidSessionId(header) != null;
//    }

    public static String createSessionId() {
        return UUID.randomUUID().toString();
    }

    public static User getSessionUser(String sid) {
        return SessionStore.get(sid)                // Optional<String> (userId)
            .map(Database::findUserById)        // Optional<User>
            .orElse(null);                      // 없으면 null
    }
}
