package model;

public class HttpStatusLine {
    String httpVersion;
    String statusCode;
    String statusText;

    public HttpStatusLine(String httpVersion, String statusCode, String statusText) {
        this.httpVersion = httpVersion;
        this.statusCode = statusCode;
        this.statusText = statusText;
    }

    public String getHttpVersion() {
        return httpVersion;
    }

    public String getStatusCode() {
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
