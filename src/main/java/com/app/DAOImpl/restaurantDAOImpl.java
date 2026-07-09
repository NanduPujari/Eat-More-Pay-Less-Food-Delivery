package com.app.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.app.DAO.restaurantDAO;
import com.app.Model.Restaurant;
import com.app.Utility.DBConnection;

public class restaurantDAOImpl implements restaurantDAO {

    private static final String INSERT =
            "INSERT INTO Restaurant(Name,CuisineType,DeliveryTime,Address,Rating,IsActive,ImagePath) VALUES(?,?,?,?,?,?,?,?)";

    private static final String SELECT =
            "SELECT * FROM Restaurant WHERE RestaurantID=?";

    private static final String UPDATE =
            "UPDATE Restaurant SET Name=?,CuisineType=?,DeliveryTime=?,Address=?,Rating=?,IsActive=?,ImagePath=? WHERE RestaurantID=?";

    private static final String DELETE =
            "DELETE FROM Restaurant WHERE RestaurantID=?";

    private static final String SELECT_ALL =
            "SELECT * FROM Restaurant";

    @Override
    public void addRestaurant(Restaurant restaurant) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(INSERT)) {

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setDouble(5, restaurant.getRating());
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setString(7, restaurant.getImagePath());
            pstmt.setInt(8, restaurant.getPrice());

            pstmt.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(SELECT)) {

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                restaurant = new Restaurant(
                        rs.getInt("RestaurantID"),
                        rs.getString("Name"),
                        rs.getString("CuisineType"),
                        rs.getInt("DeliveryTime"),
                        rs.getString("Address"),
                        rs.getDouble("Rating"),
                        rs.getBoolean("IsActive"),
                        rs.getString("ImagePath"),
                		rs.getInt("Price"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(UPDATE)) {

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setDouble(5, restaurant.getRating());
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setString(7, restaurant.getImagePath());
            pstmt.setInt(8, restaurant.getRestaurantId());
            pstmt.setInt(9, restaurant.getPrice());
            

            pstmt.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(DELETE)) {

            pstmt.setInt(1, restaurantId);
            pstmt.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> getAllRestaurant() {

        List<Restaurant> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement()) {

            ResultSet rs = stmt.executeQuery(SELECT_ALL);

            while(rs.next()) {

                list.add(new Restaurant(
                        rs.getInt("RestaurantID"),
                        rs.getString("Name"),
                        rs.getString("CuisineType"),
                        rs.getInt("DeliveryTime"),
                        rs.getString("Address"),
                        rs.getDouble("Rating"),
                        rs.getBoolean("IsActive"),
                        rs.getString("ImagePath"),
                		rs.getInt("Price")));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<Restaurant> searchRestaurant(String search){

        List<Restaurant> list = new ArrayList<>();

        String sql =
        "SELECT DISTINCT r.* FROM restaurant r "
        + "LEFT JOIN menu m ON r.restaurantId = m.restaurantId "
        + "WHERE r.name LIKE ? "
        + "OR r.cuisineType LIKE ? "
        + "OR m.itemName LIKE ?";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){


            String keyword = "%" + search + "%";

            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);


            ResultSet rs = ps.executeQuery();


            while(rs.next()){

                Restaurant r = new Restaurant();

                r.setRestaurantId(rs.getInt("restaurantId"));
                r.setName(rs.getString("name"));
                r.setCuisineType(rs.getString("cuisineType"));
                r.setDeliveryTime(rs.getInt("deliveryTime"));
                r.setAddress(rs.getString("address"));
                r.setRating(rs.getDouble("rating"));
                r.setImagePath(rs.getString("imagePath"));

                list.add(r);
            }


        }
        catch(Exception e){
            e.printStackTrace();
        }


        return list;
    }
}
