package webserver;

import db.SessionStore;
import http.HttpHeader;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SessionManager {

    public static String isLoggedIn(HttpHeader httpHeader) {
        //쿠키 정보를 가져온다
        String sid = httpHeader.getCookie();
        if(sid == null || sid.isEmpty()) return null;

        //쿠키 정보를 통해 세션에 정보가 있는지 비교한다.
        // 정규표현식 패턴
        Pattern pattern = Pattern.compile("sid=([^;]+)");

        // 입력 문자열에서 패턴 매칭
        Matcher matcher = pattern.matcher(sid);

        // sid 값 추출
        if (matcher.find()) {
            sid = matcher.group(1);
        } else {
            return null;
        }

        if (SessionStore.checkSession(sid)) {
            return sid;
        } else {
            return null;
        }
    }

    public static String createSession() {
        String sessionId;
        do {
            sessionId = UUID.randomUUID().toString();
        } while (SessionStore.checkSession(sessionId));
        return sessionId;
    }

    public static void addSessionStore(String sessionId, String userId) {
        // 세션 스토어에 sessionId, userId 저장
        SessionStore.addSession(sessionId, userId);
    }

}
