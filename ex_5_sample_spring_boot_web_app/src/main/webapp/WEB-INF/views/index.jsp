<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
  <%@ page import="java.util.Map" %>
    <%@ page import="spring.web.example.dtos.PersonDTO" %>
      <!DOCTYPE html>
      <html lang="en">

      <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
        <title>Sample Spring Boot Web Application</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css" />
      </head>

      <body>
        <h1>Sample Spring Boot Web Application</h1>

        <!-- Refresh -> GET /sswa/mvc -->
        <form action="${pageContext.request.contextPath}/mvc" method="get">
          <button type="submit">Refresh</button>
        </form>

        <div id="operations">

          <!-- Add Person -> POST /sswa/mvc -->
          <div id="addNewPerson">
            <form action="${pageContext.request.contextPath}/mvc" method="post" accept-charset="UTF-8">
              <label for="add-firstName">First Name</label>
              <input id="add-firstName" name="firstName" type="text" />

              <label for="add-lastName">Last Name</label>
              <input id="add-lastName" name="lastName" type="text" />

              <label for="add-callName">Call Name</label>
              <input id="add-callName" name="callName" type="text" />

              <button type="submit">Add Person</button>
            </form>
          </div>

          <!-- Update Person -> PUT /sswa/mvc/{id} -->
          <div id="updateExistingPerson">
            <form action="${pageContext.request.contextPath}/mvc" method="post" accept-charset="UTF-8"
              onsubmit="this.action='${pageContext.request.contextPath}/mvc/' + document.getElementById('update-id').value">
              <input type="hidden" name="_method" value="PUT" />

              <label for="update-id">ID</label>
              <input id="update-id" type="number" required />

              <label for="update-firstName">First Name</label>
              <input id="update-firstName" name="firstName" type="text" />

              <label for="update-lastName">Last Name</label>
              <input id="update-lastName" name="lastName" type="text" />

              <label for="update-callName">Call Name</label>
              <input id="update-callName" name="callName" type="text" />

              <button type="submit">Update Person</button>
            </form>
          </div>

          <!-- Update Specific Data -> PATCH /sswa/mvc/{id} -->
          <div id="updateExistingPersonSpecificData">
            <form action="${pageContext.request.contextPath}/mvc" method="post" accept-charset="UTF-8"
              onsubmit="this.action='${pageContext.request.contextPath}/mvc/' + document.getElementById('patch-id').value">
              <input type="hidden" name="_method" value="PATCH" />

              <label for="patch-id">ID</label>
              <input id="patch-id" type="number" required />

              <label for="patch-firstName">First Name</label>
              <input id="patch-firstName" name="firstName" type="text" />

              <label for="patch-lastName">Last Name</label>
              <input id="patch-lastName" name="lastName" type="text" />

              <label for="patch-callName">Call Name</label>
              <input id="patch-callName" name="callName" type="text" />

              <button type="submit">Update Person Specific Data</button>
            </form>
          </div>

          <!-- Remove Person -> DELETE /sswa/mvc (id = request parameter) -->
          <div id="deleteExistingPerson">
            <form action="${pageContext.request.contextPath}/mvc" method="post" accept-charset="UTF-8">
              <input type="hidden" name="_method" value="DELETE" />

              <label for="delete-id">ID</label>
              <input id="delete-id" name="id" type="number" required />

              <button type="submit">Remove Person</button>
            </form>
          </div>

        </div>

        <% /* Persons come from the HTTP session as Map<Integer, PersonDTO>. */
          @SuppressWarnings("unchecked")
          Map<Integer, PersonDTO> persons = (Map<Integer, PersonDTO>) session.getAttribute("persons");

              /* Counters come from Spring's Model (request scope) as Integer. */
              Integer personCount = (Integer) request.getAttribute("personCount");
              if (personCount == null) personCount = 0;

              Integer nextPersonId = (Integer) request.getAttribute("nextPersonId");
              if (nextPersonId == null) nextPersonId = 0;

              pageContext.setAttribute("personCount", personCount);
              pageContext.setAttribute("nextPersonId", nextPersonId);
              %>

              <!-- Numeric Info -->
              <div id="numericInfo">
                <table id="numericInfoTable">
                  <thead id="numericInfoTableHead">
                    <tr>
                      <th colspan="2">Basic Info</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr class="numericInfoTableRow">
                      <td class="numericInfoTableDataLeft">Person Count</td>
                      <td class="numericInfoTableDataRight">${personCount}</td>
                    </tr>
                    <tr class="numericInfoTableRow">
                      <td class="numericInfoTableDataLeft">Next Person ID</td>
                      <td class="numericInfoTableDataRight">${nextPersonId}</td>
                    </tr>
                  </tbody>
                </table>
              </div>

              <!-- Persons table: rows built from the session map (id = map key). -->
              <div id="db">
                <table id="dbTable">
                  <thead id="dbTableHead">
                    <tr>
                      <th>ID</th>
                      <th>First Name</th>
                      <th>Last Name</th>
                      <th>Full Name</th>
                      <th>Call Name</th>
                      <th>(aka) Also Known As</th>
                    </tr>
                  </thead>
                  <tbody>
                    <% if (persons==null || persons.isEmpty()) { %>
                      <tr class="dbTableRow">
                        <td colspan="6">No persons found.</td>
                      </tr>
                      <% } else { for (Map.Entry<Integer, PersonDTO> entry : persons.entrySet()) {
                        Integer personId = entry.getKey();
                        PersonDTO person = entry.getValue();

                        pageContext.setAttribute("person", person);
                        pageContext.setAttribute("personId", personId);

                        String firstName = person.getFirstName() != null ? person.getFirstName() : "";
                        String lastName = person.getLastName() != null ? person.getLastName() : "";
                        String fullName = (firstName + " " + lastName).trim();

                        pageContext.setAttribute("fullName", fullName);
                        %>
                        <tr class="dbTableRow">
                          <td class="id">${personId}</td>
                          <td class="personFirstName">${person.firstName}</td>
                          <td class="personLastName">${person.lastName}</td>
                          <td class="personFullName">${fullName}</td>
                          <td class="callName">${person.callName}</td>
                          <td class="personAka">"${fullName}" a.k.a. "${person.callName}"</td>
                        </tr>
                        <% } } %>
                  </tbody>
                </table>
              </div>

              <% /* Alert: read message from session, remove it so it fires only once, escape for JS. */ Object
                alertMsgObj=session.getAttribute("message"); String alertMessage=null; if (alertMsgObj !=null) {
                alertMessage=alertMsgObj.toString(); session.removeAttribute("message"); } if (alertMessage !=null) {
                String jsSafe=alertMessage .replace("\\", "\\\\" ) .replace("\"", "\\\"").replace("'",  "\\'")
                .replace(" \n", "\\n" ) .replace("\r", "\\r" ) .replace("<", "\\u003c" ); %>
                <script>
                  alert("<%= jsSafe %>");
                </script>
                <% } %>
      </body>

      </html>