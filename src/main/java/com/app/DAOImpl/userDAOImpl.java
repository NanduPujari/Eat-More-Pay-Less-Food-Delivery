package com.app.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.ArrayList;
import java.util.List;

import com.app.DAO.userDAO;
import com.app.Model.User;
import com.app.Utility.DBConnection;

public class userDAOImpl implements userDAO{
	
	private static final String INSERT_QUERY = "INSERT into user(userName,password, email, address, role, createdDate, lastLoginDate) "
			+ " values (?,?,?,?,?,?,?)";
	
	private static final String SELECT_QUERY = "SELECT * FROM USER "
			+ " WHERE userId = ?";
	
	private static final String UPDATE_QUERY = "UPDATE user set userName = ?, password = ?, email = ?, "
			+ " address = ?, lastLoginDate = ? where userId = ?";
	
	private static final String DELETE_QUERY = "delete from user "
			+ " where  userId = ?";
	
	
	private static final String SELECTALL_QUERY = "SELECT * FROM user ";
	
	private static final String GET_USER = "SELECT * FROM User where email = ?";
	
	@Override
	public int addUser(User user) {
		int i = 0;
		
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(INSERT_QUERY);
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getRole());
			
			pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			
			i = pstmt.executeUpdate();	
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return i;
		
	}

	@Override
	public User getUser(int userId) {
		User user = null;
		Connection connection = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = connection.prepareStatement(SELECT_QUERY);
			pstmt.setInt(1, userId);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next()) {
				
				int id = res.getInt("userId");
				String userName = res.getString("userName");
				String password = res.getString("password");
				String email = res.getString("email");
				String address = res.getString("address");
				String role = res.getString("role");
				Timestamp createdDate = res.getTimestamp("createdDate");
				Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
				
				user =new User(userId, userName, password, email, address, role, createdDate, lastLoginDate);
				
				
				
				
			}
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public void updateUser(User user) {
		
		Connection connection = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = connection.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(6,user.getUserId());
			
			pstmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	@Override
	public void deleteUser(int userId) {
		
		Connection connection = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = connection.prepareStatement(DELETE_QUERY);
//			int userId = user.getuserId();
			pstmt.setInt(1, userId);
			pstmt.executeUpdate();
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<User> getAllUser() {
		
		List<User> list = new ArrayList<User>();
		
		Connection connection = DBConnection.getConnection();
		
		try {
			Statement stmt = connection.createStatement();
			ResultSet res = stmt.executeQuery(SELECTALL_QUERY);
			
			while(res.next()) {
				
				int userId = res.getInt("userId");
				String userName = res.getString("userName");
				String password = res.getString("password");
				String email = res.getString("email");
				String address = res.getString("address");
				String role = res.getString("role");
				Timestamp createdDate = res.getTimestamp("createdDate");
				Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
				
				User user = new User(userId, userName, password, email, address, role, createdDate, lastLoginDate);
				list.add(user);	
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return list;
	}

	@Override
	public User getUserByemail(String email) {
		
		User user = null;
		Connection con = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(GET_USER);
			pstmt.setString(1, email);
			
			ResultSet res = pstmt.executeQuery();
			
			if(res.next()) {
				user = new User();
//				user.setUserId("userId");
				user.setUserId(res.getInt("UserId"));
				user.setUserName(res.getString("Username"));
				user.setEmail(res.getString("Email"));
				user.setPassword(res.getString("Password"));
				user.setAddress(res.getString("address"));
				user.setRole(res.getString(res.getString("Role")));		
						
			}
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return user;
	}

}
