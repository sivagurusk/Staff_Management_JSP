<%@ page session="true" %>

<!DOCTYPE html>
<html>
<head>
    <title>Staff Dashboard</title>
</head>
<body>

    <%
        if (session.getAttribute("staffId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>

    <h1>Login Successful!</h1>

    <h2>Welcome Staff!</h2>

    Staff ID: ${sessionScope.staffId}

</body>
</html>