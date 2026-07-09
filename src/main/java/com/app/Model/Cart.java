package com.app.Model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	private Map<Integer,CartItem> items;
	
	public Cart() {
		items = new HashMap<Integer,CartItem>();
		
	}

	public Map<Integer, CartItem> getItems() {
		return items;
	}

	public void addItem(CartItem cartItem) {
		
		int menuId = cartItem.getMenuId();
		
		if(items.containsKey(menuId)){
			CartItem existingCartItem = items.get(menuId);
			existingCartItem.setQuantity(existingCartItem.getQuantity()+1);		
		}
		else {
			
			items.put(menuId, cartItem);
		}
		
		
	}

	public void removeItem(int itemId) {
			
		items.remove(itemId);
	}

	public void updateItem(int itemId, int quantity) {
				
		if(items.containsKey(itemId)) {
			
			if(quantity > 0) {
				CartItem existingItem = items.get(itemId);
				existingItem.setQuantity(quantity);
			}else {
				items.remove(itemId);
			}
		}
	}	
	
	public double getItemTotal() {

	    double total = 0;

	    for (CartItem item : items.values()) {
	        total += item.getTotalPayment();
	    }

	    return total;
	}
	
	public int getTotalItems() {

	    int total = 0;

	    for(CartItem item : items.values()) {
	        total += item.getQuantity();
	    }

	    return total;
	}
	
	public double getGrandTotal() {
	    return getItemTotal() + 30 + 15;
	}
	

}
