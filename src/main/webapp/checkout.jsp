<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.app.Model.Cart" %>
<%@ page import="com.app.Model.CartItem" %>
<%@ page import="java.util.Map" %>

<%
Cart cart = (Cart) session.getAttribute("cart");

if(cart == null){
    response.sendRedirect("cart.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, sans-serif;
}

body{
    background:#f5f5f5;
}

.container{
    width:95%;
    margin:30px auto;
    display:flex;
    gap:30px;
}

.left{
    width:65%;
}

.right{
    width:35%;
}

.card{
    background:#fff;
    border-radius:10px;
    box-shadow:0 2px 10px rgba(0,0,0,.1);
    margin-bottom:25px;
}

.card h2{
    padding:20px;
    border-bottom:1px solid #ddd;
}

.card-body{
    padding:20px;
}

input[type=text],
input[type=number]{

    width:100%;
    padding:14px;
    margin-bottom:20px;
    border:1px solid #ccc;
    border-radius:8px;
    font-size:16px;
}

.row-input{
    display:flex;
    gap:20px;
}

.payment label{
    display:block;
    margin-bottom:18px;
    font-size:18px;
}

.summary-row{

    display:flex;
    justify-content:space-between;
    margin:15px 0;
    font-size:18px;
}

.total{

    font-size:28px;
    color:orangered;
    font-weight:bold;
}

button{

    width:100%;
    padding:16px;
    background:orangered;
    color:white;
    border:none;
    border-radius:8px;
    font-size:22px;
    cursor:pointer;
    margin-top:20px;
}

button:hover{

    background:#e85d00;
}

hr{

    margin:15px 0;
    border:0;
    border-top:1px solid #ddd;
}

.back-cart-btn{
    display:block;
    text-align:center;
    margin-top:15px;
    color:#ff6b00;
    text-decoration:none;
    font-weight:bold;
}

</style>

</head>

<body>

<div class="container">

    <!-- LEFT SIDE -->
    <div class="left">

        <div class="card">

            <h2>📍 Delivery Address</h2>

            <div class="card-body">

                <form action="checkout" method="post">

                    <input type="text"
                           name="fullName"
                           placeholder="Full Name"
                           required>

                    <input type="text"
                           name="mobile"
                           placeholder="Mobile Number"
                           required>

                    <input type="text"
                           name="address"
                           placeholder="House No, Street, Area, Landmark"
                           required>

                    <div class="row-input">

                        <input type="text"
                               name="city"
                               placeholder="City"
                               required>

                        <input type="text"
                               name="pincode"
                               placeholder="Pincode"
                               required>

                    </div>

            </div>

        </div>

        <div class="card">

            <h2>💳 Payment Method</h2>

            <div class="card-body payment">

                <label>
                    <input type="radio"
							name="payment"
							value="Cash"
							checked>
                    Cash on Delivery
                </label>

                <label>
                    <input type="radio"
                           name="payment"
                           value="UPI">
                    UPI
                </label>

                <label>
                    <input type="radio"
                           name="payment"
                           value="Card">
                    Credit / Debit Card
                </label>

            </div>

        </div>

    </div>


    <!-- RIGHT SIDE -->
    <div class="right">

        <div class="card">

            <h2>🛒 Order Summary</h2>

            <div class="card-body">

                <%
                for(CartItem item : cart.getItems().values()){
                %>

                <div class="summary-row">

                    <span>
                        <%= item.getName() %> × <%= item.getQuantity() %>
                    </span>

                    <span>
                        ₹<%= item.getTotalPayment() %>
                    </span>

                </div>

                <%
                }
                %>

                <hr>

                <div class="summary-row">

                    <span>Item Total</span>

                    <span>
                        ₹<%= cart.getItemTotal() %> 
                    </span>

                </div>

                <div class="summary-row">

                    <span>Delivery Fee</span>

                    <span>
                        ₹30
                    </span>

                </div>

                <div class="summary-row">

                    <span>GST</span>

                    <span>
                        ₹15
                    </span>

                </div>

                <hr>

                <div class="summary-row total">

                   
                    
                    <%
					double orderBill = cart.getGrandTotal();
					session.setAttribute("orderBill", orderBill);
					%>
					
					 <span>Total</span>

                    <span>
                        ₹<%= cart.getGrandTotal() %>
                        
                       
                    </span>
                    
                    

                </div>
                
                

               
                	<button type="submit">
                    Place Order
                	</button>
                
                
                <a href= "cart.jsp" class="back-cart-btn">Back to Cart</a>
                

            </div>

        </div>

    </div>

</div>

             	</form>

</body>
</html>