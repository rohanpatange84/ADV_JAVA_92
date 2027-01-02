
<%@ page import="com.model.Bank" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<jsp:useBean id="b1" class="com.model.Bank" scope="application">
	</jsp:useBean>

	<jsp:setProperty property="accountNo" name="b1" param="acno" />
	<jsp:setProperty property="name" name="b1" param="name" />
	<jsp:setProperty property="balance" name="b1" param="balance" />

	<h1>
	
	<jsp:getProperty property="accountNo" name="b1"/>
	<jsp:getProperty property="name" name="b1"/>
	<jsp:getProperty property="balance" name="b1"/>	
	
	
	
	
	</h1>
	
	 
	
	<%=(Bank)application.getAttribute("b1")%>



</body>
</html>