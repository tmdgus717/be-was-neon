package model;

import db.Database;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;
import webserver.SessionManager;

public class UserRegistration {

    //문자열 상수로 변경
    private static final String USER_ID ="id";
    private static final String NICKNAME = "nickname";
    private static final String PASSWORD = "password";
    private static final String EMAIL = "email";
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);

    public static boolean register(Map<String, String> requestInfo)
        throws UnsupportedEncodingException {
        logger.debug("register userId is : "+requestInfo.get(USER_ID)); // ?
        String userId = requestInfo.get(USER_ID);
        String name = requestInfo.get(NICKNAME);
        String password = requestInfo.get(PASSWORD);
        String email = requestInfo.get(EMAIL);

        //유저 객체 생성
        User user = new User(userId, password, name, email);

        //데이터 베이스에 저장
        Database.addUser(user);
        return true;
    }
    public static boolean login(String id, String password) {
        User user = Database.findUserById(id);
        logger.debug("login userId is : "+id);
        if(user == null || !user.getUserId().equals(id) || !user.getPassword().equals(password)) return false;
        return true;
    }
}