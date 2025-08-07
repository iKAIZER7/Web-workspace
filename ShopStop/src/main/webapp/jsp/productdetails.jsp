<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1> Product Details</h1>
<hr> <!-- Product p1=new Product(); -->
<jsp:useBean id="p1" class="com.coforge.training.bean.Product"></jsp:useBean>

<!-- p1.setpId(101); -->
<jsp:setProperty property="*" name="p1"/>

<p> You have entered following Product Details :</p>

<!-- p1.getpId(); -->
<jsp:getProperty property="pId" name="p1"/>
<jsp:getProperty property="pName" name="p1"/>
<jsp:getProperty property="price" name="p1"/>

<hr>
	<h1>Access Java Bean Data using EL - Expression Language</h1>
	
	<h2>Product Details</h2>
	<h3>Prouct   Id  : ${p1.pId}</h3>
	<h3>Prouct Name  : ${p1.pName}</h3>
	<h3>Prouct Price : ${p1.price}</h3>
</body>
</html>