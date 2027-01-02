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

		${sessionScope.stud }<br>
		${sessionScope.stud2}<br>
		${applicationScope.stud2}

		<hr>
		
		${sessionScope.stud.name }

		<hr>
		
		${sessionScope.stud.marks }
		
	</h1>
	
	<hr>

	<h1>${applicationScope.actor }</h1>

	<hr>

	${pageContext.request.contextPath}
	
		

</body>
</html>