<%@ page import="java.util.*, com.example.contact.Contact" %>
<!DOCTYPE html>
<html>
<head>
  <title>Contacts</title>
</head>
<body>
  <h2>My Contacts</h2>

  <% if (request.getAttribute("message") != null) { %>
    <p style="color:green;"><%= request.getAttribute("message") %></p>
  <% } %>
  <% if (request.getAttribute("error") != null) { %>
    <p style="color:red;"><%= request.getAttribute("error") %></p>
  <% } %>

  <table border="1" cellpadding="10">
    <tr>
      <th>Name</th><th>Phone</th><th>Email</th><th>Actions</th>
    </tr>
    <%
      List<Contact> contacts = (List<Contact>) application.getAttribute("contacts");
      if (contacts != null && !contacts.isEmpty()) {
          for (Contact c : contacts) {
    %>
        <tr>
          <td><%= c.getName() %></td>
          <td><%= c.getPhone() %></td>
          <td><%= c.getEmail() %></td>
          <td>
            <a href="EditContactServlet?id=<%= c.getId() %>">Edit</a> | 
            <a href="DeleteContactServlet?id=<%= c.getId() %>">Delete</a>
          </td>
        </tr>
    <%
          }
      }
    %>
  </table>

  <br>
  <a href="addContact.jsp">Add New Contact</a>
</body>
</html>
