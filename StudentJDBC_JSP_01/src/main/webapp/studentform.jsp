<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="./css/form.css">
</head>
<body>

<h1 style="color: green;"><u>Add Student</u></h1>

	<form action="save" method="get">
		
		Id: <input type="text" name="id"> <br><br>
		Name: <input type="text" name="name"> <br><br>
		Marks: <input type="text" name="marks"> <br><br>
		Reg. Date <input type="date" name="date"><br><br>
		 
		 <input type="submit" name="ok">
		
	</form>
	
	<hr>
	
	
	<h1 style="color: red;"><u>Delete Student</u></h1>

	<form action="delet" method="get">
		
		Id: <input type="text" name="id"> <br><br>
		
		 
		 <input type="submit" name="ok">
		
	</form>
	
	<hr>
	
	<h1 style="color: #cddc39;"><u>Update Student</u></h1>

	<form action="update" method="get">
		
		Id: <input type="text" name="id"> <br><br>
		New_Name: <input type="text" name="name"> <br><br>
		New_Marks: <input type="text" name="marks"> <br><br>
		New_Reg. Date <input type="date" name="date"><br><br>
		 
		 <input type="submit" name="ok">
		
	</form>
	
	<hr>
	
	<h1 style="color: pink;"><u>Read Student</u></h1>

	<h1><a href="read"> SHOW ALL </a></h1>

</body>
</html>