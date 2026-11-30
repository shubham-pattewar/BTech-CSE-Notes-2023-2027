<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 
<html>
<head><title>Login Success</title></head>
<body>
<h2>Welcome, ${userDetails.username}!</h2>
<p><strong>Email:</strong> ${userDetails.email}</p>
<p><strong>Password:</strong> ${userDetails.password}</p>
<p><strong>ID:</strong> ${userDetails.id}</p>
</body>
</html>
