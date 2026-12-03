package servlet.web.app.util;

import java.util.Map;

import jakarta.servlet.http.HttpServletResponse;

public class ResponseBuilder {

    public static void httpResponse(HttpServletResponse response) {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
    }

    public static void errorResponse(Map<String, String> mapResponse, Exception exception) {
        mapResponse.put("operation", "failed");
        mapResponse.put("exception", exception.getClass().getName());
        mapResponse.put("cause", exception.getMessage());
    }

}
