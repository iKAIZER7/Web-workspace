<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<body style="background-color: aqua ; color: red; font-family: Arial, sans-serif; text-align: center;">
<h1>Welcome to the home page.</h1><hr>
<p>This is a simple JSP page.</p>
<p>Current time: <%= new java.util.Date() %></p>
<p>To access the login page, click <a href="login.jsp">here</a>.</p>
<p>current date and time: <%= new java.util.Date() %></p>
<p>enjoy coding!</p>	
<a href="HelloWorld">Hello World Servlet</a>
<br><br>
<a href="SecondServlet">HTTPServlet request methods</a>
<br><br>
<a href="shreya">HTTPServlet response methods</a>
<footer><p>&copy; 2023 your company name</footer>
</body>
</html>