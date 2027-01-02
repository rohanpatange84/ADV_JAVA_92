<%@ page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" session="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	Student s1 = new Student(14, "Rohan", 76);
	Student s2 = new Student(21,"Tony",56);
	%>

	<%
	session.setAttribute("stud", s1);
	session.setAttribute("stud2", s2);
	application.setAttribute("stud2", s2);
	%>

	<%
	application.setAttribute("actor", "sharukh");
	application.setAttribute("actress","Shrdha");
	%>

</body>
</html>