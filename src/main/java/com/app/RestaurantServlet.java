package com.app;

import java.io.IOException;
import java.util.List;

import com.app.DAOImpl.restaurantDAOImpl;
import com.app.Model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callRestaurantServlet")
public class RestaurantServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req,
	        HttpServletResponse resp)
	        throws ServletException, IOException {

	    restaurantDAOImpl dao = new restaurantDAOImpl();

	    String search = req.getParameter("search");

	    

	    List<Restaurant> restaurants;

	    if(search != null && !search.trim().isEmpty()){
	        restaurants = dao.searchRestaurant(search);
	    }
	    else{
	        restaurants = dao.getAllRestaurant();
	    }

	    req.setAttribute("allRestaurants", restaurants);
	    req.getRequestDispatcher("restaurant.jsp").forward(req, resp); 
	}

}

