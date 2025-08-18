package utils;

import java.util.Optional;

public final class CookieUtils {

    private CookieUtils() {
        throw new AssertionError();
    }

    /** Cookie 요청 헤더에서 name에 해당하는 value를 반환 (첫 번째 매치 우선). */
    public static Optional<String> getCookieValue(String cookieHeader, String name) {
        if (cookieHeader == null || cookieHeader.isEmpty() || name == null || name.isEmpty()) {
            return Optional.empty();
        }

        // Cookie: name=value; other=foo; sid="abc%2D123"
        String[] tokens = cookieHeader.split(";");
        for (String token : tokens) {
            String pair = token.trim();
            if (pair.isEmpty()) continue;

            int eq = pair.indexOf('=');
            if (eq <= 0) continue; // '=' 없음

            String key = pair.substring(0, eq).trim();
            if (!key.equals(name)) continue;

            String val = pair.substring(eq + 1).trim();

            return Optional.of(stripSurroundingQuotes(val));
        }

        return Optional.empty();
    }

    static String stripSurroundingQuotes(String val) {
        if (val == null || val.length() < 2) return val;
        char first = val.charAt(0);
        char last  = val.charAt(val.length() - 1);
        if ((first == '"'  && last == '"') ||
            (first == '\'' && last == '\'')) {
            return val.substring(1, val.length() - 1);
        }
        return val;
    }

}
