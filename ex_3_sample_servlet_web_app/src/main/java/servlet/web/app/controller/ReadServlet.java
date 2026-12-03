package servlet.web.app.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servlet.web.app.database.Database;
import servlet.web.app.util.ObjectMapperBuilder;
import tools.jackson.databind.ObjectMapper;

public class ReadServlet extends HttpServlet {

    private static ObjectMapper objectMapper = ObjectMapperBuilder.get();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        String jsonResponse = objectMapper.writeValueAsString(Database.getAllPersons());
        response.getWriter().println(jsonResponse);
    }

}
