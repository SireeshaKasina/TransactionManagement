<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="beans.*"
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Banking Application</title>
<style>
    body {
        background-color: #0f0f0f;
        color: white;
        font-family: Arial, sans-serif;
        text-align: center;
    }
    .container {
        margin-top: 100px;
    }
    .title {
        font-size: 24px;
        font-weight: bold;
        padding-top:80px;       
    }
    .menu {
        background: rgba(255, 255, 255, 0.1);
        padding: 20px;
        display: inline-block;
        border-radius: 10px;
        margin-top:100px;
    }
    .menu a {
        display: inline-block;
        padding: 10px 20px;
        margin: 10px;
        text-decoration: none;
        font-size: 18px;
        color: white;
        background: linear-gradient(45deg, #6a11cb, #2575fc);
        border-radius: 20px;
        transition: 0.3s;
    }
    .menu a:hover {
        transform: scale(1.1);
        box-shadow: 0px 0px 10px #2575fc;
    }
</style>
</head>
<body>
    <% CustomerBean cb = (CustomerBean) session.getAttribute("cbean"); %>
    <div class="container">
        <div class="title">Banking Application</div>
        <div class="menu">
            <a href="Balance.html">Balance</a>
            <a href="Deposit.html">Deposit</a>
            <a href="Withdraw.html">Withdraw</a>
            <a href="Transfer.html">Transfer Money</a>
            <a href="CloseAccount.html">Close Account</a>
            <a href="About.html">About</a>
        </div>
    </div>
    <script>
        document.addEventListener("DOMContentLoaded", function() {
            console.log("Banking Application Loaded");
        });
    </script>
</body>
</html>
