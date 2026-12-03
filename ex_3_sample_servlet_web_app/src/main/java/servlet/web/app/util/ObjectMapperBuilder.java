package servlet.web.app.util;

import tools.jackson.databind.ObjectMapper;

public class ObjectMapperBuilder {
    private static final ObjectMapper objectMapper;

    public static ObjectMapper get() {
        return objectMapper;
    }

    static {
        objectMapper = new ObjectMapper();
    }
}
