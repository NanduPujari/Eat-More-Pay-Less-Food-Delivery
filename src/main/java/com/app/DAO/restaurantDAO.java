package com.app.DAO;

import java.util.List;
import com.app.Model.Restaurant;

public interface restaurantDAO {

    void addRestaurant(Restaurant restaurant);

    Restaurant getRestaurant(int restaurantId);

    void updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(int restaurantId);

    List<Restaurant> getAllRestaurant();
    
    List<Restaurant> searchRestaurant(String keyword);
}
