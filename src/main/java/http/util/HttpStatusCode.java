package http.util;

public enum HttpStatusCode {
    OK(200, "OK");
    private final int statusCode;
    private final String reasonPhrase;

    HttpStatusCode(int statusCode, String reasonPhrase) {
        this.statusCode = statusCode;
        this.reasonPhrase = reasonPhrase;
    }
}
