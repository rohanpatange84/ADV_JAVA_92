<%@ page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="./css/form.css">
</head>
<body>

	<%
	Student s1 = (Student) request.getAttribute("stud");
	%>
	
	<h1>Update Student</h1>
	
	<form action="update" method="get">
	
	<label for="studentId">Student ID:</label>
	<input type="text" name="id" value="<%=s1.getId()%>" readonly ><br>
	
	<label for="studentName">Student Name:</label>
	<input type="text" name="name" value='<%=s1.getName() %>'><br>
	
	<label for="studentMarks">Student Marks:</label>
	<input type="text" name="marks" value=" <%=s1.getMarks() %> "><br>
	
	<label for="studentDate">Student Date:</label>
	<input type="date" name="date" value=" <%=s1.getDate() %> "><br>
	
	<input type='submit' value='UPDATE'>
	
	</form>


</body>
</html>