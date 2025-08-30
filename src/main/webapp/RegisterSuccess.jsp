<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
		<h2><%= request.getAttribute("msg")%></h2>
	</center>
	<jsp:include page="login.html"></jsp:include>
</body>
</html>