<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="com.coforge.training.employeecrud.dao.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Employee</title>
</head>
<body>
<jsp:useBean id="u" class="com.coforge.training.employeecrud.model.Employee"></jsp:useBean>  
<jsp:setProperty property="*" name="u"/>  
<%  
EmployeeDAO.deleteEmployee(u);  
response.sendRedirect("ViewServlet");  
%>  
</body>
</html>