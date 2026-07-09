package com.app.DAO;

import java.util.List;

import com.app.Model.Menu;


public interface menuDAO {
	
	void addMenu(Menu menu);
	Menu getMenu(int menuId);
	void updateMenu(Menu menu);
	void deleteMenu(int menuId);
	List<Menu> getAllMenu();
	List<Menu> getMenuByRestaurantId(int restaurantId);

}
