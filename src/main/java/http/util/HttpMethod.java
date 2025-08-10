package http.util;

public enum HttpMethod {
    GET,
    HEAD,
    POST,
    PUT,
    TRACE,
    OPTIONS,
    DELETE;

    public static HttpMethod from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("HTTP 메서드는 null일 수 없습니다.");
        }
        try {
            return HttpMethod.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("지원하지 않는 HTTP 메서드입니다: " + value);
        }
    }
}
