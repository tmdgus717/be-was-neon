package html;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TemplateEngine {
    private static final Logger logger = LoggerFactory.getLogger(TemplateEngine.class);

    public static byte[] render(String filePath, String sessionId, Map<String, Object> model) {

        byte[] body = readFile(filePath);
        body = DynamicHeader.create(body, sessionId);

        if (model != null && filePath.contains("/main/index.html")) {
            logger.debug("/index.html 포함");
            body = DynamicPostBody.create(body, model);
        }

        return body;
    }

    private static byte[] readFile(String path) {

        File file = new File(path);
        byte[] byteArray = new byte[(int) file.length()];
        try (FileInputStream inputStream = new FileInputStream(file)) {
            inputStream.read(byteArray);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return byteArray;
    }
}
