package db;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SessionStore {
    private static final Logger logger = LoggerFactory.getLogger(SessionStore.class);

    private static final Map<String, String> sessions = new ConcurrentHashMap<>();

    //select,insert,delete
    public static Optional<String> get(String key) {
        logger.info(sessions.get(key));
        // key가 null이면 바로 empty
        if (key == null) return Optional.empty();
        return Optional.ofNullable(sessions.get(key));
    }

    public static void add(String sessionId, String userId) {
        sessions.put(sessionId, userId);
    }

    public static boolean contains(String key) {
        if (key == null) return false;
        return sessions.containsKey(key);
    }

    public static void delete(String sessionId) {
        sessions.remove(sessionId);
    }

    public static int size() {
        return sessions.size();
    }
}
