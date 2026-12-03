package servlet.web.app.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servlet.web.app.database.Database;
import servlet.web.app.model.Person;
import servlet.web.app.util.ObjectMapperBuilder;
import servlet.web.app.util.ResponseBuilder;
import tools.jackson.databind.ObjectMapper;

@WebServlet(name = "rewrite_servlet", urlPatterns = "/rewrite")
public class RewriteServlet extends HttpServlet {

    private static ObjectMapper objectMapper = ObjectMapperBuilder.get();

    @Override
    protected void doPatch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        update(request, response, false);
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        update(request, response, true);
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // PATCH method handling as it is not recognized by traditional java servlet.
        if ("PATCH".equalsIgnoreCase(request.getMethod())) {
            super.doPatch(request, response);
        } else {
            super.service(request, response);
        }
    }

    private void update(HttpServletRequest request, HttpServletResponse response, boolean doFullUpdate)
            throws IOException {
        Map<String, String> mapResponse = new LinkedHashMap<>();
        ResponseBuilder.httpResponse(response);

        try {
            InputStream personInputStream = request.getInputStream();
            Integer id = Integer.valueOf(request.getParameter("id"));
            Person person = objectMapper.readValue(personInputStream, Person.class);

            if (doFullUpdate)
                Database.updatePerson(person, id);
            else
                Database.partialUpdatePerson(person, id);

            System.out.println("\n[UPDATE]: " + Database.getAllPersons().get(id) + "\n");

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
