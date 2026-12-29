<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.Date"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="yellow">

	<!-- Printing Date Here -->
	<h1 style="font: bold; color: blue;">
		<%
		Date date = new Date();
		out.print(date);
		%>

		<hr>

		<%=date%>


		<hr>

		<%!int getCube(int n) {
		return n * n * n;
	}%>

		<%="Cube is " + getCube(5)%>




	</h1>
</body>
</html>