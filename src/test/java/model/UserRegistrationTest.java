package model;

import static org.assertj.core.api.Assertions.assertThat;

import db.Database;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UserRegistrationTest {

    @Test
    @DisplayName("UserRegistration 클래스의 registration 메소드를 통해 Database에 제대로 들어가는지 확인")
    void registrationTest() throws UnsupportedEncodingException {
        Map<String, String> testMap = new HashMap<>();
        testMap.put("id", "1");
        testMap.put("nickname", "lsh");
        testMap.put("password", "1234");
        testMap.put("email", "tmdgus717@naver.com");

        UserRegistration.register(testMap);
        User user = Database.findUserById("1");
        assertThat(user.getUserId()).isEqualTo("1");
        assertThat(user.getName()).isEqualTo("lsh");
        assertThat(user.getPassword()).isEqualTo("1234");
        assertThat(user.getEmail()).isEqualTo("tmdgus717@naver.com");
    }

    @Test
    @DisplayName("login 코드 확인")
    void loginTest() throws UnsupportedEncodingException {
        String id = "1";
        String nickname = "lsh";
        String password = "1234";
        String email = "tmdgus717@naver.com";

        Map<String, String> testMap = new HashMap<>();
        testMap.put("id", id);
        testMap.put("nickname", nickname);
        testMap.put("password", password);
        testMap.put("email", email);

        UserRegistration.register(testMap);

        Map<String,String> userInfo = new HashMap<>();
        userInfo.put("id",id);
        userInfo.put("password", password);
        assertThat(UserRegistration.login(userInfo)).isTrue();
        userInfo.clear();
        userInfo.put("id",id);
        userInfo.put("password", password+1);
        assertThat(UserRegistration.login(userInfo)).isFalse();
        //없는 유저 아이디를 가져오면 어떻게 되는지 테스트
        userInfo.clear();
        userInfo.put("id",id+1);
        userInfo.put("password", password);
        assertThat(UserRegistration.login(userInfo)).isFalse();
    }
}
