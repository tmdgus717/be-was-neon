package service;

import db.Database;
import http.HttpRequest;
import http.HttpResponse;
import java.io.IOException;
import java.util.Collection;
import model.User;

public class UserListService implements Service {

    @Override
    public HttpResponse doGet(HttpRequest httpRequest, String sessionId) throws IOException {
        var users = Database.findAll();
        //유저리스트를 출력하는 코드 작성
        return Service.super.doGet(httpRequest, sessionId);
    }

    @Override
    public HttpResponse doPost(HttpRequest httpRequest, String sessionId) throws IOException {
        return Service.super.doPost(httpRequest, sessionId);
    }
}
