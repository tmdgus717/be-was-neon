package webserver;

import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ResponseHandlerTest {

    @Test
    @DisplayName("random session id 생성 테스트")
    void createSessionIdTest() {
        UUID sessionId = UUID.randomUUID();
        System.out.println("1. 세션 ID: " + sessionId);
        sessionId = UUID.randomUUID();
        System.out.println("2. 세션 ID: " + sessionId);

    }
}
