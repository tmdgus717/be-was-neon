package model;

import db.Database;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class UserRegistration {

    //문자열 상수로 변경
    private static final String USER_ID ="id";
    private static final String NICKNAME = "nickname";
    private static final String PASSWORD = "password";
    private static final String EMAIL = "email";
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    public static boolean register(Map<String, String> requestInfo)
        throws UnsupportedEncodingException {
        String userId = requestInfo.get(USER_ID);
        String name = requestInfo.get(NICKNAME);
        String password = requestInfo.get(PASSWORD);
        String email = requestInfo.get(EMAIL);
        logger.debug("register userId is : {}", userId);
        logger.debug("register name is : {}", name);
        logger.debug("register password is : {} ", password);
        logger.debug("register email is : {}", email);

        //유저 객체 생성
        User user = new User(userId, password, name, email);

        //데이터 베이스에 저장
        Database.addUser(user);
        return true;
    }
}
