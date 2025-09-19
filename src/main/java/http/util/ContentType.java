package http.util;

public enum ContentType {
    HTML("text/html;charset=utf-8", ".html"),
    CSS("text/css", ".css"),
    JAVASCRIPT("text/javascript", ".js"),
    PNG("image/png", ".png"),
    JPG("image/jpeg", ".jpg"),
    ICO("image/x-icon", ".ico"),
    SVG("image/svg+xml", ".svg"),
    OCTET_STREAM("application/octet-stream", ""),
    APPLICATION_X_WWW_FORM_URLENCODED("application/x-www-form-urlencoded", ""),
    MULTIPART_FORM_DATA("multipart/form-data", "");
    private final String contentType;
    private final String extension;

    ContentType(String contentType, String extension) {
        this.contentType = contentType;
        this.extension = extension;
    }

    public static String getContentType(String path) {
        String extension = path.substring(path.indexOf("."));
        for (ContentType type : ContentType.values()) {
            if (type.extension.equals(extension)) {
                return type.contentType;
            }
        }
        return OCTET_STREAM.contentType;
    }

    public boolean compare(String contentType) {
        if (contentType == null) return false;
        String base = contentType.split(";", 2)[0].trim().toLowerCase();
        String self = this.contentType.split(";", 2)[0].trim().toLowerCase();
        return self.equals(base);
    }

    public static ContentType fromMimeType(String mime) {
        if (mime == null) return OCTET_STREAM;
        for (ContentType t : values()) {
            if (t.compare(mime)) return t;
        }
        return OCTET_STREAM;
    }

    public String getContentType() {
        return contentType;
    }

    public String getExtension() {
        return extension;
    }
}
