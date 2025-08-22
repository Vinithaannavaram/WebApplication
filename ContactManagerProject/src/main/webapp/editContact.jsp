<%@ page import="com.example.contact.Contact" %>
<%
  Contact c = (Contact) request.getAttribute("contact");
%>
<!DOCTYPE html>
<html>
<head>
  <title>Edit Contact</title>
</head>
<body>
  <h2>Edit Contact</h2>
  <form action="UpdateContactServlet" method="post">
    <input type="hidden" name="id" value="<%= c.getId() %>">
    Name: <input type="text" name="name" value="<%= c.getName() %>" required><br><br>
    Phone: <input type="text" name="phone" value="<%= c.getPhone() %>" required><br><br>
    Email: <input type="email" name="email" value="<%= c.getEmail() %>" required><br><br>
    <button type="submit">Update</button>
  </form>
</body>
</html>
