package servlet.web.app.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servlet.web.app.database.Database;
import servlet.web.app.model.Person;
import servlet.web.app.util.ObjectMapperBuilder;
import servlet.web.app.util.ResponseBuilder;
import tools.jackson.databind.ObjectMapper;

public class WriteServlet extends HttpServlet {

    private static ObjectMapper objectMapper = ObjectMapperBuilder.get();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<String, String> mapResponse = new LinkedHashMap<>();
        ResponseBuilder.httpResponse(response);

        try {
            InputStream personInputStream = request.getInputStream();
            Person person = objectMapper.readValue(personInputStream, Person.class);

            Database.addPerson(person);

            System.out
                    .println("\n[CREATE]: " + Database.getAllPersons().get(Database.getAllPersons().size() - 1) + "\n");

            response.setStatus(HttpServletResponse.SC_ACCEPTED);
            mapResponse.put("opration", "successul");

        } catch (Exception exception) {
            response.setStatus(HttpServletResponse.SC_EXPECTATION_FAILED);
            ResponseBuilder.errorResponse(mapResponse, exception);
        }

        String jsonResponse = objectMapper.writeValueAsString(mapResponse);
        response.getWriter().println(jsonResponse);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<String, String> mapResponse = new LinkedHashMap<>();
        ResponseBuilder.httpResponse(response);

        try {
            Integer id = Integer.valueOf(request.getParameter("id"));
            Database.deletePerson(id);
            response.setStatus(HttpServletResponse.SC_ACCEPTED);
            mapResponse.put("opration", "successul");
        } catch (Exception exception) {
            response.setStatus(HttpServletResponse.SC_EXPECTATION_FAILED);
            ResponseBuilder.errorResponse(mapResponse, exception);
        }

        String jsonResponse = objectMapper.writeValueAsString(mapResponse);
        response.getWriter().println(jsonResponse);
    }

}
