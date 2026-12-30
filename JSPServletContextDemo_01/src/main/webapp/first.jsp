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
	
	application.setAttribute("id", id);
	application.setAttribute("name", name);
	application.setAttribute("marks", marks);
	
	%>

	<h1>
		<%="Welcome in first jsp page"%>
		<br>
		<%= application.getAttribute("id")%>
		<br>
		<%= application.getAttribute("name")%>
		<br>
		<%= application.getAttribute("marks")%>
	</h1>



	<h1>
		<a href="second">SECOND_JSP_PAGE</a>
	</h1>

</body>
</html>