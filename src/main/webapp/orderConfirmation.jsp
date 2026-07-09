<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:linear-gradient(135deg,#ffecd2,#fcb69f);
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{

    background:white;
    width:520px;
    padding:40px;
    border-radius:20px;
    text-align:center;
    box-shadow:0 10px 25px rgba(0,0,0,.2);
    animation:popup .6s ease;
}

@keyframes popup{

    from{
        opacity:0;
        transform:scale(.8);
    }

    to{
        opacity:1;
        transform:scale(1);
    }

}

.tick{

    width:100px;
    height:100px;
    background:#4CAF50;
    color:white;
    border-radius:50%;
    margin:auto;
    display:flex;
    justify-content:center;
    align-items:center;
    font-size:55px;
    margin-bottom:20px;
}

h1{

    color:#333;
    margin-bottom:15px;
}

p{

    color:#666;
    line-height:1.8;
    font-size:17px;
}

.highlight{

    color:#ff5722;
    font-weight:bold;
}

.quote{

    margin-top:25px;
    color:#444;
    font-style:italic;
}

.buttons{

    margin-top:35px;
}

.btn{

    display:inline-block;
    text-decoration:none;
    color:white;
    background:#ff5722;
    padding:14px 30px;
    border-radius:30px;
    margin:10px;
    transition:.3s;
    font-size:16px;
}

.btn:hover{

    background:#e64a19;
    transform:translateY(-3px);
}

.secondary{

    background:#4CAF50;
}

.secondary:hover{

    background:#388E3C;
}

.footer{

    margin-top:30px;
    color:#999;
    font-size:14px;
}

.confetti-container{
    position:fixed;
    top:0;
    left:0;
    width:100%;
    height:100%;
    overflow:hidden;
    pointer-events:none;
}

.confetti{
    position:absolute;
    top:-20px;
    width:12px;
    height:12px;
    animation:fall 5s linear infinite;
}

@keyframes fall{

    from{
        transform:translateY(0) rotate(0deg);
    }

    to{
        transform:translateY(110vh) rotate(720deg);
    }

}

.c1{left:5%; background:#ff5722; animation-delay:0s;}
.c2{left:12%; background:#4CAF50; animation-delay:.5s;}
.c3{left:20%; background:#2196F3; animation-delay:1s;}
.c4{left:30%; background:#FFC107; animation-delay:1.5s;}
.c5{left:40%; background:#E91E63; animation-delay:2s;}
.c6{left:50%; background:#9C27B0; animation-delay:2.5s;}
.c7{left:60%; background:#00BCD4; animation-delay:3s;}
.c8{left:70%; background:#8BC34A; animation-delay:1.2s;}
.c9{left:78%; background:#FF9800; animation-delay:2.8s;}
.c10{left:86%; background:#F44336; animation-delay:.8s;}
.c11{left:92%; background:#3F51B5; animation-delay:1.8s;}
.c12{left:97%; background:#795548; animation-delay:3.5s;}

</style>

</head>
<body>

<div class="container">

<div class="tick">
✓
</div>

<h1>Order Confirmed!</h1>

<p>
Thank you for choosing
<span class="highlight">Eat More Pay Less</span>.
</p>

<p>
Your delicious food is now being prepared by our chefs.
Our delivery partner will be on the way soon.
</p>

<p class="quote">
🍔 "Good food is the ingredient that binds us together."
</p>

<div class="buttons">



<a href="callRestaurantServlet" class="btn secondary">
🏠 Home
</a>

<a href="orderHistory" class="btn">
📦 My Orders
</a>

</div>

<div class="footer">

Estimated Delivery Time<br>
<b>25 - 40 Minutes</b>

<br><br>

We've received your order successfully.

Our restaurant has started preparing your meal.

You'll be notified once your order is out for delivery.

</div>

<div class="confetti-container">

    <span class="confetti c1"></span>
    <span class="confetti c2"></span>
    <span class="confetti c3"></span>
    <span class="confetti c4"></span>
    <span class="confetti c5"></span>
    <span class="confetti c6"></span>
    <span class="confetti c7"></span>
    <span class="confetti c8"></span>
    <span class="confetti c9"></span>
    <span class="confetti c10"></span>
    <span class="confetti c11"></span>
    <span class="confetti c12"></span>

</div>

</div>



</body>
</html>