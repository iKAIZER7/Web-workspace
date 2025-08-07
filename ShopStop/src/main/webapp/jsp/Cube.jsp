<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cube of Numbers</title>
</head>
<body>
<h1>Java Bean Demo</h1>
<h2>Cube of a number</h2>

<jsp:useBean id="cb1" scope="session" class="com.coforge.training.bean.Cube"></jsp:useBean>
<jsp:setProperty property="num" name="cb1" value="2"/>
<h3>Cube of a number 2 is :
<jsp:getProperty property="num" name="cb1"/>
</h3>
<hr>
<jsp:useBean id="cb2" scope="session" class="com.coforge.training.bean.Cube"></jsp:useBean>
<jsp:setProperty property="num" name="cb2" value="10"/>
<h3>Cube of a number 10 is :
<jsp:getProperty property="num" name="cb2"/>
</h3>
</body>
</html>