package db;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import model.User;
import model.UserRegistration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class DatabaseTest {

    @Test
    @DisplayName("DB에 없는 값 가져오면 어떻게 되는지 테스트")
    void findByUserIdTest() throws UnsupportedEncodingException {
        String id = "1";
        String password = "1234";
        String nickname = "lsh";
        String email = "tmdgus717@naver.com";

        Database.addUser(new User(id,password,nickname,email));

        assertThat(Database.findUserById("1").getName()).isEqualTo("lsh");
        assertThat(Database.findUserById("2")).isNull();
    }
}
