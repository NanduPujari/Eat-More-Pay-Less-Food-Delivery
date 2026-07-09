<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List, com.app.Model.Menu, com.app.Model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurant Menu</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:#f5f5f5;
}

/* HEADER */

.header{
    background:white;
    padding:20px 50px;
    box-shadow:0 2px 10px rgba(0,0,0,0.1);
}

.restaurant-info{
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.restaurant-name h1{
    color:#222;
    margin-bottom:10px;
}

.restaurant-name p{
    color:gray;
}

.rating-box{
    background:#fff;
    border:1px solid #ddd;
    padding:15px;
    border-radius:10px;
    text-align:center;
}

.rating{
    color:green;
    font-weight:bold;
    font-size:18px;
}

/* SEARCH */

.search-section{
    margin:25px auto;
    width:90%;
}

.search-section input{
    width:100%;
    padding:15px;
    border:none;
    border-radius:10px;
    font-size:16px;
    box-shadow:0 2px 8px rgba(0,0,0,0.1);
}

/* FILTERS */

.filters{
    width:90%;
    margin:auto;
    display:flex;
    gap:10px;
    flex-wrap:wrap;
    margin-bottom:25px;
}

.filter-btn{
    padding:10px 20px;
    border:none;
    border-radius:25px;
    background:white;
    cursor:pointer;
    transition:.3s;
}

.filter-btn:hover{
    background:#ff5200;
    color:white;
}

/* MENU LAYOUT */

.container{
    width:90%;
    margin:auto;
    display:grid;
    grid-template-columns:3fr 1fr;
    gap:20px;
}

/* FOOD ITEMS */

.menu-items{
    display:flex;
    flex-direction:column;
    gap:20px;
}

.food-card{
    background:white;
    border-radius:15px;
    padding:20px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 3px 10px rgba(0,0,0,0.08);
    transition:.3s;
}

.food-card:hover{
    transform:translateY(-5px);
}

.food-info{
    width:70%;
}

.food-info h3{
    margin-bottom:10px;
}

.food-price{
    color:#ff5200;
    font-weight:bold;
    margin-bottom:10px;
}

.food-desc{
    color:gray;
    font-size:14px;
}

.food-image{
    text-align:center;
}

.food-image img{
    width:140px;
    height:120px;
    object-fit:cover;
    border-radius:12px;
}

.add-btn{
    margin-top:10px;
    padding:10px 25px;
    border:none;
    background:#27ae60;
    color:white;
    border-radius:8px;
    cursor:pointer;
    font-weight:bold;
}

.add-btn:hover{
    background:#219150;
}

/* CART */

.cart{
    background:white;
    padding:20px;
    border-radius:15px;
    height:fit-content;
    position:sticky;
    top:20px;
    box-shadow:0 3px 10px rgba(0,0,0,0.08);
}

.cart h2{
    margin-bottom:20px;
}

.cart-item{
    margin-bottom:10px;
    color:#555;
}

.checkout-btn{
    width:100%;
    margin-top:20px;
    padding:15px;
    border:none;
    background:#ff5200;
    color:white;
    font-size:16px;
    border-radius:10px;
    cursor:pointer;
}

.checkout-btn:hover{
    background:#e64a00;
}

@media(max-width:900px){

.container{
    grid-template-columns:1fr;
}

.cart{
    position:static;
}

.food-card{
    flex-direction:column;
    gap:15px;
}

.food-info{
    width:100%;
}

}

</style>
</head>
<body>

<div class="header">

<%
Restaurant restaurant = (Restaurant)request.getAttribute("restaurant");
%>

    <div class="restaurant-info">

        <div class="restaurant-name">
            <h1><%= restaurant.getName()%>'s Menu</h1>
            <p><%= restaurant.getCuisineType() %> • <%= restaurant.getAddress() %> • <%= restaurant.getDeliveryTime() %> mins</p>
        </div>

        <div class="rating-box">
            <div class="rating">★ <%= restaurant.getRating() %></div>
            <small>10K+ Ratings</small>
        </div>

    </div>

</div>

<div class="search-section">
    <input type="text" placeholder="Search for dishes...">
</div>

<div class="filters">
    <button class="filter-btn">Biryani</button>
    <button class="filter-btn">Starter</button>
    <button class="filter-btn">Veg</button>
    <button class="filter-btn">Non-Veg</button>
    <button class="filter-btn">Desserts</button>
</div>

<div class="container">

<% 
List<Menu> allMenusByRestaurant = (List<Menu>)request.getAttribute("allMenusByRestaurant");

for (Menu menu : allMenusByRestaurant) 
{	
%>
	    <div class="menu-items">

        <div class="food-card">

            <div class="food-info">
                <h3><%= menu.getDescription() %></h3>
                <p class="food-price">₹<%= menu.getPrice() %></p>
                <p class="food-desc">
                    <%= menu.getDescription() %>
                </p>
            </div>

            <div class="food-image">
                <img src=<%= menu.getImagePath() %> alt="">
                <br>
                <form action="cartServlet">
                	
                	<input type="hidden" name="menuId" value= "<%= menu.getMenuId()%>">
                	<input type="hidden" name="restaurantId" value= "<%= menu.getRestaurantId() %>">
                	<input type="hidden" name="quantity" value= "1">
                    <input type="hidden" name="action" value= "add">
                	<button class="add-btn">ADD to Cart</button>
                </form>
                
                
                
            </div>

        </div>    
        

    </div>
	

<% 	
}
%>    

</div>

<footer class="footer">
	<p> Eat more pay Less. Menu Page</p>
</footer>

</body>
</html>