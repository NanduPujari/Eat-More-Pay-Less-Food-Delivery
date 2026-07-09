package com.app.DAOImpl;

import java.sql.*;
import java.util.*;

import com.app.DAO.menuDAO;
import com.app.Model.Menu;
import com.app.Utility.DBConnection;

public class menuDAOImpl implements menuDAO {

    private static final String INSERT =
            "INSERT INTO Menu(RestaurantID,ItemName,Description,Price,IsAvailable,ImagePath) VALUES(?,?,?,?,?,?)";

    private static final String SELECT =
            "SELECT * FROM Menu WHERE MenuID=?";

    private static final String UPDATE =
            "UPDATE Menu SET RestaurantID=?,ItemName=?,Description=?,Price=?,IsAvailable=?,ImagePath=? WHERE MenuID=?";

    private static final String DELETE =
            "DELETE FROM Menu WHERE MenuID=?";

    private static final String SELECT_ALL =
            "SELECT * FROM Menu";
    private static final String SELECT_BY_RESTAURANT =
            "SELECT * FROM Menu WHERE RestaurantID=?";

    @Override
    public void addMenu(Menu menu) {
    	
    	Connection con = DBConnection.getConnection();
    	try {
			PreparedStatement pstmt = con.prepareStatement(INSERT);
			pstmt.setInt(1, menu.getRestaurantId());
	        pstmt.setString(2, menu.getItemName());
	        pstmt.setString(3, menu.getDescription());
	        pstmt.setDouble(4, menu.getPrice());
	        pstmt.setBoolean(5, menu.isAvailable());
	        pstmt.setString(6, menu.getImagePath());
	        
	        pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }

    @Override
    public Menu getMenu(int menuId) {
    	
    	Menu menu = null;
    	
    	Connection con = DBConnection.getConnection();
    	try {
			PreparedStatement pstmt = con.prepareStatement(SELECT);
			pstmt.setInt(1, menuId);
			
			ResultSet res = pstmt.executeQuery();
			
			if(res.next()) {
				menu = new Menu(
						res.getInt("MenuID"),
						res.getInt("RestaurantID"),
						res.getString("ItemName"),
						res.getString("Description"),
						res.getDouble("Price"),
						res.getBoolean("IsAvailable"),
						res.getString("ImagePath")						
						);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    	
        return menu;
    }

    @Override
    public void updateMenu(Menu menu) {
    	
    	Connection con = DBConnection.getConnection();
    	try {
    		
			PreparedStatement pstmt = con.prepareStatement(UPDATE);
	        pstmt.setInt(1, menu.getRestaurantId());
	        pstmt.setString(2, menu.getItemName());
	        pstmt.setString(3, menu.getDescription());
	        pstmt.setDouble(4, menu.getPrice());
	        pstmt.setBoolean(5, menu.isAvailable());
	        pstmt.setString(6, menu.getImagePath());
	        pstmt.setInt(7, menu.getMenuId());
	
			pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    @Override
    public void deleteMenu(int menuId) {
    	Connection con = DBConnection.getConnection();
    	try {
    		
			PreparedStatement pstmt = con.prepareStatement(DELETE);
			pstmt.setInt(menuId, menuId);
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }

    @Override
    public List<Menu> getAllMenu() {
    	List<Menu> menuList = new ArrayList<>();
    	
    	Connection con = DBConnection.getConnection();
    	try {
			Statement stmt = con.createStatement();
			
			ResultSet res = stmt.executeQuery(SELECT_ALL);
			
			while(res.next()) {
				
				Menu menu = new Menu(
						
						res.getInt("MenuID"),
	                    res.getInt("RestaurantID"),
	                    res.getString("ItemName"),
	                    res.getString("Description"),
	                    res.getDouble("Price"),
	                    res.getBoolean("IsAvailable"),
	                    res.getString("ImagePath")					
						
						);
				menuList.add(menu);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    	
        return menuList;
    }

	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {
		
		List<Menu> menuList = new ArrayList<>();
		Connection con = DBConnection.getConnection();
		
		try {
			
			PreparedStatement pstmt = con.prepareStatement(SELECT_BY_RESTAURANT);
			pstmt.setInt(1, restaurantId);
			
			ResultSet res = pstmt.executeQuery();
			
			while (res.next()) {

	            Menu menu = new Menu(
	                    res.getInt("MenuID"),
	                    res.getInt("RestaurantID"),
	                    res.getString("ItemName"),
	                    res.getString("Description"),
	                    res.getDouble("Price"),
	                    res.getBoolean("IsAvailable"),
	                    res.getString("ImagePath")
	            );

	            menuList.add(menu);
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return menuList;
	}
	
	public List<Menu> searchMenu(String keyword){

	    List<Menu> list = new ArrayList<>();

	    String sql =
	    "SELECT * FROM Menu WHERE ItemName LIKE ?";

	    try(Connection con=DBConnection.getConnection();
	        PreparedStatement ps=con.prepareStatement(sql)){

	        ps.setString(1,"%"+keyword+"%");

	        ResultSet rs=ps.executeQuery();

	        while(rs.next()){

	            list.add(new Menu(

	                rs.getInt("MenuID"),
	                rs.getInt("RestaurantID"),
	                rs.getString("ItemName"),
	                rs.getString("Description"),
	                rs.getDouble("Price"),
	                rs.getBoolean("IsAvailable"),
	                rs.getString("ImagePath")

	            ));
	        }

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return list;
	}
}