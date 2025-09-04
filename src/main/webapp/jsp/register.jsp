<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>
    <h2>Register Student</h2>
    <form action="<%= request.getContextPath() %>/register" method="post">
        Name: <input type="text" name="name"><br>
        Age: <input type="number" name="age"><br>
        Sex: <input type="text" name="sex"><br>
        Email: <input type="email" name="email"><br>
        Password: <input type="password" name="password"><br>
        <input type="submit" value="Register">
    </form>
</body>
</html>
