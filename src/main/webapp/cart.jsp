<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.app.Model.Cart,com.app.Model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>

body{
    background:#f5f5f5;
}

.cart-container{
    margin-top:40px;
}

.cart-card{
    background:white;
    border-radius:12px;
    padding:15px;
    margin-bottom:15px;
    box-shadow:0 2px 8px rgba(0,0,0,0.06);
}

.food-img{
    width:75px;
    height:75px;
    object-fit:cover;
    border-radius:10px;
}

.quantity-box{
    display:flex;
    align-items:center;
    gap:10px;
}

.qty-btn{
    width:35px;
    height:35px;
    border:none;
    background:#ff6b00;
    color:white;
    border-radius:50%;
    font-size:18px;
    font-weight:bold;
}

.remove-btn{
    border:none;
    background:#dc3545;
    color:white;
    padding:8px 15px;
    border-radius:8px;
}

.summary-card{
    background:white;
    padding:25px;
    border-radius:15px;
    box-shadow:0 2px 10px rgba(0,0,0,0.08);
}

.add-more-btn{
    display:inline-block;
    background:#ff6b00;
    color:white;
    text-decoration:none;
    padding:12px 28px;
    border-radius:10px;
    font-size:16px;
    font-weight:600;
    transition:0.3s;
    box-shadow:0 4px 10px rgba(255,107,0,0.25);
}

.add-more-btn:hover{
    background:#e65f00;
    color:white;
    transform:translateY(-2px);
}

.checkout-btn{
    width:100%;
    background:#ff6b00;
    color:white;
    border:none;
    padding:12px;
    border-radius:10px;
    font-size:18px;
    font-weight:bold;
}

.empty-cart {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    text-align: center;
    padding: 20px;
    min-height: 70vh; /* Takes up most of the screen height naturally */
    box-sizing: border-box;
}

/* Make the image fully responsive and scale beautifully */
.empty-cart-img {
    width: 100%;
    max-width: 450px;  /* Enlarges the image, but prevents it from getting too huge on desktops */
    height: auto;      /* Keeps the original aspect ratio to prevent stretching */
    margin-bottom: 24px;
}

.empty-cart h2 {
    font-size: 24px;
    color: #333333;
    margin: 0 0 8px 0;
    font-family: sans-serif;
}

.empty-cart p {
    font-size: 16px;
    color: #666666;
    margin: 0 0 32px 0;
    font-family: sans-serif;
    max-width: 320px; /* Keeps text paragraphs tight and readable */
}

/* Clean, modern styling for your app button */
.explore-btn {
    display: inline-block;
    background-color: #ff5722; /* Feel free to change to your app's primary color */
    color: #ffffff;
    text-decoration: none;
    padding: 14px 32px;
    font-size: 16px;
    font-weight: bold;
    border-radius: 8px;
    transition: background-color 0.2s ease;
    font-family: sans-serif;
}

.explore-btn:hover {
    background-color: #e64a19; /* Slightly darker shade on hover */
}

.home-btn{
    background:#ff6b00;
    color:white;
    text-decoration:none;
    padding:8px 18px;
    border-radius:8px;
    font-weight:600;
    transition:all 0.3s ease;
    display:inline-block;
}

.home-btn:hover{
    background:#e65f00;
    color:white;
    transform:translateY(-2px);
    box-shadow:0 4px 10px rgba(255,107,0,0.3);
}
</style>
</head>
<body>


<nav class="navbar">

    <div class="logo">
        Eat More Pay Less 🍔
    </div>

   

    <div class="nav-links">
        <a href="callRestaurantServlet" class="home-btn">Home</a>       
        
    </div>

</nav>

<div class="container cart-container">

<%
Cart cart = (Cart)session.getAttribute("cart");

if(cart != null && !cart.getItems().isEmpty()){

    double itemTotal = 0;

    for(CartItem item : cart.getItems().values()){
        itemTotal += item.getPrice() * item.getQuantity();
    }

   
%>

<h2 class="mb-2">🛒 Your Cart</h2>
<p class="mb-4">Check Selected Items</p>

<div class="row">

    <!-- Cart Items -->
    <div class="col-lg-8">

        <%
        for(CartItem item : cart.getItems().values()){
        %>

        <div class="cart-card d-flex justify-content-between align-items-center">

            <div class="d-flex align-items-center">

                <img src="<%= item.getImagePath() %>" class="food-img">

                <div class="ms-3">
                    <h5><%= item.getName() %></h5>

                    <h6 class="text-success">
                        ₹<%= item.getPrice() %>
                    </h6>
                </div>

            </div>
            
           

            <div class="quantity-box">

                

                <form action="cartServlet">

                    <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">                                                 
                    <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>">

                           
                           <% if(item.getQuantity() <= 1){ %>
                           
                           	<input type="hidden" name="action" value="delete">
						   <% } else { %>
						   	<input type="hidden" name="action" value="update">
						   	<input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
						    <% } %>
						    
                    <button type="submit" class="qty-btn"> -  </button>                                           
                </form>

                

  

                <span class="fw-bold">
                    <%= item.getQuantity() %>
                </span>

                <form action="cartServlet">

                    <input type="hidden"
                           name="menuId"
                           value="<%= item.getMenuId() %>">
                     <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>">
                     
                    <input type="hidden"
                           name="action"
                           value= "update">

                    <input type="hidden"
                           name="quantity"
                           value= "<%= item.getQuantity()+1  %>">

                    <button type="submit" class="qty-btn">
                        +
                    </button>

                </form>

            </div>

            <form action="cartServlet" >
            	<input type="hidden"
                       name="action"
                       value="delete">
                <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>">
                

                <input type="hidden"
                       name="menuId"
                       value="<%= item.getMenuId() %>">

                <button type="submit" class="remove-btn">
                    Remove
                </button>

            </form>

        </div>

       <% } %>

<div class="text-center mt-4 mb-4">

    <%
    Integer restaurantId =
        (Integer)session.getAttribute("restaurantId");
    %>

    <a href="menuServlet?restaurantID=<%= restaurantId %>"
       class="add-more-btn">
        + Add More Items
    </a>

</div>

</div>

<!-- Bill Summary -->
<div class="col-lg-4">

        <div class="summary-card">

            <h4>Bill Details</h4>

            <hr>

            <div class="d-flex justify-content-between">
                <span>Item Total</span>
                <span>₹<%= itemTotal %></span>
            </div>

            
           
           

            <form action="checkout.jsp">

                <button class="checkout-btn mt-4">
                    Proceed To Checkout
                </button>

            </form>

        </div>

    </div>

</div>


          





<%
}
else{
%>

<div class="empty-cart">
    <!-- The image now uses a responsive class instead of a fixed inline width -->
    <img src="images/empty-cart.png" alt="Your Cart is Empty" class="empty-cart-img">
    
    <!-- Added a helpful message to fill empty space and guide the user -->
    <h2>Your Cart is Empty!</h2>
    <p>Your next meal is a few taps away.</p>
  
    <a href="callRestaurantServlet" class="explore-btn">
        Explore Restaurants
    </a>
</div>

<%
}
%>

</div>

</body>
</html>