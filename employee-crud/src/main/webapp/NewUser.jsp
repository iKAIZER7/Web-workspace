<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.coforge.training.employeecrud.dao.EmployeeDAO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Employee</title>
</head>
<body>
<jsp:useBean id="u" class="com.coforge.training.employeecrud.model.Employee"></jsp:useBean>
<jsp:setProperty property="*" name="u"/>
<%

int i=EmployeeDAO.save(u);
if(i>0){
	response.sendRedirect("Success.jsp");
}
else{
	response.sendRedirect("Error.jsp");
}
%>
</body>
</html>