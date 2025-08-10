package http.util;

public enum HttpHeaderName {
    CONTENT_LENGTH("content-length");
    private final String key;

    HttpHeaderName(String key) {
        this.key = key;
    }

    public String getKey() {
        return this.key;
    }
}
