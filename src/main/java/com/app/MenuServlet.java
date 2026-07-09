package com.app;

import java.io.IOException;
import java.util.List;

import com.app.DAOImpl.menuDAOImpl;
import com.app.DAOImpl.restaurantDAOImpl;
import com.app.Model.Menu;
import com.app.Model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/menuServlet")
public class MenuServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		menuDAOImpl menuDAOImpl= new menuDAOImpl();
			
		int restaurantID = Integer.parseInt(req.getParameter("restaurantID"));
		
		
		
		restaurantDAOImpl restaurantdaoimpl = new restaurantDAOImpl();
		
		Restaurant restaurant = restaurantdaoimpl.getRestaurant(restaurantID);
	
		List<Menu> allMenusByRestaurant = menuDAOImpl.getMenuByRestaurantId(restaurant.getRestaurantId());
				
		req.setAttribute("restaurant", restaurant);
		
		req.setAttribute("allMenusByRestaurant", allMenusByRestaurant);
		
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
	
	

}
