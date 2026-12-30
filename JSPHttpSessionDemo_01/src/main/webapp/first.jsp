<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	String id = request.getParameter("id");
	String name = request.getParameter("name");
	String marks = request.getParameter("marks");
	
	session.setAttribute("id", id);
	session.setAttribute("name", name);
	session.setAttribute("marks", marks);
	
	%>

	<h1>
		<%="Welcome in first jsp page"%>
		<br>
		<%= session.getAttribute("id")%>
		<br>
		<%= session.getAttribute("name")%>
		<br>
		<%= session.getAttribute("marks")%>
	</h1>



	<h1>
		<a href="second">SECOND_JSP_PAGE</a>
	</h1>

</body>
</html>