<!DOCTYPE html>
<html>
<head>
    <title>Staff Registration</title>
</head>
<body>

    <h2>Staff Registration Form</h2>

    <form action="register" method="post">

        Staff ID:
        <input type="number" name="staffId" required>
        <br><br>

        Staff Name:
        <input type="text" name="staffName" required>
        <br><br>

        Staff Role:
        <input type="text" name="staffRole" required>
        <br><br>

        Staff Password:
        <input type="password" name="staffPassword" required>
        <br><br>

        Staff Email:
        <input type="email" name="staffEmail" required>
        <br><br>

        <input type="submit" value="Register">

    </form>

    <br>

    <a href="login.jsp">Already Registered? Login</a>

</body>
</html>