package com.app.DAO;

import java.util.List;

import com.app.Model.OrderItem;

public interface orderItemDAO {
	
	void addOrderItem(OrderItem orderItem);
	OrderItem getOrderItem(int orderItemId);
	void updateOrderItem(OrderItem orderItem);
	void deleteOrderItem(int orderItemId);
	List<OrderItem> getAllOrderItem();
	List<OrderItem> getOrderItemsByOrderId(int orderId);

}
