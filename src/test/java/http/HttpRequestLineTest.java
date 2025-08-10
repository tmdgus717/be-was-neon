package http;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import http.util.HttpMethod;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class HttpRequestLineTest {

    @Test
    void http_method_enum() {
        var httpRequestLine = new HttpRequestLine("GET", "/", "HTTP/1.1");
        var httpRequestLine2 = new HttpRequestLine("get", "/", "HTTP/1.1");

        //then
        assertThat(httpRequestLine.getHttpMethod()).isNotEqualTo("GET");
        assertThat(httpRequestLine.getHttpMethod()).isEqualTo(HttpMethod.GET);

        //소문자 테스트
        assertThat(httpRequestLine2.getHttpMethod()).isEqualTo(HttpMethod.GET);
    }

}
