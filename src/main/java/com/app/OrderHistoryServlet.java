package com.app;

import java.io.IOException;
import java.util.List;

import com.app.DAOImpl.orderDAOImpl;
import com.app.Model.Order;
import com.app.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orderHistory")
public class OrderHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {

            if (session == null) {
                session = req.getSession();
            }

            session.setAttribute("redirectAfterLogin", "orderHistory");
            resp.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        orderDAOImpl dao = new orderDAOImpl();

        List<Order> orders = dao.getOrdersByUser(user.getUserId());

        req.setAttribute("orders", orders);

        RequestDispatcher rd =
                req.getRequestDispatcher("orderHistory.jsp");

        rd.forward(req, resp);
    }
}