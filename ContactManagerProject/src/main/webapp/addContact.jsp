<!DOCTYPE html>
<html>
<head>
  <title>Add Contact</title>
</head>
<body>
  <h2>Add New Contact</h2>
  <form action="AddContactServlet" method="post">
    Name: <input type="text" name="name" required><br><br>
    Phone: <input type="text" name="phone" required><br><br>
    Email: <input type="email" name="email" required><br><br>
    <button type="submit">Save</button>
  </form>
</body>
</html>
