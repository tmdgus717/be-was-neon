package db;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SessionStore {
    private static final Logger logger = LoggerFactory.getLogger(SessionStore.class);

    private static Map<String, String> sessions = new HashMap<>();

    public static void addSession(String sessionId, String userId) {
        logger.debug(sessionId);
        logger.debug(userId);
        sessions.put(sessionId, userId);
    }

    public static String getSession(String sessionId){
        if (checkSession(sessionId)) {
            return sessions.get(sessionId);
        }
        return null;
    }

    public static boolean checkSession(String sessionId) {
        return sessions.containsKey(sessionId);
    }
}
