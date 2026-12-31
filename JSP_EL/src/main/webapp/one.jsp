<%@ page import="com.model.Student" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" session="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%Student s1 = new Student(14,"Rohan",76); %>

<%session.setAttribute("stud",s1); %>

<%application.setAttribute("actor","sharukh"); %>

</body>
</html>