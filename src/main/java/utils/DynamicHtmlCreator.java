package utils;

import db.SessionStore;
import java.nio.charset.StandardCharsets;

public class DynamicHtmlCreator {

    private static final String LOGIN_BUTTON = "<a class=\"btn btn_contained btn_size_s\" href=\"/login\">로그인</a>";
    private static final String WRITE_BUTTON = "<a class=\"btn btn_contained btn_size_s\" href=\"/article\">글쓰기</a>";
    private static final String REGISTER_BUTTON =
        "<a class=\"btn btn_ghost btn_size_s\" href=\"/registration\">\n"
        + "              회원 가입\n"
        + "            </a>";
    private static final String LOGOUT_BUTTON = "<a class=\"btn btn_contained btn_size_s\" href=\"/logout\">로그아웃</a>";
    public static byte[] createDynamicHtml(byte[] body, String sessionId) {
        if (sessionId == null || sessionId.isEmpty()) {
            return body;
        }

        String userId = SessionStore.getSession(sessionId);
        // 바이트 배열을 문자열로 변환
        String htmlString = new String(body, StandardCharsets.UTF_8);

        //변경
        String dynamicUserId = "<p>" + userId + "</p>";
        htmlString = htmlString.replace(
            LOGIN_BUTTON, dynamicUserId);
        htmlString = htmlString.replace(REGISTER_BUTTON,LOGOUT_BUTTON);
        // 문자열을 바이트 배열로 변환
        byte[] updatedBody = htmlString.getBytes(StandardCharsets.UTF_8);

        return updatedBody;
    }
}