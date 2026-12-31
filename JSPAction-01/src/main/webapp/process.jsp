<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<jsp:useBean id="student" class="com.model.Student" scope="request">
	</jsp:useBean>
	
	<jsp:setProperty property="id" name="student" param="id"/>
	<jsp:setProperty property="name" name="student" param="name"/>
	<jsp:setProperty property="marks" name="student" param="marks"/>
	
	
	<h1>
		<jsp:getProperty property="id" name="student"/>
		<br>
		<jsp:getProperty property="name" name="student"/>
		<br>
		<jsp:getProperty property="marks" name="student"/>
		<br>
	
	</h1>
	
	<%=student.upercaseName() %>
	
	<br>
	
	
	<%= (Student)request.getAttribute("student") %>
	

</body>
</html>