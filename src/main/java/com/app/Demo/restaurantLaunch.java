package com.app.Demo;

import java.util.List;
import java.util.Scanner;

import com.app.DAOImpl.restaurantDAOImpl;
import com.app.Model.Restaurant;

public class restaurantLaunch {

	public static void main(String[] args) {

		/*
		// Add Restaurant

		Scanner scan = new Scanner(System.in);

		System.out.println("Enter Name:");
		String name = scan.next();

		System.out.println("Enter Cuisine Type:");
		String cuisineType = scan.next();

		System.out.println("Enter Delivery Time:");
		int deliveryTime = scan.nextInt();

		System.out.println("Enter Address:");
		String address = scan.next();

		System.out.println("Enter Rating:");
		double rating = scan.nextDouble();

		System.out.println("Is Active (true/false):");
		boolean isActive = scan.nextBoolean();

		System.out.println("Enter Image Path:");
		String imagePath = scan.next();

		Restaurant restaurant = new Restaurant(name,cuisineType,
				deliveryTime,address,rating,isActive,imagePath);

		restaurantDAOImpl dao = new restaurantDAOImpl();
		dao.addRestaurant(restaurant);
		*/

		/*
		// Get Restaurant

		restaurantDAOImpl dao = new restaurantDAOImpl();
		Restaurant r = dao.getRestaurant(1);

		System.out.println(r);
		*/

		/*
		// Update Restaurant

		restaurantDAOImpl dao = new restaurantDAOImpl();

		Restaurant r = dao.getRestaurant(1);

		r.setRating(4.8);

		dao.updateRestaurant(r);

		System.out.println("Restaurant Updated");
		*/

		/*
		// Delete Restaurant

		restaurantDAOImpl dao = new restaurantDAOImpl();

		dao.deleteRestaurant(1);

		System.out.println("Restaurant Deleted");
		*/

		
		// Get All Restaurants

		restaurantDAOImpl dao = new restaurantDAOImpl();

		List<Restaurant> list = dao.getAllRestaurant();

		for(Restaurant r : list) {
			System.out.println(r);
		}
		
	}
}