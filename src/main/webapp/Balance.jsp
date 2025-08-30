<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="beans.BankDetailsBean"
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BankDetailsBean bb=(BankDetailsBean)session.getAttribute("bBean");
out.println("Balance :"+bb.getBalance()+"<br>");

%>
<jsp:include page="CustLoginSuccess.jsp"></jsp:include>
</body>
</html>