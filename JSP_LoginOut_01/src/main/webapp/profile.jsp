<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="green">


<h1>Welcome to Profile <%=application.getAttribute("name")%></h1>

<h2>Name: <%=application.getAttribute("name")%></h2>
<h2>Email: <%=application.getAttribute("email")%></h2>
<h2>Password: <%=application.getAttribute("password")%></h2>


</body>
</html>