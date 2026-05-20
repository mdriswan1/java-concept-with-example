<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>signup page</h1>
	
	<form action="signup" method="post">
		username:<input type="text" name="username" required="required"><br><br>
		password:<input type="password" name="password" required="required"><br><br>
		full_name:<input type="text" name="fullname" required="required"><br><br>
		<input type="submit">
		<p>already have an account? <a href="login.jsp">login</a></p>
		
		
	</form>
</body>
</html>