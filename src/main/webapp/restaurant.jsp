<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List, com.app.Model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Eat More Pay Less</title>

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

/* ================= NAVBAR ================= */

.navbar{
    background:#ff5a00;
    padding:15px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    flex-wrap:wrap;
}

.logo{
    color:#fff;
    font-size:32px;
    font-weight:bold;
}

.search-box{
    width:250px;
}

.search-box input{
    width:100%;
    padding:14px 20px;
    border:none;
    border-radius:50px;
    outline:none;
    font-size:16px;
}

.nav-links{
    display:flex;
    align-items:center;
    gap:20px;
}

.nav-links a{
    text-decoration:none;
    color:white;
    font-weight:600;
}

.btn{
    background:white;
    color:#ff5a00 !important;
    padding:10px 20px;
    border-radius:30px;
}

/* ================= HERO SECTION ================= */
/* ================= HERO SECTION ================= */

.hero{
    margin:25px;
    height:500px;
    border-radius:25px;
    overflow:hidden;
    position:relative;
}

.slider{
    position:absolute;
    width:100%;
    height:100%;
}

.slider img{
    position:absolute;
    width:100%;
    height:100%;
    object-fit:cover;
    opacity:0;
    animation:slideShow 20s infinite;
}

.slider img:nth-child(1){
    animation-delay:0s;
}

.slider img:nth-child(2){
    animation-delay:5s;
}

.slider img:nth-child(3){
    animation-delay:10s;
}

.slider img:nth-child(4){
    animation-delay:15s;
}

@keyframes slideShow{

    0%{
        opacity:0;
    }

    5%{
        opacity:1;
    }

    25%{
        opacity:1;
    }

    30%{
        opacity:0;
    }

    100%{
        opacity:0;
    }

}

.overlay{
    position:absolute;
    width:100%;
    height:100%;
    background:rgba(0,0,0,0.55);
    z-index:1;
}

.hero-content{
    position:absolute;
    top:50%;
    left:70px;
    transform:translateY(-50%);
    color:white;
    max-width:650px;
    z-index:2;
}/* ================= CATEGORIES ================= */

.section-title{
    font-size:36px;
    margin:30px;
}

.categories{
    display:flex;
    justify-content:center;
    gap:35px;
    flex-wrap:wrap;
    margin-bottom:50px;
}

.category{
    text-align:center;
}

.category img{
    width:120px;
    height:120px;
    border-radius:50%;
    object-fit:cover;
    padding:8px;
    background:white;
    box-shadow:0 4px 12px rgba(0,0,0,.1);
}

.category h4{
    margin-top:10px;
    font-size:18px;
}

/* ================= RESTAURANTS ================= */

.restaurant-heading{
    text-align:center;
    font-size:40px;
    margin-bottom:30px;
}

.restaurants{
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(300px,1fr));
    gap:25px;
    padding:20px 40px 60px;
}

.card{
    background:white;
    border-radius:15px;
    overflow:hidden;
    box-shadow:0 5px 15px rgba(0,0,0,.08);
}

.card-image{
    position:relative;
}

.card-image img{
    width:100%;
    height:220px;
    object-fit:cover;
}

.discount{
    position:absolute;
    top:10px;
    left:10px;
    background:#ff5a00;
    color:white;
    padding:8px 15px;
    border-radius:20px;
    font-weight:bold;
}

.card-content{
    padding:18px;
}

.card-content h3{
    margin-bottom:10px;
}

.info{
    color:#666;
    margin-bottom:8px;
}

.price-row{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-top:15px;
}

.price{
    color:#ff5a00;
    font-size:28px;
    font-weight:bold;
}

.cart-btn{
    background:#ff5a00;
    color:white;
    border:none;
    padding:12px 22px;
    border-radius:10px;
    cursor:pointer;
    font-weight:bold;
}

/* ================= RESPONSIVE ================= */

@media(max-width:900px){

    .navbar{
        flex-direction:column;
        gap:15px;
    }

    .search-box{
        width:80%;
    }

    .hero-content{
        left:40px;
    }

    .hero-content h1{
        font-size:45px;
    }

    .hero-content p{
        font-size:22px;
    }
}

.restaurant-link{
    text-decoration:none;
    color:inherit;
    display:block;
}

.restaurant-link .card{
    transition:all 0.3s ease;
}

.restaurant-link:hover .card{
    transform:translateY(-8px);
    box-shadow:0 12px 25px rgba(0,0,0,0.15);
}

.restaurant-link:hover h3{
    color:#ff5a00;
}

.no-result{

    width:100%;
    text-align:center;
    padding:80px 20px;
    grid-column:1/-1;
}

.no-result img{

    width:220px;
    margin-bottom:20px;
}

.no-result h2{

    color:#444;
    font-size:32px;
    margin-bottom:10px;
}

.no-result p{

    color:#777;
    font-size:18px;
    margin-bottom:30px;
}

.back-btn{

    display:inline-block;
    background:#ff5a00;
    color:white;
    padding:14px 30px;
    border-radius:10px;
    text-decoration:none;
    font-weight:bold;
}

.back-btn:hover{

    background:#e65a00;
}


</style>

</head>
<body>

<!-- NAVBAR -->

<nav class="navbar">

    <div class="logo">
        Eat More Pay Less 🍔
    </div>

    <div class="search-box">

    <form action="callRestaurantServlet" method="get">

        <input
            type="text"
            name="search"
            placeholder="Search restaurants, dishes..."
            value="<%= request.getParameter("search")==null ? "" : request.getParameter("search") %>">

    </form>

</div>

    <div class="nav-links">
        <a href="#">Home</a>
        <a href="orderHistory">My Orders</a>
        <a href="cart.jsp">Cart</a>
        <a href="login.html" class="btn">Login</a>
        <a href="register.html" class="btn">Sign Up</a>
        <a href="Profile.jsp">Profile</a>
        
    </div>

</nav>

<!-- HERO SECTION -->

<section class="hero">

    <div class="slider">

        <img src="images/banner1.png">

        <img src="images/banner2.png">

        <img src="images/banner3.png">

        <img src="images/banner4.png">

    </div>

    <div class="overlay"></div>

    <div class="hero-content">

        <h1>
            Fresh Food
            <span>Fast Delivery</span>
        </h1>

        <p>
            Order your favorites and enjoy every bite.
        </p>

        <button class="order-btn">
            Order Now →
        </button>

    </div>

</section>

<!-- FOOD CATEGORIES -->



<!-- RESTAURANTS -->

<h2 class="restaurant-heading">Popular Restaurants</h2>

<div class="restaurants">

<%
List<Restaurant> allRestaurants =
(List<Restaurant>)request.getAttribute("allRestaurants");

if(allRestaurants != null && !allRestaurants.isEmpty()){

for(Restaurant restaurant : allRestaurants){
%>

<a href="menuServlet?restaurantID=<%= restaurant.getRestaurantId() %>"
   class="restaurant-link">

    <div class="card">

        <div class="card-image">
            <img src="<%= restaurant.getImagePath() %>">
        </div>

        <div class="card-content">
            <h3><%= restaurant.getName() %></h3>

            <div class="info">
                ⭐ <%= restaurant.getRating() %> |
                <%= restaurant.getDeliveryTime() %> mins |
                <%= restaurant.getCuisineType() %>
            </div>

            <div class="info">
                📍 <%= restaurant.getAddress() %>
            </div>

            <div class="price-row">
                <div class="price">
                   ₹<%= restaurant.getPrice() %>
                </div>

                
            </div>
        </div>

    </div>

</a>

<%
    }
}
else{
%>

<div class="no-result">

    <img src="images/nofood.png">

    <h2>No Restaurants Found</h2>

    <p>
        We couldn't find any restaurant matching your search.
    </p>

    <a href="callRestaurantServlet" class="back-btn">
        View All Restaurants
    </a>

</div>

<%
}
%>

</div>




</body>
</html>