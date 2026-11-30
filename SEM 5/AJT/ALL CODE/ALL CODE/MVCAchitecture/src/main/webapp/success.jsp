<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<html>
<body>
<h2>Login Successful</h2>
<%-- <p>Welcome, ${user}!</p --%>>

<%@ page import="com.model.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<h3>Welcome, <%= user.getUsername() %>!</h3>

</body>
</html>
