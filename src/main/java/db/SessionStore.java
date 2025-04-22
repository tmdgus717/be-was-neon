package db;

import java.util.HashMap;
import java.util.Map;
import model.User;

public class SessionStore {
    private static Map<String, String> sessions = new HashMap<>();

    public static void addSession(String sessionId, String userId) {
        System.out.println(sessionId);
        System.out.println(userId);
        sessions.put(sessionId, userId);
    }
    public static boolean checkSession(String sessionId) {
        return sessions.containsKey(sessionId);
    }
    public static String getSession(String sessionId){
        if (checkSession(sessionId)) {
            return sessions.get(sessionId);
        }
        return null;
    }
}
