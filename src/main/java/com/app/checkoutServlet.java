package com.app;

import java.io.IOException;
import java.sql.Timestamp;

import com.app.DAOImpl.orderDAOImpl;
import com.app.DAOImpl.orderItemDAOImpl;
import com.app.Model.Cart;
import com.app.Model.CartItem;
import com.app.Model.Order;
import com.app.Model.OrderItem;
import com.app.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class checkoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

         //
        System.out.println("========== CHECKOUT START ==========");
        
        User user = (User) session.getAttribute("user");
        System.out.println("User = " + user);
        Cart cart = (Cart) session.getAttribute("cart");
        System.out.println("Cart = " + cart);
        Integer restaurantId =
                (Integer) session.getAttribute("restaurantId");
        System.out.println("RestaurantId = " + restaurantId);

        if (user == null) {

            session.setAttribute("redirectAfterLogin", "checkout.jsp");

            resp.sendRedirect("login.html");
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        String payment = req.getParameter("payment");
        System.out.println("Payment = " + payment);
        

        double orderBill = cart.getItemTotal() + 30 + 15;

        Order order = new Order();

        order.setUserId(user.getUserId());
        order.setRestaurantId(restaurantId);
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setStatus("Pending");
        order.setPaymentMethod(payment);
        order.setTotalAmount(orderBill);

        orderDAOImpl orderDAO = new orderDAOImpl();

        int orderId = orderDAO.addOrder(order);
        System.out.println("Generated Order ID = " + orderId);

        orderItemDAOImpl orderItemDAO = new orderItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setItemTotal(item.getTotalPayment());

            orderItemDAO.addOrderItem(orderItem);
        }

        // Clear cart after saving all items
        session.removeAttribute("cart");
        session.removeAttribute("restaurantId");

        resp.sendRedirect("orderConfirmation.jsp");
    }
}