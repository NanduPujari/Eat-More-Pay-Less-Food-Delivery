package com.app;

import java.io.IOException;
import java.io.PrintWriter;

import org.mindrot.jbcrypt.BCrypt;

import com.app.DAOImpl.userDAOImpl;
import com.app.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		String password = req.getParameter("password");
		
		
		String hashpwd = BCrypt.hashpw(password, BCrypt.gensalt(12));
						
		User user = new User(name, hashpwd, email, address, role);
		user.setPassword(hashpwd);
		
		userDAOImpl userDAOImpl=new userDAOImpl();
		int res = userDAOImpl.addUser(user);
		
		PrintWriter out = resp.getWriter();
		
		if(res==1) {
			
			out.println("Registered Successfully.....");
			resp.sendRedirect("login.html");
		}
		else {
			
			out.println("Not Registered Try Again.....");
			resp.sendRedirect("register.html");
		}
	}

}
