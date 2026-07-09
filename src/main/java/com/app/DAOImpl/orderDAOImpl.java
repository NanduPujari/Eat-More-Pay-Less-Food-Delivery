package com.app.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.app.DAO.orderDAO;
import com.app.Model.Order;
import com.app.Utility.DBConnection;

public class orderDAOImpl implements orderDAO {

    private static final String INSERT =
            "INSERT INTO Orders(UserID,RestaurantID,OrderDate,TotalAmount,Status, PaymentMethod) VALUES(?,?,?,?,?,?)";

    private static final String SELECT =
            "SELECT * FROM Orders WHERE OrderID=?";

    private static final String UPDATE =
            "UPDATE Orders SET UserID=?,RestaurantID=?,OrderDate=?,TotalAmount=?,Status=?,PaymentMethod=?  WHERE OrderID=?";

    private static final String DELETE =
            "DELETE FROM Orders WHERE OrderID=?";

    private static final String SELECT_ALL =
            "SELECT * FROM Orders";
    private static final String SQL = "select * from Orders"
    		+ " where UserID = ?"
    		+ " ORDER BY OrderDate DESC ";

    @Override
    public int addOrder(Order order) {
    	
    	int orderId = 0;

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS )) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setTimestamp(3, order.getOrderDate());
            pstmt.setDouble(4, order.getTotalAmount());
            pstmt.setString(5, order.getStatus());
            pstmt.setString(6, order.getPaymentMethod());
            
            pstmt.executeUpdate();
            System.out.println("INSERT executed successfully");
            
            ResultSet res = pstmt.getGeneratedKeys();
            if(res.next()) {
            	orderId = res.getInt(1);
            }

           

        } catch(SQLException e) {
        	System.out.println("INSERT FAILED");
        	e.printStackTrace();
        }
		return orderId;
    }

    @Override
    public Order getOrder(int orderId) {

        Order order = null;

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(SELECT)) {

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                order = new Order(
                        rs.getInt("OrderID"),
                        rs.getInt("UserID"),
                        rs.getInt("RestaurantID"),
                        rs.getTimestamp("OrderDate"),
                        rs.getDouble("TotalAmount"),
                        rs.getString("Status"),
                        rs.getString("paymentMethod"));
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public void updateOrder(Order order) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(UPDATE)) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setTimestamp(3, order.getOrderDate());
            pstmt.setDouble(4, order.getTotalAmount());
            pstmt.setString(5, order.getStatus());
            pstmt.setInt(6, order.getOrderId());

            pstmt.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrder(int orderId) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(DELETE)) {

            pstmt.setInt(1, orderId);

            pstmt.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement()) {

            ResultSet res = stmt.executeQuery(SELECT_ALL);

            while(res.next()) {

                list.add(new Order(
                        res.getInt("OrderID"),
                        res.getInt("UserID"),
                        res.getInt("RestaurantID"),
                        res.getTimestamp("OrderDate"),
                        res.getDouble("TotalAmount"),
                        res.getString("Status"),
                        res.getString("paymentMethod")));
        		
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<Order> getOrdersByUser(int userId) {

        List<Order> list = new ArrayList<>();

        String sql =
        "SELECT * FROM Orders WHERE UserID=? ORDER BY OrderDate DESC";

        try(Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(SQL)){

            ps.setInt(1,userId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                list.add(new Order(

                        rs.getInt("OrderID"),

                        rs.getInt("UserID"),

                        rs.getInt("RestaurantID"),

                        rs.getTimestamp("OrderDate"),

                        rs.getDouble("TotalAmount"),

                        rs.getString("Status"),

                        rs.getString("PaymentMethod")

                ));

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return list;
    }
    
    
}