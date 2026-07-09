package com.app;

import java.io.IOException;

import com.app.DAOImpl.menuDAOImpl;
import com.app.Model.Cart;
import com.app.Model.CartItem;
import com.app.Model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		
		
		Integer restaurantId = (Integer)session.getAttribute("restaurantId");
		
		int newRestaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		if(cart == null ||restaurantId == null || restaurantId != newRestaurantId) {
			
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", newRestaurantId);
		}
		
		
		String action = req.getParameter("action");
		
		
		if(action.equals("add")) {
			
			addItemToCart(req,cart);
		}
		else if(action.equals("update")) {
			
			updateItemToCart(req,cart);
		}
		else if(action.equals("delete")) {
			deleteFromCart(req,cart);
		}
		
		resp.sendRedirect("cart.jsp");
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		menuDAOImpl menuDAOImpl = new menuDAOImpl();
		Menu menu = menuDAOImpl.getMenu(menuId);
		
		if(menu != null) {
			
			CartItem cartItem = new CartItem(menu.getMenuId(), menu.getRestaurantId(),menu.getItemName(), menu.getPrice(), quantity, menu.getImagePath());
			
			cart.addItem(cartItem);
		}		
	}
	
	private void updateItemToCart(HttpServletRequest req, Cart cart) {
		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		cart.updateItem(menuId, quantity);
		
	}
	
	private void deleteFromCart(HttpServletRequest req, Cart cart) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		cart.removeItem(menuId);
		
		
	}

}
