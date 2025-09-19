package http;

import http.util.ContentType;
import http.util.Part;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import webserver.RequestHandler;

public class HttpBody {

    private static final char CARRIAGE_RETURN = '\r';
    private static final char LINE_FEED = '\n';

    private byte[] body;
    private Integer size;
    private static final Logger logger = LoggerFactory.getLogger(RequestHandler.class);
    public HttpBody(byte[] body, int size) {
        this.body = body;
        this.size = size;
    }
    public byte[] getBody() {
        return body;
    }

    public Map<String, String> parseFormUrlEncoded() {
        return UrlEncodedParser.parse(body, size);
    }

    public List<Part> parseMultiPartForm(String boundary) {
        return MultipartFormParser.parse(body, size, boundary);
    }

    static class UrlEncodedParser{
        public static Map<String,String> parse(byte[] body, int size) {
            String key = "";
            String value = "";
            boolean flag = true;
            Map<String, String> keyValue = new HashMap<>();

            String bodyString = new String(body, StandardCharsets.UTF_8);
            for (char bodyChar : bodyString.toCharArray()) {

                //이거 하고
                if (flag && bodyChar != '=' && bodyChar != '&') {
                    key += bodyChar;
                }
                if (!flag && bodyChar != '=' && bodyChar != '&') {
                    value += bodyChar;
                }
                if (bodyChar == '=') {
                    flag = false;
                }
                if (bodyChar == '&') {
                    keyValue.put(key, value);
                    key = "";
                    value = "";
                    flag = true;
                }
            }
            keyValue.put(key, value);

            return keyValue;
        }
    }
    //httpBody를 key&value 형태로 가지고 오는 함수

    static final class MultipartFormParser {

        private static final byte[] CRLF = "\r\n".getBytes(StandardCharsets.ISO_8859_1);
        private static final byte[] CRLFCRLF = "\r\n\r\n".getBytes(StandardCharsets.ISO_8859_1);

        static List<Part> parse(byte[] body, int size, String boundary) {
            List<Part> parts = new ArrayList<>();
            if (invalidInput(body, size, boundary)) return parts;

            byte[] dashBoundary = toAscii("--" + boundary);  //경계는 -- 로 시작함
            byte[] prefixNext   = toAscii("\r\n--" + boundary); // 처음 \r\n--boundary

            int limit = size;
            int cursor = findFirstBoundary(body, dashBoundary, limit);
            if (cursor < 0) return parts;

            cursor = skipCRLF(body, cursor, limit); // 보통 첫 경계 뒤엔 CRLF가 옴

            while (cursor < limit) {
                int headersEnd = findHeadersEnd(body, cursor, limit);
                if (headersEnd < 0) break;

                Map<String, String> headers = parseHeaders(body, cursor, headersEnd);
                int dataStart = headersEnd + CRLFCRLF.length;

                BoundarySearchResult bsr = findNextBoundary(body, dataStart, limit, dashBoundary, prefixNext);
                int dataEnd = Math.max(dataStart, Math.min(bsr.markerPos, limit));

                byte[] data = slice(body, dataStart, dataEnd);
                Part part = buildPart(headers, data);
                parts.add(part);

                if (bsr.isFinal) break; // 마지막 경계이면 종료
                cursor = moveCursorToNextPart(body, bsr.afterBoundary, limit);
            }

            return parts;
        }

        private static boolean invalidInput(byte[] body, int size, String boundary) {
            return body == null || size <= 0 || boundary == null || boundary.isEmpty();
        }

        private static byte[] toAscii(String s) {
            return s.getBytes(StandardCharsets.ISO_8859_1);
        }

        private static int findFirstBoundary(byte[] src, byte[] dashBoundary, int limit) {
            int pos = indexOf(src, dashBoundary, 0, limit);
            if (pos < 0) return -1;
            return pos + dashBoundary.length;
        }

        private static int skipCRLF(byte[] src, int pos, int limit) {
            if (startsWith(src, pos, CRLF, limit)) return pos + CRLF.length;
            return pos;
        }

        private static int findHeadersEnd(byte[] src, int from, int limit) {
            return indexOf(src, CRLFCRLF, from, limit);
        }

        private static Map<String, String> parseHeaders(byte[] src, int start, int headersEnd) {
            String block = new String(src, start, headersEnd - start, StandardCharsets.ISO_8859_1);
            Map<String, String> headers = new LinkedHashMap<>();
            for (String line : block.split("\r\n")) {
                int idx = line.indexOf(':');
                if (idx <= 0) continue;
                String name = line.substring(0, idx).trim();
                String value = line.substring(idx + 1).trim();
                headers.put(name, value);
            }
            return headers;
        }

        private static BoundarySearchResult findNextBoundary(
            byte[] src, int from, int limit, byte[] dashBoundary, byte[] prefixNext) {

            int marker = indexOf(src, prefixNext, from, limit);
            boolean finalBoundary = false;
            int afterBoundary = -1;

            if (marker >= 0) {
                // 정상: \r\n--boundary
                afterBoundary = marker + prefixNext.length;
                if (isDoubleDash(src, afterBoundary, limit)) {
                    finalBoundary = true;
                    afterBoundary += 2;
                }
            } else {
                // 폴백: \r\n이 없고 --boundary만 바로 오는 비표준 케이스
                marker = indexOf(src, dashBoundary, from, limit);
                if (marker < 0) {
                    // 남은 전부를 데이터로 간주
                    marker = limit;
                    afterBoundary = limit;
                } else {
                    afterBoundary = marker + dashBoundary.length;
                    if (isDoubleDash(src, afterBoundary, limit)) {
                        finalBoundary = true;
                        afterBoundary += 2;
                    }
                }
            }
            return new BoundarySearchResult(marker, afterBoundary, finalBoundary);
        }

        private static boolean isDoubleDash(byte[] src, int pos, int limit) {
            return pos + 1 < limit && src[pos] == '-' && src[pos + 1] == '-';
        }

        private static int moveCursorToNextPart(byte[] src, int afterBoundary, int limit) {
            // 경계 줄 끝의 CRLF 스킵
            if (afterBoundary + 1 < limit && src[afterBoundary] == '\r' && src[afterBoundary + 1] == '\n') {
                return afterBoundary + 2;
            }
            return afterBoundary;
        }

        private static Part buildPart(Map<String, String> headers, byte[] data) {
            String disp = getHeader(headers, "Content-Disposition");
            Map<String, String> dispParams = parseContentDisposition(disp);
            String name = dispParams.get("name");
            String filename = dispParams.get("filename");
            String contentTypeHeader = getHeader(headers, "Content-Type");
            ContentType contentType = ContentType.fromMimeType(contentTypeHeader);

            return new Part(name, filename, contentType, data);
        }

        private static String getHeader(Map<String, String> headers, String key) {
            String val = headers.get(key);
            if (val != null) return val;
            for (Map.Entry<String, String> e : headers.entrySet()) {
                if (e.getKey().equalsIgnoreCase(key)) return e.getValue();
            }
            return null;
        }

        private static Map<String, String> parseContentDisposition(String disp) {
            Map<String, String> out = new HashMap<>();
            if (disp == null || disp.isEmpty()) return out;

            String[] tokens = disp.split(";");
            for (int i = 0; i < tokens.length; i++) {
                String t = tokens[i].trim();
                if (i == 0) {
                    out.put("type", t); // form-data
                    continue;
                }
                int eq = t.indexOf('=');
                if (eq > 0) {
                    String k = t.substring(0, eq).trim();
                    String v = t.substring(eq + 1).trim();
                    if (v.length() >= 2 &&
                        ((v.startsWith("\"") && v.endsWith("\"")) || (v.startsWith("'") && v.endsWith("'")))) {
                        v = v.substring(1, v.length() - 1);
                    }
                    out.put(k, v);
                }
            }
            return out;
        }

        private static byte[] slice(byte[] src, int start, int end) {
            if (start < 0) start = 0;
            if (end > src.length) end = src.length;
            if (end < start) end = start;
            return Arrays.copyOfRange(src, start, end);
        }

        // ---------- byte search utilities ----------

        private static int indexOf(byte[] src, byte[] pat, int from, int limit) {
            if (pat.length == 0) return from;
            int max = Math.min(limit, src.length) - pat.length;
            outer:
            for (int i = Math.max(0, from); i <= max; i++) {
                for (int j = 0; j < pat.length; j++) {
                    if (src[i + j] != pat[j]) continue outer;
                }
                return i;
            }
            return -1;
        }

        private static boolean startsWith(byte[] src, int off, byte[] pat, int limit) {
            if (off < 0 || off + pat.length > Math.min(limit, src.length)) return false;
            for (int i = 0; i < pat.length; i++) {
                if (src[off + i] != pat[i]) return false;
            }
            return true;
        }

        // ---- tiny DTO ----
        private static final class BoundarySearchResult {
            final int markerPos;     // 경계가 시작되는 위치 (\r\n--boundary 또는 --boundary)
            final int afterBoundary; // boundary 토큰(및 '--' 포함) 직후 위치
            final boolean isFinal;   // 마지막 경계 여부

            BoundarySearchResult(int markerPos, int afterBoundary, boolean isFinal) {
                this.markerPos = markerPos;
                this.afterBoundary = afterBoundary;
                this.isFinal = isFinal;
            }
        }
    }


    @Override
    public String toString() {
        return "HttpBody{" +
            "body=" + Arrays.toString(body) +
            '}';
    }
}
