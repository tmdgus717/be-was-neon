package db;

import java.util.HashMap;
import java.util.Map;
import model.User;

public class SessionStore {
    private static Map<String, String> sessions = new HashMap<>();

    public static void addSession(String sessionId, User user) {
        sessions.put(sessionId, user.getUserId());
    }

    public static boolean findSession(String sessionId, String userId) {
        String sessionUserId = sessions.get(sessionId);
        if (userId.equals(sessionUserId)) {
            return true;
        }
        return false;
    }
}
