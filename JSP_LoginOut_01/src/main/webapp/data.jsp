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
	String name = request.getParameter("name");
	String email = request.getParameter("email");
	String password = request.getParameter("password");

	application.setAttribute("name", name);
	application.setAttribute("email", email);
	application.setAttribute("password", password);
	%>

	<%
	
	request.getRequestDispatcher("login.jsp").forward(request, response);
	
	%>










</body>
</html>