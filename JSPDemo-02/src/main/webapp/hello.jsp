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
	int id = Integer.parseInt(request.getParameter("id"));
	String name = request.getParameter("name");
	double marks = Double.parseDouble(request.getParameter("marks"));
	
	%>

	<h1>
		<%=id + name + marks%>
		<%= config.getInitParameter("user") %>
	</h1>
	
	


</body>
</html>