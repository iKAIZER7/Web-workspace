<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My First JSP</title>
</head>
<body style="background-color: aqua";>

<h1>Hello World from JSP</h1>
<hr>
<%
out.println("Hello World from JSP");
out.print("Your IP Address is:"+request.getRemoteAddr());




%>

<p><strong>Today's date is <%= new java.util.Date().toLocaleString() %></strong>

</p>
<jsp:include page="footer.jsp"></jsp:include>
</body>
</html>