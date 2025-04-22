package webserver;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ContentType;

class HttpResponseTest {

    private static final String DEFAULT_PATH = "src/main/resources/static";
    private static final String INDEX_HTML = "/index.html";
    @Test
    @DisplayName("readeFile 테스트")
    void readeFileTest() {
        File file = new File("src/main/resources/static/index.html");

        //try-with-resources 구문을 사용
        try (FileInputStream inputStream = new FileInputStream(file);
            InputStreamReader reader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(reader)) {

            StringBuilder stringBuilder = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if(line.equals("<html>")) {
                    stringBuilder.append("<html2>").append("\n");
                }
                else stringBuilder.append(line).append("\n");
            }

            byte[] byteArray = new byte[(int) stringBuilder.length()];
            try (FileInputStream inputStream2 = new FileInputStream(file)) {
                inputStream.read(byteArray);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            System.out.println("파일 내용:\n" + byteArray);

        } catch (IOException e) {
            System.out.println("파일 읽기 오류: " + e.getMessage());
        }
    }

}
