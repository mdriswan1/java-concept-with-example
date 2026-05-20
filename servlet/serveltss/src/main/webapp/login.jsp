<%@page import="java.util.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.catalina.Context"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<h2>login</h2>
	<%SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	%>
	<h2><%= sdf.format(new Date()) %></h2>
	<form action="login" method="post">
		username:<input type="text" name="username"
			<%=request.getParameter("username") != null ? request.getParameter("username") : ""%>><br>
		<br> password:<input type="password" name="password"> <br>
		<br> <input type="submit" value="login">

		<p>new user <a href="signup.jsp">signup</a></p>

	</form>
</body>
</html>