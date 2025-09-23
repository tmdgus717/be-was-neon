package html;

import java.util.Map;

public class TemplateEngine {

    public String render(String template, Map<String, Object> model) {
        String result = template;

        // 단순 치환
        for (Map.Entry<String, Object> entry : model.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            result = result.replace("${" + key + "}", value.toString());
        }

        return result;
    }

}
