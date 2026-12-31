<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"  errorPage="error.jsp"%>

<%@ page import="com.dao.StudentDAO"%>
<%@ page import="com.model.Student"%>
<%@ page import="java.util.List"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	StudentDAO dao = new StudentDAO();

	List<Student> list = dao.readStudent();

	out.print("<head>");
	out.print("<link rel='stylesheet' href='./css/table.css'>");
	out.print("</head>");

	out.print("<table>");
	out.print("<tr>");
	out.print("<th>" + "ID" + "</th>");
	out.print("<th>" + "NAME" + "</th>");
	out.print("<th>" + "MARKS" + "</th>");
	out.print("</tr>");

	for (Student student : list) {
		out.print("<tr>");
		out.print("<td>" + student.getId() + "</td>");
		out.print("<td>" + student.getName() + "</td>");
		out.print("<td>" + student.getMarks() + "</td>");

		out.print("</tr>");
	}

	out.print("</table>");
	%>



</body>
</html>