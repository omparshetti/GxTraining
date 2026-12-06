<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet"
	href=" <%= application.getContextPath() %>/css/style.css" />


</head>
<body>
	<div class="container">
	
		<%@ include file="menu.jsp" %>
	
		<h1>This is Om</h1>
 		<p>I am studing servlets</p>
 		
		<form action="third" method="post" >
			<input name="message" type="text" placeholder="Enter your name"/>
			<button type="submit" >Click me</button>
		</form>

	</div>
	
	<script src=" <%= application.getContextPath() %>/js/script.js "></script>
</body>
</html>