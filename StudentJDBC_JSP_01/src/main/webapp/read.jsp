<%@ page import="com.model.Student"%>
<%@ page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="./css/table.css">
</head>
<body>

	<%
	ArrayList<Student> studlist = (ArrayList<Student>) request.getAttribute("studlist");
	%>

	<table>
		<tr>
			<th>ID</th>
			<th>NAME</th>
			<th>MARKS</th>
			<th>REG. DATE</th>
			<th>DELET</th>
			<th>UPDATE</th>
		</tr>

		<%
		for (Student s : studlist) {
		%>
		<tr>
			<td><%=s.getId()%></td>
			<td><%=s.getName()%></td>
			<td><%=s.getMarks()%></td>
			<td><%=s.getDate()%></td>
			
			<td>
				<%
				out.print("<a href='delet?id=" + s.getId() + "'> DELETE </a>");
				%>
			</td>
			<td>
				<%
				out.print("<a href='updatefrom?id=" + s.getId() + "'> UPDATE </a>");
				%>
			</td>
		</tr>

		<%
		}
		%>

	</table>



</body>
</html>