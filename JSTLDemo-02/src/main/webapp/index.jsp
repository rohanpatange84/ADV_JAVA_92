<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ page import="java.util.ArrayList"%>

<%@ page import="com.model.Student"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	

	<%
	ArrayList<Student> students = new ArrayList<>();
	
	Student s1 = new Student(1,"Ram",87);
	Student s2 = new Student(2,"Ravi",88);
	Student s3 = new Student(3,"Kunal",89);
	Student s4 = new Student(4,"Vishal",80);
	
	students.add(s1);
	students.add(s2);
	students.add(s3);
	students.add(s4);
	
	
	
	request.setAttribute("students", students);
	
	%>

	<hr>

	<c:forEach var="s1" items="${requestScope.students}">
	
	<h2>
	
	<c:out value="${s1.id}"></c:out>
	<c:out value="${s1.name}"></c:out>
	<c:out value="${s1.marks}"></c:out>
	
	</h2>
	<br>
	
	
	</c:forEach>
	






</body>
</html>