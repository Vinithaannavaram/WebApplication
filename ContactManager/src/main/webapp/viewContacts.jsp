<%@ page import="java.util.*, com.example.contact.Contact" %>
<!DOCTYPE html>
<html>
<head>
  <title>All Contacts</title>
</head>
<body>
  <h2>Contact List</h2>
  <table border="1" cellpadding="10">
    <tr>
      <th>Name</th><th>Phone</th><th>Email</th>
    </tr>
    <%
      List<Contact> contacts = (List<Contact>) application.getAttribute("contacts");
      if (contacts != null) {
          for (Contact c : contacts) {
    %>
        <tr>
          <td><%= c.getName() %></td>
          <td><%= c.getPhone() %></td>
          <td><%= c.getEmail() %></td>
        </tr>
    <%
          }
      }
    %>
  </table>
  <br>
  <button onclick="window.location.href='index.jsp'">Back to Home</button>
</body>
</html>
