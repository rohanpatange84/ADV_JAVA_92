<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>
		<%="Welcome in second jsp page"%>
		<br>
		<%= application.getAttribute("id")%>
		<br>
		<%= application.getAttribute("name")%>
		<br>
		<%= application.getAttribute("marks")%>
	</h1>
	
	



	


</body>
</html>