<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.app.Model.User" %>

<%
User user = (User)session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.html");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:#f4f4f4;
}

.container{
    width:450px;
    margin:50px auto;
}

.card{
    background:white;
    border-radius:15px;
    box-shadow:0 5px 15px rgba(0,0,0,.15);
    overflow:hidden;
}

.header{
    background:#ff6b00;
    color:white;
    text-align:center;
    padding:30px 20px;
}

.avatar{
    width:90px;
    height:90px;
    border-radius:50%;
    background:white;
    color:#ff6b00;
    font-size:40px;
    font-weight:bold;
    display:flex;
    align-items:center;
    justify-content:center;
    margin:0 auto 15px;
}

.header h2{
    font-size:28px;
}

.content{
    padding:30px;
}

.info{
    margin-bottom:20px;
}

.label{
    color:#777;
    font-size:14px;
}

.value{
    font-size:18px;
    font-weight:bold;
    color:#333;
    margin-top:5px;
}

.buttons{
    margin-top:30px;
}

.btn{
    display:block;
    width:100%;
    text-align:center;
    text-decoration:none;
    background:#ff6b00;
    color:white;
    padding:14px;
    margin-bottom:15px;
    border-radius:8px;
    font-size:17px;
    transition:.3s;
}

.btn:hover{
    background:#e65c00;
}

.logout{
    background:#dc3545;
}

.logout:hover{
    background:#bb2d3b;
}

</style>

</head>

<body>

<div class="container">

<div class="card">

<div class="header">

<div class="avatar">

<%= user.getUserName().substring(0,1).toUpperCase() %>

</div>

<h2>My Profile</h2>

</div>

<div class="content">

<div class="info">
<div class="label">Full Name</div>
<div class="value"><%= user.getUserName() %></div>
</div>

<div class="info">
<div class="label">Email Address</div>
<div class="value"><%= user.getEmail() %></div>
</div>

<div class="info">
<div class="label">Delivery Address</div>
<div class="value"><%= user.getAddress() %></div>
</div>

<div class="info">
<div class="label">Role</div>
<div class="value">
<%= user.getRole() == null ? "Customer" : user.getRole() %>
</div>
</div>

<div class="buttons">

<a href="orderHistory" class="btn">
📦 My Orders
</a>

<a href="callRestaurantServlet" class="btn">
🏠 Home
</a>

<a href="logout" class="btn logout">
🚪 Logout
</a>

</div>

</div>

</div>

</div>

</body>
</html>
