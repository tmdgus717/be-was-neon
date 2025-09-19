package http.util;

public class Part {
    private String name; // 폼 필드 이름
    private String fileName; // 파일 이름
    private ContentType contentType; // 콘텐츠 타입
    private byte[] content; // 파트의 본문 데이터

    // 생성자
    public Part(String name, String fileName, ContentType contentType, byte[] content) {
        this.name = name;
        this.fileName = fileName;
        this.contentType = contentType;
        this.content = content;
    }

    // Getter 메서드
    public String getName() { return name; }
    public String getFileName() { return fileName; }
    public ContentType getContentType() { return contentType; }
    public byte[] getContent() { return content; }
}
