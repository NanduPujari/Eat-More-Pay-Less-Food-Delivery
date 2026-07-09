package com.app.DAO;

import java.util.List;

import com.app.Model.Order;

public interface orderDAO {
	
	int addOrder(Order order);
	Order getOrder(int orderId);
	void updateOrder(Order order);
	void deleteOrder(int orderId);
	List<Order> getAllOrders();
	List<Order> getOrdersByUser(int userId);

}
