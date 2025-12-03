package html;

import db.SessionStore;
import java.nio.charset.StandardCharsets;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import service.LoginService;
import utils.SessionUtils;

public class DynamicHeader {
    private static final Logger logger = LoggerFactory.getLogger(DynamicHeader.class);
    private static final String LOGIN_BUTTON = "<a class=\"btn btn_contained btn_size_s\" href=\"/login\">로그인</a>";
    private static final String WRITE_BUTTON = "<a class=\"btn btn_contained btn_size_s\" href=\"/article\">글쓰기</a>";
    private static final String REGISTER_BUTTON =
        "<a class=\"btn btn_ghost btn_size_s\" href=\"/registration\">\n"
        + "              회원 가입\n"
        + "            </a>";
    private static final String LOGOUT_BUTTON = "<a class=\"btn btn_ghost btn_size_s\" href=\"/logout\">로그아웃</a>";

    public static byte[] create(byte[] body, String sessionId) {
        if (sessionId == null || sessionId.isEmpty()) {
            return body;
        }

        logger.debug("sessionId is : {}", sessionId);
        String userId = SessionStore.get(sessionId).get();
        logger.debug("userID is : {}", userId);

        String htmlString = new String(body, StandardCharsets.UTF_8);

        //AI 가 꾸며준 코드
//        String dynamicUserId = "<p>" + userId + "</p>";
        String dynamicUserId =
            "<span class='user-pill' " +
                "style='display:inline-flex;align-items:center;gap:6px;" +
                "padding:6px 10px;margin-right:8px;border-radius:9999px;" +
                "background:#eef2ff;color:#3730a3;font-weight:600;font-size:16px;line-height:1;'>" +
                "<span aria-hidden='true' style='font-size:14px;'>👤</span>" +
                "<span>" + userId + "</span>" +
                "</span>";

        htmlString = htmlString.replace(LOGIN_BUTTON,dynamicUserId + WRITE_BUTTON);
        htmlString = htmlString.replace(REGISTER_BUTTON,LOGOUT_BUTTON);

        // 문자열을 바이트 배열로 변환
        byte[] updatedBody = htmlString.getBytes(StandardCharsets.UTF_8);

        return updatedBody;
    }
}
