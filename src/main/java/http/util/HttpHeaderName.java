package http.util;

public enum HttpHeaderName {
    CONTENT_LENGTH("content-length"),
    COOKIE("cookie"),
    SET_COOKIE("Set-Cookie");
    private final String key;

    HttpHeaderName(String key) {
        this.key = key;
    }

    public String getKey() {
        return this.key;
    }
}
