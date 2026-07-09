package com.app.DAO;

import java.util.List;

import com.app.Model.User;

public interface userDAO {
	
	int addUser(User user);
	User getUser(int userId);
	void updateUser(User user);
	void deleteUser(int userId);
	List<User> getAllUser();
	User getUserByemail(String email);

}
