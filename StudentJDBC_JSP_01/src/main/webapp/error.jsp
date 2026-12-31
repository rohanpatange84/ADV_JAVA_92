<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%Exception e=(Exception)request.getAttribute("exception"); %>

	<h1>
		<%=e%>
		
	</h1>
	
	<h1>
	<a href="studentform.jsp">home</a>
	</h1>
	
	
	
</body>
</html>