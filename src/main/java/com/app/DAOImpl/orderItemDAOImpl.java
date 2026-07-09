package com.app.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.app.DAO.orderItemDAO;
import com.app.Model.OrderItem;
import com.app.Utility.DBConnection;

public class orderItemDAOImpl implements orderItemDAO {

    private static final String INSERT =
            "INSERT INTO OrderItem(OrderID,MenuID,Quantity,ItemTotal) VALUES(?,?,?,?)";

    private static final String SELECT =
            "SELECT * FROM OrderItem WHERE OrderItemID=?";

    private static final String UPDATE =
            "UPDATE OrderItem SET OrderID=?,MenuID=?,Quantity=?,ItemTotal=? WHERE OrderItemID=?";

    private static final String DELETE =
            "DELETE FROM OrderItem WHERE OrderItemID=?";

    private static final String SELECT_ALL =
            "SELECT * FROM OrderItem";

    @Override
    public void addOrderItem(OrderItem orderItem) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(INSERT)) {

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getItemTotal());

            pstmt.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemId) {

        OrderItem orderItem = null;

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(SELECT)) {

            pstmt.setInt(1, orderItemId);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                orderItem = new OrderItem(
                        rs.getInt("OrderItemID"),
                        rs.getInt("OrderID"),
                        rs.getInt("MenuID"),
                        rs.getInt("Quantity"),
                        rs.getDouble("ItemTotal"));
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return orderItem;
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(UPDATE)) {

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getItemTotal());
            pstmt.setInt(5, orderItem.getOrderItemId());

            pstmt.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemId) {

        try(Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(DELETE)) {

            pstmt.setInt(1, orderItemId);

            pstmt.executeUpdate();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OrderItem> getAllOrderItem() {

        List<OrderItem> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement()) {

            ResultSet rs = stmt.executeQuery(SELECT_ALL);

            while(rs.next()) {

                list.add(new OrderItem(
                        rs.getInt("OrderItemID"),
                        rs.getInt("OrderID"),
                        rs.getInt("MenuID"),
                        rs.getInt("Quantity"),
                        rs.getDouble("ItemTotal")));
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

	@Override
	public List<OrderItem> getOrderItemsByOrderId(int orderId) {

	    List<OrderItem> list = new ArrayList<>();

	    String sql = "SELECT * FROM OrderItem WHERE OrderID=?";

	    try(Connection con = DBConnection.getConnection();
	        PreparedStatement pstmt = con.prepareStatement(sql)) {

	        pstmt.setInt(1, orderId);

	        ResultSet rs = pstmt.executeQuery();

	        while(rs.next()) {

	            list.add(new OrderItem(
	                    rs.getInt("OrderItemID"),
	                    rs.getInt("OrderID"),
	                    rs.getInt("MenuID"),
	                    rs.getInt("Quantity"),
	                    rs.getDouble("ItemTotal")));
	        }

	    } catch(SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}