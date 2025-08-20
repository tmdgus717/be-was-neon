package utils;


import java.util.UUID;

public class SessionUtils {



    public static String createSessionId() {
        return UUID.randomUUID().toString();
    }

}
