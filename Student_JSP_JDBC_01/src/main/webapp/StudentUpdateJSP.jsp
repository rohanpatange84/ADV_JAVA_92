<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" errorPage="error.jsp"%>

<%@ page import="com.dao.StudentDAO"%>
<%@ page import="com.model.Student"%>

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
	
	
	Student s1 = new Student(id, name, marks);

	StudentDAO dao = new StudentDAO();

	int res = dao.updateStudent(s1);

	if (res > 0) {
		out.print("<h1>SUCESS...</h1>");

	} else {
		out.print("<h1>FAIL...</h1>");
	}
	
	
	
	%>

</body>
</html>