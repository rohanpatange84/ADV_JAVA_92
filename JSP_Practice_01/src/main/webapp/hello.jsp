<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<%! void print(){
		for(int i=0;i<10;i++){
		
			
		}
	} 
	
	
	int square(int n){
		
		return n*n;
	}
	
	
	
	
	
	
	%>

	<%
	String name = "Rohann";
	out.print(name);
	
	int sq = square(5);

	%>
	<h1>
	<%=name+" age "+23 %>
	<br>
	<%=square(15)%>
	
	
	
	</h1>
	
	<h1>
	<%=square(7)%>
	
	
	
	</h1>
	
	
	
	
	
	

</body>
</html>