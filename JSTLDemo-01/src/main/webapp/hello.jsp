<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ page import="java.util.ArrayList"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>
		<c:out value="${'hello'}"></c:out>
	</h1>
	<hr>

	<c:set var="num" value="${555}"></c:set>

	<br>

	<h1>
		<c:out value="${num}"></c:out>
	</h1>


	<%
	ArrayList<String> friends = new ArrayList<>();
	
	friends.add("ram");
	friends.add("sham");
	friends.add("ravi");
	friends.add("ram");
	
	
	request.setAttribute("friends", friends);
	
	%>

	<hr>

	<c:forEach var="name" items="${request.Scope.friends}">
	
	<h2>
	
	<c:out value="${name}"></c:out>
	
	</h2>
	<br>
	
	
	</c:forEach>
	






</body>
</html>