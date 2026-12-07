<!DOCTYPE html>
<html>
<head>
    <title>Staff Login</title>
</head>
<body>

    <h2>Staff Login</h2>

    <%
        String message = (String) request.getAttribute("message");

        if (message != null) {
    %>
        <p style="color:red;"><%= message %></p>
    <%
        }
    %>

    <form action="login" method="post">

        Staff ID:
        <input type="number" name="staffId" required>
        <br><br>

        Password:
        <input type="password" name="staffPassword" required>
        <br><br>

        <input type="submit" value="Login">

    </form>

    <br>

    <a href="register.jsp">New Staff? Register Here</a>

</body>
</html>