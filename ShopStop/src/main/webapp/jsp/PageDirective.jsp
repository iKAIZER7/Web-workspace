<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.time.LocalDateTime" info="Created by Vivek during JSP Training" buffer="16kb" errorPage="myerrorPage.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page Directive Demo</title>
</head>
<body>
<H1>Page Directive Attributes Demo</H1>
	
	<p>Today is : <%=LocalDateTime.now() %>
	
	<p><%= 100/5 %><p>
	
	<p><%= getServletInfo() %></p>
	
	<jsp:useBean id="cb1" scope="session" class="com.coforge.training.bean.Cube"></jsp:useBean>
<jsp:setProperty property="num" name="cb1" value="2"/>
<h3>Cube of a number 2 is :
<jsp:getProperty property="num" name="cb1"/>
</body>
</html>