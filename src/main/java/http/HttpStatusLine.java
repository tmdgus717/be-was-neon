package http;

public class HttpStatusLine {
    String httpVersion;
    Integer statusCode;
    String statusText;

    public HttpStatusLine(String httpVersion, Integer statusCode, String statusText) {
        this.httpVersion = httpVersion;
        this.statusCode = statusCode;
        this.statusText = statusText;
    }

    public String getHttpVersion() {
        return httpVersion;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public String getStatusText() {
        return statusText;
    }

    @Override
    public String toString() {
        return "HttpStatusLine{" +
            "httpVersion='" + httpVersion + '\'' +
            ", statusCode='" + statusCode + '\'' +
            ", statusText='" + statusText + '\'' +
            '}';
    }

}
