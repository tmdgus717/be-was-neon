package http.util;

public enum HttpStatusCode {
    //100 정보
    CONTINUE(100, "Continue"),
    SWITCHING_PROTOCOLS(101, "Switching Protocols"),
    //200 성공
    OK(200, "OK"),
    CREATED(201, "Created"),
    ACCEPTED(202, "Accepted");
    //300 리다이렉션
    //400 클라이언트 에러
    //500 서버 에러
    private final int statusCode;
    private final String reasonPhrase;

    HttpStatusCode(int statusCode, String reasonPhrase) {
        this.statusCode = statusCode;
        this.reasonPhrase = reasonPhrase;
    }
}
