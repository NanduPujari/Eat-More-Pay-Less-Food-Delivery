<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.*,com.app.Model.Order"%>

<%
List<Order> orders=(List<Order>)request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial,Helvetica,sans-serif;
}

body{
background:#f5f5f5;
}

.header{
background:#ff6b00;
color:white;
padding:20px;
text-align:center;
font-size:30px;
font-weight:bold;
box-shadow:0 3px 8px rgba(0,0,0,.2);
}

.container{
width:85%;
margin:35px auto;
}

.order-card{

background:white;
border-radius:15px;
padding:25px;
margin-bottom:25px;
box-shadow:0 5px 15px rgba(0,0,0,.12);
transition:.3s;
border-left:8px solid #ff6b00;

}

.order-card:hover{

transform:translateY(-5px);

}

.restaurant{

font-size:24px;
font-weight:bold;
color:#ff6b00;
margin-bottom:12px;

}

.info{

margin:10px 0;
font-size:18px;
color:#555;

}

.amount{

font-size:28px;
font-weight:bold;
color:#28a745;
margin:15px 0;

}

.status{

display:inline-block;
padding:8px 18px;
border-radius:30px;
background:#fff3cd;
color:#856404;
font-weight:bold;
margin-top:10px;

}

.payment{

margin-top:15px;
font-size:17px;

}

.btn{

display:inline-block;
margin-top:20px;
padding:12px 25px;
background:#ff6b00;
color:white;
text-decoration:none;
border-radius:8px;
font-weight:bold;

}

.btn:hover{

background:#e85d00;

}

.empty{

background:white;
padding:50px;
text-align:center;
border-radius:15px;
box-shadow:0 5px 15px rgba(0,0,0,.1);

}

.empty h2{

margin-bottom:20px;

}

.home{

display:inline-block;
margin-top:20px;
padding:14px 25px;
background:#ff6b00;
color:white;
text-decoration:none;
border-radius:8px;

}

</style>

</head>

<body>

<div class="header">
📦 My Orders
</div>

<div class="container">

<%

if(orders!=null && !orders.isEmpty()){

for(Order order:orders){

%>

<div class="order-card">

<div class="restaurant">
🍴 Restaurant #<%=order.getRestaurantId()%>
</div>

<div class="info">
<b>Order ID :</b>
#<%=order.getOrderId()%>
</div>

<div class="info">
📅
<%=order.getOrderDate()%>
</div>

<div class="amount">
₹ <%=order.getTotalAmount()%>
</div>

<div class="status">
<%=order.getStatus()%>
</div>

<div class="payment">
💳
<%=order.getPaymentMethod()%>
</div>

<a class="btn"
href="OrderDetailsServlet?orderId=<%=order.getOrderId()%>">
View Details
</a>

</div>

<%

}

}

else{

%>

<div class="empty">

<h2>No Orders Yet</h2>

<p>You haven't placed any orders.</p>

<a href="callRestaurantServlet" class="home">
Start Ordering
</a>

</div>

<%

}

%>

</div>

</body>
</html>