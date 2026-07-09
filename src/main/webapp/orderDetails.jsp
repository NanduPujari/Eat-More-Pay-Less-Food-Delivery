<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.app.Model.Order,com.app.Model.OrderItem"%>

<%
Order order = (Order)request.getAttribute("order");
List<OrderItem> orderItems = (List<OrderItem>)request.getAttribute("orderItems");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Details</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#f4f4f4;
}

.container{
    width:85%;
    margin:40px auto;
}

.card{
    background:#fff;
    border-radius:12px;
    box-shadow:0 3px 10px rgba(0,0,0,.12);
    padding:30px;
}

.heading{
    font-size:32px;
    color:#ff6b00;
    margin-bottom:25px;
}

.info{
    display:flex;
    justify-content:space-between;
    margin-bottom:18px;
    font-size:18px;
}

.info label{
    font-weight:bold;
}

.table{
    width:100%;
    border-collapse:collapse;
    margin-top:25px;
}

.table th{
    background:#ff6b00;
    color:white;
    padding:15px;
}

.table td{
    padding:15px;
    text-align:center;
    border-bottom:1px solid #ddd;
}

.total{
    text-align:right;
    margin-top:30px;
    font-size:24px;
    color:#ff6b00;
    font-weight:bold;
}

.buttons{
    margin-top:35px;
    text-align:center;
}

.btn{
    display:inline-block;
    padding:12px 30px;
    background:#ff6b00;
    color:white;
    text-decoration:none;
    border-radius:8px;
    margin:10px;
}

.btn:hover{
    background:#e85d00;
}

</style>

</head>

<body>

<div class="container">

<div class="card">

<div class="heading">
🧾 Order Details
</div>

<div class="info">
<label>Order ID</label>
<span>#<%=order.getOrderId()%></span>
</div>

<div class="info">
<label>Order Date</label>
<span><%=order.getOrderDate()%></span>
</div>

<div class="info">
<label>Status</label>
<span><%=order.getStatus()%></span>
</div>

<div class="info">
<label>Payment</label>
<span><%=order.getPaymentMethod()%></span>
</div>

<table class="table">

<tr>
<th>Menu ID</th>
<th>Quantity</th>
<th>Item Total</th>
</tr>

<%
if(orderItems!=null){

for(OrderItem item:orderItems){
%>

<tr>

<td>
<%=item.getMenuId()%>
</td>

<td>
<%=item.getQuantity()%>
</td>

<td>
₹<%=item.getItemTotal()%>
</td>

</tr>

<%
}
}
%>

</table>

<div class="total">

Grand Total :
₹<%=order.getTotalAmount()%>

</div>

<div class="buttons">

<a href="orderHistory" class="btn">
← Back to Orders
</a>

<a href="callRestaurantServlet" class="btn">
🏠 Home
</a>

</div>

</div>

</div>

</body>
</html>