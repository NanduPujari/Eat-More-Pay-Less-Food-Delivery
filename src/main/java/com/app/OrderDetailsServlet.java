package com.app;

import java.io.IOException;
import java.util.List;

import com.app.DAOImpl.orderDAOImpl;
import com.app.DAOImpl.orderItemDAOImpl;
import com.app.Model.Order;
import com.app.Model.OrderItem;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OrderDetailsServlet")
public class OrderDetailsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(req.getParameter("orderId"));

        orderDAOImpl orderDAO = new orderDAOImpl();
        orderItemDAOImpl orderItemDAO = new orderItemDAOImpl();

        Order order = orderDAO.getOrder(orderId);

        List<OrderItem> orderItems =
                orderItemDAO.getOrderItemsByOrderId(orderId);

        req.setAttribute("order", order);
        req.setAttribute("orderItems", orderItems);

        RequestDispatcher rd =
                req.getRequestDispatcher("orderDetails.jsp");

        rd.forward(req, resp);
    }
}